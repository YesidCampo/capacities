package co.com.talentpool.routereactive.model.capacity.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CapacityResponse {
    private Long idCapacity;
    private Set<TechnologyResponse> technologies;
}
