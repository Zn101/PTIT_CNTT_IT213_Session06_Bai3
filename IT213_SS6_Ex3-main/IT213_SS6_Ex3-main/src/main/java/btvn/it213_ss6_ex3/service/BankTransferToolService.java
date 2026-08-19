package btvn.it213_ss6_ex3.service;

import btvn.it213_ss6_ex3.dto.BankTransferRequest;
import btvn.it213_ss6_ex3.dto.BankTransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class BankTransferToolService {

    private static final Logger log = LoggerFactory.getLogger(BankTransferToolService.class);

    @Tool(name = "bankTransferTool", description = "Thực hiện giao dịch chuyển khoản ngân hàng khi nhận đủ thông tin từ người dùng")
    public BankTransferResponse bankTransfer(BankTransferRequest request) {
        log.info("========== [TOOL CALLING ACTIVATED: bankTransferTool] ==========");
        log.info("   -> From Account : {}", request.getFromAccount());
        log.info("   -> To Account   : {}", request.getToAccount());
        log.info("   -> Bank Name    : {}", request.getBankName());
        log.info("   -> Amount       : {} VND", request.getAmount());
        log.info("   -> Description  : {}", request.getDescription());
        log.info("==================================================================");

        return BankTransferResponse.success(
                request.getFromAccount(),
                request.getToAccount(),
                request.getBankName(),
                request.getAmount(),
                request.getDescription()
        );
    }
}
