package org.bachelor.recordbook.service;

import lombok.RequiredArgsConstructor;
import org.bachelor.recordbook.model.Discipline;
import org.bachelor.recordbook.model.DisciplineDetail;
import org.bachelor.recordbook.model.Specialty;
import org.bachelor.recordbook.model.Student;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JournalDataService {

    private static final String BASE = "mock-journal/";

    private final ObjectMapper objectMapper;

    public List<Specialty> getSpecialties(String degree, Integer graduationYear, String studyForm, String code) {
        List<Specialty> all = readJson("specialty/list.json", new TypeReference<>() {});
        return all.stream()
                .filter(s -> degree == null || degree.isBlank() || degree.equalsIgnoreCase(s.getDegree()))
                .filter(s -> graduationYear == null || graduationYear.equals(s.getGraduationYear()))
                .filter(s -> studyForm == null || studyForm.isBlank() || studyForm.equalsIgnoreCase(s.getStudyForm()))
                .filter(s -> code == null || code.isBlank() || code.equalsIgnoreCase(s.getCode()))
                .collect(Collectors.toList());
    }

    public List<Discipline> getDisciplines(long specialtyId) {
        return readJsonList("discipline/" + specialtyId + ".json", new TypeReference<>() {});
    }

    public List<Student> getStudents(long specialtyId) {
        return readJsonList("student/" + specialtyId + ".json", new TypeReference<>() {});
    }

    public DisciplineDetail getDisciplineDetail(long disciplineId) {
        return readJson("grade/" + disciplineId + ".json", new TypeReference<>() {});
    }

    @SuppressWarnings("unchecked")
    private <T extends List<?>> T readJsonList(String relativePath, TypeReference<T> type) {
        var resource = new ClassPathResource(BASE + relativePath);
        if (!resource.exists()) {
            return (T) List.of();
        }
        try (InputStream in = resource.getInputStream()) {
            return objectMapper.readValue(in, type);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read journal data: " + relativePath, e);
        }
    }

    private <T> T readJson(String relativePath, TypeReference<T> type) {
        var resource = new ClassPathResource(BASE + relativePath);
        try (InputStream in = resource.getInputStream()) {
            return objectMapper.readValue(in, type);
        } catch (IOException e) {
            throw new IllegalStateException("Journal data file not found: " + relativePath, e);
        }
    }
}
