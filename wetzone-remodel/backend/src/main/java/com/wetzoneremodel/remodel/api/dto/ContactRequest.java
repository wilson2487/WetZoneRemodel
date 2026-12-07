package com.wetzoneremodel.remodel.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContactRequest(
        @NotBlank(message = "請填寫姓名。")
        @Size(max = 80, message = "姓名不可超過 80 個字元。")
        String name,

        @NotBlank(message = "請填寫電話。")
        @Size(max = 30, message = "電話不可超過 30 個字元。")
        String phone,

        @Email(message = "Email 格式不正確。")
        @Size(max = 160, message = "Email 不可超過 160 個字元。")
        String email,

        @NotBlank(message = "請選擇服務項目。")
        @Size(max = 120, message = "服務項目不可超過 120 個字元。")
        String service,

        @Size(max = 100, message = "施工地區不可超過 100 個字元。")
        String area,

        @NotBlank(message = "請填寫詢問內容。")
        @Size(min = 8, max = 2000, message = "詢問內容需為 8 至 2000 個字元。")
        String message,

        @Size(max = 200, message = "欄位內容過長。")
        String website) {

    public boolean isSpam() {
        return website != null && !website.isBlank();
    }
}
