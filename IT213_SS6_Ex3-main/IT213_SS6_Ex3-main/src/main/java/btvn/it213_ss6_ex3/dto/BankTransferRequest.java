package btvn.it213_ss6_ex3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public class BankTransferRequest {

    @JsonProperty("fromAccount")
    @JsonPropertyDescription("Số tài khoản người gửi")
    private String fromAccount;

    @JsonProperty("toAccount")
    @JsonPropertyDescription("Số tài khoản người nhận")
    private String toAccount;

    @JsonProperty("bankName")
    @JsonPropertyDescription("Tên ngân hàng người nhận")
    private String bankName;

    @JsonProperty("amount")
    @JsonPropertyDescription("Số tiền chuyển khoản")
    private Double amount;

    @JsonProperty("description")
    @JsonPropertyDescription("Nội dung chuyển tiền")
    private String description;

    public BankTransferRequest() {
    }

    public BankTransferRequest(String fromAccount, String toAccount, String bankName, Double amount, String description) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.bankName = bankName;
        this.amount = amount;
        this.description = description;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
