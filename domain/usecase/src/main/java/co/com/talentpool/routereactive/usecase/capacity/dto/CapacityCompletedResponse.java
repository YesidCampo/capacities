package co.com.talentpool.routereactive.usecase.capacity.dto;

import co.com.talentpool.routereactive.model.capacity.dto.TechnologyResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CapacityCompletedResponse {
    private Long id;
    private String name;
    private String description;
    private Set<TechnologyResponse> technologies;
}
