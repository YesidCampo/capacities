package co.com.talentpool.routereactive.api.mapper;

import co.com.talentpool.routereactive.api.dtos.request.CapacityRequestDTO;
import co.com.talentpool.routereactive.api.dtos.response.CapacityResponseDTO;
import co.com.talentpool.routereactive.model.capacity.Capacity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CapacityDTOMapper {

    @Mapping(target = "id", ignore = true)
    Capacity toModel(CapacityRequestDTO requestDTO);

    CapacityResponseDTO toResponseDTO(Capacity capacity);
}
