package com.portfolio.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
public class ResponseLoggingFilter extends AbstractGatewayFilterFactory<ResponseLoggingFilter.Config> {

    public ResponseLoggingFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpResponse originalResponse = exchange.getResponse();
            
            ServerHttpResponseDecorator decoratedResponse = new ServerHttpResponseDecorator(originalResponse) {
                @Override
                public Mono<Void> writeWith(org.reactivestreams.Publisher<? extends DataBuffer> body) {
                    if (body instanceof Mono) {
                        Mono<DataBuffer> monoBody = (Mono<DataBuffer>) body;
                        return DataBufferUtils.join(monoBody)
                            .doOnNext(dataBuffer -> {
                                byte[] content = new byte[dataBuffer.readableByteCount()];
                                dataBuffer.read(content);
                                DataBufferUtils.release(dataBuffer);
                                String responseBody = new String(content, StandardCharsets.UTF_8);
                                System.out.println("Response Status: " + getStatusCode());
                                System.out.println("Response Body: " + responseBody);
                            })
                            .flatMap(dataBuffer -> {
                                // Create a new buffer with the same content
                                byte[] bytes = new byte[dataBuffer.readableByteCount()];
                                dataBuffer.read(bytes);
                                DataBufferUtils.release(dataBuffer);
                                DataBuffer buffer = originalResponse.bufferFactory().wrap(bytes);
                                return originalResponse.writeWith(Mono.just(buffer));
                            });
                    }
                    return super.writeWith(body);
                }
            };
            
            return chain.filter(exchange.mutate().response(decoratedResponse).build());
        };
    }

    public static class Config {
        // Configuration properties if needed
    }
}

