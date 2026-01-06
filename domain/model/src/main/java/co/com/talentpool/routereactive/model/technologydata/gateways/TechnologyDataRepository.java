package co.com.talentpool.routereactive.model.technologydata.gateways;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.model.capacity.dto.CapacityResponse;
import co.com.talentpool.routereactive.model.technologydata.TechnologyData;
import reactor.core.publisher.Mono;

public interface TechnologyDataRepository {
    Mono<TechnologyData> findById(Long id);
    Mono<Boolean> existsById(Long id);
    Mono<Capacity> saveAllTechnologiesByCapacityId(Capacity capacity);
    Mono<CapacityResponse> getTechnologiesByCapacityId(Long id);
}
