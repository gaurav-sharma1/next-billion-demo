package com.gaurav.nextbillion.client;

import com.gaurav.nextbillion.config.NextBillionProperties;
import com.gaurav.nextbillion.dto.nb.NBOptimizationInitialResponse;
import com.gaurav.nextbillion.dto.nb.NBOptimizeRequest;
import com.gaurav.nextbillion.dto.nb.NBRawResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

@Component
public class NextBillionClient {

    private final WebClient webClient;
    private final NextBillionProperties props;
    private final ObjectMapper mapper;

    public NextBillionClient(WebClient nextBillionWebClient, NextBillionProperties props, ObjectMapper mapper) {
        this.webClient = nextBillionWebClient;
        this.props = props;
        this.mapper = mapper;
    }

    /**
     * Submit the optimization request. Returns the task id (acknowledgement) as a String.
     */
    public Mono<NBOptimizationInitialResponse> submitOptimization(NBOptimizeRequest request) {
        System.out.println("Request Body: " + mapper.writeValueAsString(request));
        String uri = "/optimization/v2?key=" + props.getApiKey();
        return webClient.post()
            .uri(uri)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(NBOptimizationInitialResponse.class);
    }

    /**
     * Retrieve the result for a previously submitted optimization task id
     */
    public Mono<NBRawResponse> retrieveResult(String taskId) {
        String uri = "/optimization/v2/result?id=" + taskId + "&key=" + props.getApiKey();
        return webClient.get()
            .uri(uri)
            .retrieve()
            .bodyToMono(NBRawResponse.class);
    }
}
