package org.example.ex_03.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull(message = "amount không được để trống")
    @Positive(message = "amount phải lớn hơn 0")
    private Double amount;

    @NotBlank(message = "currency không được để trống")
    @Pattern(regexp = "^[A-Z]{3}$", message = "currency phải là mã tiền tệ 3 ký tự in hoa, ví dụ USD hoặc VND")
    private String currency;
}

