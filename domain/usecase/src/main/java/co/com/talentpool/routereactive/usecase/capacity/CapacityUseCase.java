package co.com.talentpool.routereactive.usecase.capacity;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.model.capacity.gateways.CapacityRepository;
import co.com.talentpool.routereactive.model.technologydata.gateways.TechnologyDataRepository;
import co.com.talentpool.routereactive.usecase.capacity.dto.CapacityCompletedResponse;
import co.com.talentpool.routereactive.usecase.capacity.enums.CapacityError;
import co.com.talentpool.routereactive.usecase.capacity.utils.CapacityValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;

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


    public Flux<CapacityCompletedResponse> getAllCapacitiesWithTechnologies(int page, int size, String sortBy, String sortDirection) {
        return capacityRepository.findAllPaginated(page, size, sortBy, sortDirection)
                .concatMap(capacity -> technologyDataRepository.getTechnologiesByCapacityId(capacity.getId())
                        .map(capacityResponse -> CapacityCompletedResponse.builder()
                                .id(capacityResponse.getIdCapacity())
                                .name(capacity.getName())
                                .description(capacity.getDescription())
                                .technologies(capacityResponse.getTechnologies())
                                .build())
                        .defaultIfEmpty(CapacityCompletedResponse.builder()
                                .id(capacity.getId())
                                .name(capacity.getName())
                                .description(capacity.getDescription())
                                .technologies(Set.of())
                                .build())
                );
    }

}
