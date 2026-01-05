package co.com.talentpool.routereactive.usecase.capacity.enums;

public enum CapacityError {
    NAME_REQUIRED("Name is required"),
    NAME_TOO_LONG("Name must not exceed 50 characters"),
    DESCRIPTION_REQUIRED("Description is required"),
    DESCRIPTION_TOO_LONG("Description must not exceed 90 characters"),
    NAME_ALREADY_EXISTS("Technology name already exists"),
    DUPLICATE_TECHNOLOGIES("Capacity cannot have duplicate technologies"),
    INVALID_TECHNOLOGY_COUNT("Capacity must have between 3 and 20 technologies"),
    TECHNOLOGIES_REQUIRED("Capacity must have at least 3 technologies"),
    TECHNOLOGY_NOT_FOUND("No found technology with id");

    private final String message;

    CapacityError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
