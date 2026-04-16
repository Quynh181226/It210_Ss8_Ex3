package com.Ss8.Ex3.dto;

import com.Ss8.Ex3.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @Positive(message = "Số tiền rút phải là số dương")


    @MultipleOfTenThousand
    private Long withdrawAmount;

    private String bankAccountId;


    public WithdrawRequestDto() {
    }

    public WithdrawRequestDto(Long withdrawAmount, String bankAccountId) {
        this.withdrawAmount = withdrawAmount;
        this.bankAccountId = bankAccountId;
    }


    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public String getBankAccountId() {
        return bankAccountId;
    }

    public void setBankAccountId(String bankAccountId) {
        this.bankAccountId = bankAccountId;
    }
}