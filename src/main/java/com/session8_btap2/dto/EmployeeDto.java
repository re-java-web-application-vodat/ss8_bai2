package com.session8_btap2.dto;

import jakarta.validation.constraints.*;

public class EmployeeDto {

    @Min(value = 18, message = "Tuổi phải >= 18")
    @Max(value = 60, message = "Tuổi phải <= 60")
    private int age;

    @Email(message = "Email không hợp lệ")
    @NotBlank(message = "Email không được để trống")
    private String email;

    public @Min(value = 18, message = "Tuổi phải >= 18") @Max(value = 60, message = "Tuổi phải <= 60") int getAge() {
        return age;
    }

    public void setAge(@Min(value = 18, message = "Tuổi phải >= 18") @Max(value = 60, message = "Tuổi phải <= 60") int age) {
        this.age = age;
    }

    public @Email(message = "Email không hợp lệ") @NotBlank(message = "Email không được để trống") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Email không hợp lệ") @NotBlank(message = "Email không được để trống") String email) {
        this.email = email;
    }
}
