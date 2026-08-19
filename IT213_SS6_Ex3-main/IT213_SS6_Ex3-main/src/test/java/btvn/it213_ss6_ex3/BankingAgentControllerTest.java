package btvn.it213_ss6_ex3;

import btvn.it213_ss6_ex3.controller.BankingAgentController;
import btvn.it213_ss6_ex3.service.BankTransferToolService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
public class BankingAgentControllerTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public ChatModel mockChatModel() {
            return new ChatModel() {
                @Override
                public ChatResponse call(Prompt prompt) {
                    return null;
                }
            };
        }
    }

    private MockMvc mockMvc;

    @Autowired(required = false)
    private BankingAgentController bankingAgentController;

    @BeforeEach
    void setUp() {
        if (bankingAgentController != null) {
            mockMvc = MockMvcBuilders.standaloneSetup(bankingAgentController).build();
        } else {
            BankTransferToolService toolService = new BankTransferToolService();
            BankingAgentController controller = new BankingAgentController(null, toolService);
            mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
        }
    }

    @Test
    @DisplayName("Test API REST /api/v1/agent/chat với prompt đầy đủ thông tin chuyển khoản")
    void testChatEndpointWithFullPrompt() throws Exception {
        String prompt = "Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 987654321 tại Vietcombank với nội dung trả tiền ăn";

        mockMvc.perform(post("/api/v1/agent/chat")
                        .param("prompt", prompt)
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.data.status").value("SUCCESS"))
                .andExpect(jsonPath("$.data.fromAccount").value("ACC-123"))
                .andExpect(jsonPath("$.data.toAccount").value("987654321"))
                .andExpect(jsonPath("$.data.bankName").value("Vietcombank"))
                .andExpect(jsonPath("$.data.amount").value(500000.0));
    }

    @Test
    @DisplayName("Test GET endpoint /api/v1/agent/chat")
    void testGetChatEndpoint() throws Exception {
        String prompt = "Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 987654321 tại Vietcombank với nội dung trả tiền ăn";

        mockMvc.perform(get("/api/v1/agent/chat")
                        .param("prompt", prompt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }
}
