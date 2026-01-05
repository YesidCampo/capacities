package co.com.talentpool.routereactive.usecase.capacity.utils;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.usecase.capacity.enums.CapacityError;
import reactor.core.publisher.Mono;

import java.util.HashSet;
import java.util.Set;

public class CapacityValidator {

    public static Mono<Capacity> validate(Capacity capacity) {

        return Mono.fromCallable(() -> {
            validateBasicFields(capacity);
            validateTechnologies(capacity);
            return capacity;
        });
    }


    private static void validateBasicFields(Capacity capacity) {
        if (capacity.getName() == null || capacity.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(CapacityError.NAME_REQUIRED.getMessage());
        }
        if (capacity.getName().length() > 50) {
            throw new IllegalArgumentException(CapacityError.NAME_TOO_LONG.getMessage());
        }
        if (capacity.getDescription() == null || capacity.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException(CapacityError.DESCRIPTION_REQUIRED.getMessage());
        }
        if (capacity.getDescription().length() > 90) {
            throw new IllegalArgumentException(CapacityError.DESCRIPTION_TOO_LONG.getMessage());
        }
    }

    private static void validateTechnologies(Capacity capacity) {

        if (capacity.getTechnologies() == null || capacity.getTechnologies().isEmpty()) {
            throw new IllegalArgumentException(CapacityError.TECHNOLOGIES_REQUIRED.getMessage());
        }

        Set<Long> uniqueTechnologies = new HashSet<>(capacity.getTechnologies());
        if (uniqueTechnologies.size() != capacity.getTechnologies().size()) {
            throw new IllegalArgumentException(CapacityError.DUPLICATE_TECHNOLOGIES.getMessage());
        }



        if (capacity.getTechnologies().size() < 3 || capacity.getTechnologies().size() > 20) {
            throw new IllegalArgumentException(CapacityError.INVALID_TECHNOLOGY_COUNT.getMessage());
        }
    }

}
