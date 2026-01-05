package co.com.talentpool.routereactive.model.capacity.gateways;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import reactor.core.publisher.Mono;

public interface CapacityRepository {
    Mono<Capacity> save(Capacity capacity);
}
