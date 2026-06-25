package org.bachelor.orgservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GradeServiceClient {

    private final RestClient gradeServiceRestClient;

    public boolean hasSpecialtyDisciplines(Long specialtyOfferingId) {
        Boolean result = gradeServiceRestClient.get()
                .uri("/api/specialty-disciplines/exists?specialtyOfferingId={id}", specialtyOfferingId)
                .retrieve()
                .body(Boolean.class);
        return Boolean.TRUE.equals(result);
    }

    public boolean hasAnySpecialtyDisciplines(List<Long> specialtyOfferingIds) {
        if (specialtyOfferingIds == null || specialtyOfferingIds.isEmpty()) return false;
        String uri = UriComponentsBuilder.fromPath("/api/specialty-disciplines/exists-by-offerings")
                .queryParam("ids", specialtyOfferingIds.toArray())
                .build().toUriString();
        Boolean result = gradeServiceRestClient.get()
                .uri(uri)
                .retrieve()
                .body(Boolean.class);
        return Boolean.TRUE.equals(result);
    }
}
