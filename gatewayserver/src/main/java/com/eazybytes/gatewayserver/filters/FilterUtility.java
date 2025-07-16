package com.eazybytes.gatewayserver.filters;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import java.util.List;

@Component
public class FilterUtility {
    private static final String CORRELATION_ID = "Correlation_ID";
    public String getCorrelationId(HttpHeaders  headers ){
        if(headers.get("Correlation_ID") != null){
            List<String> correlationId = headers.get("Correlation_ID");
            return correlationId.stream().findFirst().orElse(null);
        }
        
        return null;
    }

    public ServerWebExchange setRequestCorrelationId(ServerWebExchange exchange, String name, String correlationId){
        return exchange.mutate().request(exchange.getRequest().mutate().header(name,correlationId).build()).build();
    }

    public ServerWebExchange setCorrelationId(ServerWebExchange exchange, String correlationId){
        return this.setRequestCorrelationId(exchange, CORRELATION_ID , correlationId);
    }
}
