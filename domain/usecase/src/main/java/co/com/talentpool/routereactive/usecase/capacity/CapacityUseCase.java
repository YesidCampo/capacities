package co.com.talentpool.routereactive.usecase.capacity;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.model.capacity.gateways.CapacityRepository;
import co.com.talentpool.routereactive.model.technologydata.gateways.TechnologyDataRepository;
import co.com.talentpool.routereactive.usecase.capacity.enums.CapacityError;
import co.com.talentpool.routereactive.usecase.capacity.utils.CapacityValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CapacityUseCase {

    private final CapacityRepository capacityRepository;
    private final TechnologyDataRepository technologyDataRepository;

    public Mono<Capacity> save(Capacity capacity) {
        return CapacityValidator.validate(capacity)
                .flatMap(this::validateAndCreateTechnologies)
                .flatMap(this::saveCapacityWithTechnologies);
    }

    private Mono<Capacity> validateAndCreateTechnologies(Capacity capacity) {
        if (capacity.getTechnologies() == null || capacity.getTechnologies().isEmpty()) {
            return Mono.error(new IllegalArgumentException(CapacityError.TECHNOLOGIES_REQUIRED.getMessage()));
        }
        return Flux.fromIterable(capacity.getTechnologies())
                .flatMap(this::validateTechnologyExists)
                .collectList()
                .map(validatedTechIds -> capacity);
    }

    private Mono<Long> validateTechnologyExists(Long technologyId) {
        return technologyDataRepository.existsById(technologyId)
                .flatMap(exists -> {
                    if (!exists) {
                        return Mono.error(new IllegalArgumentException(CapacityError.TECHNOLOGY_NOT_FOUND.getMessage()+" " + technologyId));
                    }
                    return Mono.just(technologyId);
                });
    }

    private Mono<Capacity> saveCapacityWithTechnologies(Capacity capacity) {
        return capacityRepository.save(capacity)
                .flatMap(savedCapacity -> {
                    Capacity capacityWithTechnologies = Capacity.builder()
                            .id(savedCapacity.getId())
                            .name(savedCapacity.getName())
                            .description(savedCapacity.getDescription())
                            .technologies(capacity.getTechnologies())
                            .build();
                    return technologyDataRepository.saveAllTechnologiesByCapacityId(capacityWithTechnologies)
                            .thenReturn(capacityWithTechnologies);
                });
    }

}
