package org.example.ex_03;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void domesticPaymentShouldSucceedWithoutHeaders() throws Exception {
        mockMvc.perform(post("/api/payments/domestic")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount":500000,"currency":"VND"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("DOMESTIC"))
                .andExpect(jsonPath("$.currency").value("VND"));
    }

    @Test
    void internationalPaymentShouldRequireOtp() throws Exception {
        mockMvc.perform(post("/api/payments/international")
                        .header("X-OTP", "123456")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount":200,"currency":"USD"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("INTERNATIONAL"))
                .andExpect(jsonPath("$.currency").value("USD"));
    }

    @Test
    void internationalPaymentShouldRejectInvalidOtp() throws Exception {
        mockMvc.perform(post("/api/payments/international")
                        .header("X-OTP", "000000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount":200,"currency":"USD"}
                                """))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("OTP không hợp lệ hoặc không được cung cấp"));
    }

    @Test
    void refundShouldRequireManagerRole() throws Exception {
        mockMvc.perform(post("/api/payments/refund")
                        .header("X-Role", "MANAGER")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"transactionCode":"TXN999","amount":100}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("REFUND"))
                .andExpect(jsonPath("$.transactionCode").value("TXN999"));
    }

    @Test
    void refundShouldRejectInvalidTransactionCode() throws Exception {
        mockMvc.perform(post("/api/payments/refund")
                        .header("X-Role", "MANAGER")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"transactionCode":"TXN999' OR '1'='1","amount":100}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Dữ liệu đầu vào không hợp lệ"));
    }

    @Test
    void refundShouldRejectNonManagerRole() throws Exception {
        mockMvc.perform(post("/api/payments/refund")
                        .header("X-Role", "USER")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"transactionCode":"TXN999","amount":100}
                                """))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value("Chỉ MANAGER mới được phép thực hiện hoàn tiền"));
    }
}

