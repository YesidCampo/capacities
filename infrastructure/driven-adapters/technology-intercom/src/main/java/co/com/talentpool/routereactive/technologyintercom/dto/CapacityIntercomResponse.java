package co.com.talentpool.routereactive.technologyintercom.dto;

import co.com.talentpool.routereactive.model.capacity.dto.CapacityResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CapacityIntercomResponse {
    private int status;
    private String message;
    private String path;
    private String timestamp;
    private CapacityResponse data;
}
