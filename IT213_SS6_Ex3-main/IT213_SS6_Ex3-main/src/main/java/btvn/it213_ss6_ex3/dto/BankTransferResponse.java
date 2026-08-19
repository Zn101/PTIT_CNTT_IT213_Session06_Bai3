package btvn.it213_ss6_ex3.dto;

import java.time.LocalDateTime;

public record BankTransferResponse(
        String transactionId,
        String status,
        String fromAccount,
        String toAccount,
        String bankName,
        Double amount,
        String timestamp,
        String message
) {
    public static BankTransferResponse success(String fromAccount, String toAccount, String bankName, Double amount, String description) {
        String txnId = "TXN-" + System.currentTimeMillis();
        String ts = LocalDateTime.now().toString();
        String msg = String.format("Chuyển khoản thành công %.0f VND từ %s đến tài khoản %s tại %s. Nội dung: %s",
                amount, fromAccount, toAccount, bankName, description);
        return new BankTransferResponse(txnId, "SUCCESS", fromAccount, toAccount, bankName, amount, ts, msg);
    }
}
