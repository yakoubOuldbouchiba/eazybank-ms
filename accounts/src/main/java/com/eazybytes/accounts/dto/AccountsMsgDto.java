package com.eazybytes.accounts.dto;

public record AccountsMsgDto(
        Long accountNumber,
        String message,
        String email,
        String mobileNumber
) {


}
