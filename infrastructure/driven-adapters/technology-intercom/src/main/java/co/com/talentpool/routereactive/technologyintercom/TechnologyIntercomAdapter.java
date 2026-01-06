package co.com.talentpool.routereactive.technologyintercom;

import co.com.talentpool.routereactive.model.capacity.Capacity;
import co.com.talentpool.routereactive.model.capacity.dto.CapacityResponse;
import co.com.talentpool.routereactive.model.technologydata.TechnologyData;
import co.com.talentpool.routereactive.model.technologydata.gateways.TechnologyDataRepository;
import co.com.talentpool.routereactive.technologyintercom.dto.CapacityIntercomResponse;
import co.com.talentpool.routereactive.technologyintercom.dto.TechnologyIntercomResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class TechnologyIntercomAdapter implements TechnologyDataRepository {

    private final WebClient webClient;
    private final String BASE_URL = "http://localhost:8080";

    public TechnologyIntercomAdapter(WebClient.Builder builder) {
        this.webClient = builder.baseUrl(BASE_URL).build();
    }

    @Override
    public Mono<TechnologyData> findById(Long id) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/api/v1/technology/{id}")
                                             .build(id))
                .retrieve()
                .bodyToMono(TechnologyIntercomResponse.class)
                .filter(response -> response.getStatus() == 200 && response.getData() != null)
                .map(TechnologyIntercomResponse::getData)
                .onErrorResume(e -> {
                    return Mono.empty();
                });
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return findById(id)
                .map(technology -> true)
                .defaultIfEmpty(false);
    }

    @Override
    public Mono<Capacity> saveAllTechnologiesByCapacityId(Capacity capacity) {
        return webClient.post()
                .uri("/api/v1/capacitytechnology")
                .bodyValue(capacity)
                .retrieve()
                .bodyToMono(Capacity.class)
                .doOnNext(response -> System.out.println("Respuesta de intercom: " + response))
                .onErrorResume(e -> Mono.empty());
    }

    @Override
    public Mono<CapacityResponse> getTechnologiesByCapacityId(Long id) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/api/v1/capacitytechnology/{id}")
                                             .build(id))
                .retrieve()
                .bodyToMono(CapacityIntercomResponse.class)
                .filter(response ->
                        response.getStatus() == 200 && response.getData() != null)
                .map(CapacityIntercomResponse::getData)
                .onErrorResume(e -> Mono.empty());
    }


}
