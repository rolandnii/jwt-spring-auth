package org.rolandnii.jwt_auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.rolandnii.jwt_auth.requests.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK, classes = {JwtAuthApplication.class})

public class JwtAuthApplicationTests {


    @Autowired
    private MockMvc mock;

    private final static String authPrefix = "/auth";

    @Test
    public void testFailedLoginAttempt() throws Exception {
        LoginRequest login = new LoginRequest("roland", "password2");
        mock.perform(post(authPrefix + "/login")
                        .content(asJsonString(login))
                        .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(MockMvcResultMatchers.status().is5xxServerError());
    }


    protected static String asJsonString(final Object obj) {
        try {
            final ObjectMapper mapper = new ObjectMapper();
            final String jsonContent = mapper.writeValueAsString(obj);
            return jsonContent;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
