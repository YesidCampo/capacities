package co.com.talentpool.routereactive.r2dbc.repository;

import co.com.talentpool.routereactive.r2dbc.entity.CapacityData;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface CapacityR2dbcRepository extends ReactiveCrudRepository<CapacityData, Long>, ReactiveQueryByExampleExecutor<CapacityData> {
    Mono<CapacityData> findByName(String name);
}
