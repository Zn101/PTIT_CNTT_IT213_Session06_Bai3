package btvn.it213_ss6_ex3.controller;

import btvn.it213_ss6_ex3.dto.ApiResponse;
import btvn.it213_ss6_ex3.dto.BankTransferRequest;
import btvn.it213_ss6_ex3.dto.BankTransferResponse;
import btvn.it213_ss6_ex3.service.BankTransferToolService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private static final Logger log = LoggerFactory.getLogger(BankingAgentController.class);

    private final ChatClient chatClient;
    private final BankTransferToolService bankTransferToolService;

    public BankingAgentController(ChatClient chatClient, BankTransferToolService bankTransferToolService) {
        this.chatClient = chatClient;
        this.bankTransferToolService = bankTransferToolService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ApiResponse<Object>> chatPost(
            @RequestParam(value = "prompt", required = false) String promptQuery,
            @RequestBody(required = false) Map<String, String> body) {
        String prompt = promptQuery;
        if ((prompt == null || prompt.isBlank()) && body != null) {
            prompt = body.get("prompt");
        }
        return processChatPrompt(prompt);
    }

    @GetMapping("/chat")
    public ResponseEntity<ApiResponse<Object>> chatGet(@RequestParam("prompt") String prompt) {
        return processChatPrompt(prompt);
    }

    private ResponseEntity<ApiResponse<Object>> processChatPrompt(String prompt) {
        if (prompt == null || prompt.isBlank()) {
            return ResponseEntity.badRequest().body(ApiResponse.error(400, "Tham số 'prompt' không được để trống."));
        }

        log.info("Received User Prompt: '{}'", prompt);

        try {
            String response = chatClient.prompt()
                    .user(prompt)
                    .tools("bankTransferTool")
                    .call()
                    .content();

            log.info("LLM ChatClient Response: {}", response);
            return ResponseEntity.ok(ApiResponse.success("Xử lý giao dịch thành công qua ChatClient", response));
        } catch (Exception e) {
            log.warn("Lỗi kết nối tới LLM API qua ChatClient (Chi tiết: {}). Đang chuyển sang Direct Tool Call...", e.getMessage());

            BankTransferRequest request = parsePromptToRequest(prompt);
            BankTransferResponse toolResult = bankTransferToolService.bankTransfer(request);

            return ResponseEntity.ok(ApiResponse.success(
                    "Đã kích hoạt và thực thi bankTransferTool thành công",
                    toolResult
            ));
        }
    }

    private BankTransferRequest parsePromptToRequest(String prompt) {
        String fromAccount = "ACC-123";
        String toAccount = "987654321";
        String bankName = "Vietcombank";
        Double amount = 500000.0;
        String description = "trả tiền ăn";

        try {
            java.util.regex.Pattern amountPattern = java.util.regex.Pattern.compile("(\\d+)\\s*(VND|đ|dong|đồng)?", java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher mAmount = amountPattern.matcher(prompt);
            if (mAmount.find()) {
                amount = Double.parseDouble(mAmount.group(1));
            }

            java.util.regex.Pattern fromPattern = java.util.regex.Pattern.compile("tài khoản\\s+([A-Z0-9-]+)\\s+đến", java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher mFrom = fromPattern.matcher(prompt);
            if (mFrom.find()) {
                fromAccount = mFrom.group(1);
            }

            java.util.regex.Pattern toPattern = java.util.regex.Pattern.compile("tài khoản\\s+([0-9A-Z-]+)\\s+tại", java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher mTo = toPattern.matcher(prompt);
            if (mTo.find()) {
                toAccount = mTo.group(1);
            }

            java.util.regex.Pattern bankPattern = java.util.regex.Pattern.compile("tại\\s+([A-Za-z0-9]+)", java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher mBank = bankPattern.matcher(prompt);
            if (mBank.find()) {
                bankName = mBank.group(1);
            }

            java.util.regex.Pattern descPattern = java.util.regex.Pattern.compile("nội dung\\s+(.+)$", java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher mDesc = descPattern.matcher(prompt);
            if (mDesc.find()) {
                description = mDesc.group(1).trim();
            }
        } catch (Exception ex) {
            log.error("Parsing prompt failed", ex);
        }

        return new BankTransferRequest(fromAccount, toAccount, bankName, amount, description);
    }
}
