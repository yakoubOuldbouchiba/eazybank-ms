package com.eazybytes.gatewayserver.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import org.springframework.http.HttpHeaders;

@Configuration
public class ResponseTraceFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestTraceFilter.class);

    @Autowired
    FilterUtility filterUtility;

    public GlobalFilter postGlobalFilter(){
        return (exchange, chain) -> {
            return chain.filter(exchange).then(Mono.fromRunnable(()->{
                HttpHeaders req = exchange.getRequest().getHeaders();
                String correlationId = filterUtility.getCorrelationId(req);
                if(exchange.getResponse().getHeaders().containsKey("Correlation_ID")){
                    exchange.getResponse().getHeaders().set("Correlation_ID",correlationId);
                    log.debug("Response Trace Filter: Correlation Id : ({})",correlationId);
                }

            }));
        };
    }
}
