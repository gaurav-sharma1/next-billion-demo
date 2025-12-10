package com.gaurav.nextbillion.client;

import com.gaurav.nextbillion.config.NextBillionProperties;
import com.gaurav.nextbillion.dto.nb.NBOptimizeRequest;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class NextBillionClient {

    private final WebClient webClient;
    private final NextBillionProperties props;

    public NextBillionClient(WebClient nextBillionWebClient, NextBillionProperties props) {
        this.webClient = nextBillionWebClient;
        this.props = props;
    }

    /**
     * Submit the optimization request. Returns the task id (acknowledgement) as a String.
     */
    public Mono<String> submitOptimization(NBOptimizeRequest request) {
        String uri = "/optimization/v2?key=" + props.getApiKey();
        return webClient.post()
            .uri(uri)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(String.class);
    }

    /**
     * Retrieve the result for a previously submitted optimization task id
     */
    public Mono<String> retrieveResult(String taskId) {
        String uri = "/optimization/v2/result?id=" + taskId + "&key=" + props.getApiKey();
        return webClient.get()
            .uri(uri)
            .retrieve()
            .bodyToMono(String.class);
    }
}
