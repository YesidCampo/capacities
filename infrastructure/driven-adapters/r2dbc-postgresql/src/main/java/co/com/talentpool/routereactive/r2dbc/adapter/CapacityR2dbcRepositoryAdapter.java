package co.com.talentpool.routereactive.r2dbc.adapter;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.model.capacity.gateways.CapacityRepository;
import co.com.talentpool.routereactive.r2dbc.entity.CapacityData;
import co.com.talentpool.routereactive.r2dbc.helper.ReactiveAdapterOperations;
import co.com.talentpool.routereactive.r2dbc.repository.CapacityR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class CapacityR2dbcRepositoryAdapter extends ReactiveAdapterOperations<
        Capacity,
        CapacityData,
        Long,
        CapacityR2dbcRepository
        > implements CapacityRepository {

    public CapacityR2dbcRepositoryAdapter(CapacityR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Capacity.class/* change for domain model */));
    }

    @Override
    public Mono<Capacity> save(Capacity capacity) {
        return super.save(capacity);
    }

    @Override
    public Flux<Capacity> findAllPaginated(int page, int size, String sortBy, String sortDirection) {
        int offset = page * size;
        return repository.findAllPaginated(offset, size, sortBy, sortDirection)
                .map(this::toEntity);
    }

//    @Override
//    public Mono<Capacity> findByName(String name) {
//        return repository.findByName(name).map(this::toEntity);
//    }
//
//    @Override
//    public Mono<Capacity> findById(Long id) {
//        return repository.findById(id).map(this::toEntity);
//    }


}
