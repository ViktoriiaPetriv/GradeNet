package org.bachelor.recordbook.controller;

import lombok.RequiredArgsConstructor;
import org.bachelor.recordbook.model.Discipline;
import org.bachelor.recordbook.model.DisciplineDetail;
import org.bachelor.recordbook.model.Specialty;
import org.bachelor.recordbook.model.Student;
import org.bachelor.recordbook.service.JournalDataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/journal")
@RequiredArgsConstructor
public class JournalController {

    private final JournalDataService journalDataService;

    @GetMapping("/specialties")
    public List<Specialty> getSpecialties(
            @RequestParam(required = false) String degree,
            @RequestParam(required = false) Integer graduationYear,
            @RequestParam(required = false) String studyForm,
            @RequestParam(required = false) String code) {
        return journalDataService.getSpecialties(degree, graduationYear, studyForm, code);
    }

    @GetMapping("/disciplines/{specialtyId}")
    public List<Discipline> getDisciplines(@PathVariable long specialtyId) {
        return journalDataService.getDisciplines(specialtyId);
    }

    @GetMapping("/students/{specialtyId}")
    public List<Student> getStudents(@PathVariable long specialtyId) {
        return journalDataService.getStudents(specialtyId);
    }

    @GetMapping("/discipline/{disciplineId}")
    public DisciplineDetail getDisciplineDetail(@PathVariable long disciplineId) {
        return journalDataService.getDisciplineDetail(disciplineId);
    }
}
