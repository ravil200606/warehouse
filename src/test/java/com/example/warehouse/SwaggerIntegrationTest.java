package com.example.warehouse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SwaggerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void documentationRequiresAdmin() throws Exception {
        for (String path : new String[]{"/swagger-ui.html", "/swagger-ui/index.html",
                "/webjars/swagger-ui/5.17.14/index.html", "/v3/api-docs",
                "/v3/api-docs/swagger-config", "/v3/api-docs.yaml"}) {
            mockMvc.perform(get(path))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrlPattern("**/login"));
            mockMvc.perform(get(path).with(user("employee").roles("EMPLOYEE")))
                    .andExpect(status().isForbidden());
        }
    }

    @Test
    void adminCanReadSwaggerAndOpenApi() throws Exception {
        var admin = user("admin").roles("ADMIN");
        mockMvc.perform(get("/swagger-ui.html").with(admin))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/swagger-ui/index.html"));
        mockMvc.perform(get("/swagger-ui/index.html").with(admin))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Swagger UI")));
        mockMvc.perform(get("/v3/api-docs/swagger-config").with(admin))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.url").value("/v3/api-docs"))
                .andExpect(jsonPath("$.supportedSubmitMethods").isArray())
                .andExpect(jsonPath("$.supportedSubmitMethods").isEmpty());
        mockMvc.perform(get("/v3/api-docs").with(admin))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/'].get.responses['200'].content['text/html']").exists())
                .andExpect(jsonPath("$.paths['/products/{id}/issue'].post.summary").value("Оформить выдачу товара"))
                .andExpect(jsonPath("$.paths['/products/{id}/issue'].post.requestBody.content['application/x-www-form-urlencoded'].schema['$ref']")
                        .value("#/components/schemas/IssueForm"))
                .andExpect(jsonPath("$.components.schemas.IssueForm.properties.quantity").exists())
                .andExpect(jsonPath("$.paths['/products/{id}/issue'].post.parameters[?(@.in == 'query')]").isEmpty())
                .andExpect(jsonPath("$.paths['/products/{id}/issue'].post.responses['302']").exists())
                .andExpect(jsonPath("$.paths['/admin/products'].get").exists())
                .andExpect(jsonPath("$.paths['/error']").doesNotExist());
        mockMvc.perform(get("/v3/api-docs.yaml").with(admin))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("openapi:")));
    }
}
