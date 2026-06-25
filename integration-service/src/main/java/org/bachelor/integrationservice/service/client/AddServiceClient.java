package org.bachelor.integrationservice.service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;
import org.springframework.core.ParameterizedTypeReference;

@Slf4j
@Component
@RequiredArgsConstructor
public class AddServiceClient {

    private final RestClient restClient;

    @Value("${add-service.url}")
    private String addServiceUrl;

    public Long createAdditionalWork(long bookNumberId, long commissionId, String type,
                                     String title, String eventDate,
                                     Integer universityGrade, String ectsGrade, String nationalGrade,
                                     Integer semester, String academicYear,
                                     Integer totalHours, Integer ectsCredits,
                                     String state, String authHeader) {
        Map<String, Object> body = new HashMap<>();
        body.put("bookNumberId", bookNumberId);
        body.put("commissionId", commissionId);
        body.put("type", type);
        body.put("title", title);
        if (eventDate != null) body.put("eventDate", eventDate);
        if (universityGrade != null) body.put("universityGrade", universityGrade);
        if (ectsGrade != null) body.put("ectsGrade", ectsGrade);
        if (nationalGrade != null) body.put("nationalGrade", nationalGrade);
        if (semester != null) body.put("semester", semester);
        if (academicYear != null) body.put("academicYear", academicYear);
        if (totalHours != null) body.put("totalHours", totalHours);
        if (ectsCredits != null) body.put("ectsCredits", ectsCredits);
        if (state != null) body.put("state", state);

        Map<String, Object> response = restClient.post()
                .uri(addServiceUrl + "/api/works")
                .header("Authorization", authHeader)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
        if (response == null || !response.containsKey("id")) return null;
        Object idVal = response.get("id");
        return idVal instanceof Number ? ((Number) idVal).longValue() : null;
    }

    public void createCourseWorkDetails(long workId, Integer semester, Integer ectsCredits,
                                        Integer totalHours, String state, String authHeader) {
        Map<String, Object> body = new HashMap<>();
        if (semester != null) body.put("semester", semester);
        if (ectsCredits != null) body.put("ectsCredits", ectsCredits);
        if (totalHours != null) body.put("totalHours", totalHours);
        if (state != null) body.put("state", state);

        restClient.post()
                .uri(addServiceUrl + "/api/works/" + workId + "/course-work")
                .header("Authorization", authHeader)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .toBodilessEntity();
    }
}
