package co.com.talentpool.routereactive.model.capacity;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Capacity {
    private Long id;
    private String name;
    private String description;

    @Builder.Default
    private Set<Long> technologies = new HashSet<>();
}
