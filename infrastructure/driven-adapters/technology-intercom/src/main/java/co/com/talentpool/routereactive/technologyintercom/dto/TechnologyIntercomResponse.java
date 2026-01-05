package co.com.talentpool.routereactive.technologyintercom.dto;

import co.com.talentpool.routereactive.model.technologydata.TechnologyData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TechnologyIntercomResponse {
    private int status;
    private String message;
    private String path;
    private String timestamp;
    private TechnologyData data;
}
