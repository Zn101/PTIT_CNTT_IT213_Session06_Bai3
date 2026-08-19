package btvn.it213_ss6_ex3;

import btvn.it213_ss6_ex3.controller.BankingAgentController;
import btvn.it213_ss6_ex3.dto.ApiResponse;
import btvn.it213_ss6_ex3.service.BankTransferToolService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

public class ExecutionProofTest {

    @Test
    public void printExecutionProof() throws Exception {
        BankTransferToolService toolService = new BankTransferToolService();
        BankingAgentController controller = new BankingAgentController(null, toolService);

        String prompt = "Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 987654321 tại Vietcombank với nội dung trả tiền ăn";

        System.out.println("=================== START REAL API EXECUTION PROOF ===================");
        ResponseEntity<ApiResponse<Object>> responseEntity = controller.chatPost(prompt, null);
        
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        String jsonResponse = mapper.writeValueAsString(responseEntity.getBody());

        System.out.println("\n[API RESPONSE JSON]");
        System.out.println(jsonResponse);
        System.out.println("=================== END REAL API EXECUTION PROOF =====================");
    }
}
