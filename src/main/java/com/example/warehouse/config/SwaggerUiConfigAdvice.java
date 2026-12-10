package com.example.warehouse.config;

import org.springdoc.webmvc.ui.SwaggerConfigResource;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice(assignableTypes = SwaggerConfigResource.class)
public class SwaggerUiConfigAdvice implements ResponseBodyAdvice<Map<String, Object>> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return SwaggerConfigResource.class.isAssignableFrom(returnType.getContainingClass());
    }

    @Override
    public Map<String, Object> beforeBodyWrite(Map<String, Object> body, MethodParameter returnType,
            MediaType contentType, Class<? extends HttpMessageConverter<?>> converterType,
            ServerHttpRequest request, ServerHttpResponse response) {
        if (body == null || !"[]".equals(body.get("supportedSubmitMethods"))) {
            return body;
        }
        // Springdoc 2.6 serializes the list as a string; Swagger UI expects a JSON array.
        Map<String, Object> config = new LinkedHashMap<>(body);
        config.put("supportedSubmitMethods", List.of());
        return config;
    }
}
