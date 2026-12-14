package com.liuscoding.gateway.handler;

import org.springframework.boot.webflux.error.ErrorWebExceptionHandler;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

/**
 * 自定义异常处理：异常时用 JSON 代替 HTML 异常信息，HTTP 状态固定 200。
 *
 * <p>Boot 4 已移除 ResourceProperties，DefaultErrorWebExceptionHandler 的构造签名随之变化，
 * 这里改为直接实现 ErrorWebExceptionHandler 接口，只依赖稳定的 reactive 契约。</p>
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class JsonExceptionHandler implements ErrorWebExceptionHandler {

    private static final String BODY =
            "{\"success\":false,\"code\":20005,\"message\":\"网关失败\",\"data\":null}";

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();
        if (response.isCommitted()) {
            return Mono.error(ex);
        }
        response.setStatusCode(HttpStatus.OK);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        DataBuffer buffer = response.bufferFactory().wrap(BODY.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }
}
