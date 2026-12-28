package com.example.telcoportal;

import com.example.telcoportal.service.interfaces.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockHttpSession;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
class PortalTest {
    @Autowired MockMvc mvc;
    @Autowired CustomerService customers;
    @Test void optionalAndErrors() throws Exception {
        assertTrue(customers.cariCustomer("081234567890").isPresent());
        assertTrue(customers.cariCustomer("080000000000").isEmpty());
        mvc.perform(get("/api/v1/dashboard/usage").param("msisdn","081234567890"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.data.balance").isNumber());
        mvc.perform(get("/api/v1/dashboard/usage").param("msisdn","080000000000").header("Accept-Language","en"))
            .andExpect(status().isNotFound()).andExpect(jsonPath("$.kode").value("CUSTOMER_NOT_FOUND"))
            .andExpect(jsonPath("$.message").value("MSISDN number not found."));
    }
    @Test void core() throws Exception {
        mvc.perform(get("/api/v1/packages")).andExpect(status().isOk()).andExpect(jsonPath("$.data[0].price").isNumber()).andExpect(jsonPath("$.data[0].isFavorite").isBoolean());
        mvc.perform(get("/api/v1/wallet/balance")).andExpect(status().isOk()).andExpect(jsonPath("$.data.balance").isNumber());
        mvc.perform(get("/api/v1/profile")).andExpect(status().isOk()).andExpect(jsonPath("$.data.nikMasked").exists());
        mvc.perform(post("/api/v1/vouchers/redeem").contentType("application/json").content("{\"code\":\"EXPIRED2026\"}"))
            .andExpect(status().isConflict()).andExpect(jsonPath("$.kode").value("VOUCHER_EXPIRED"));
        mvc.perform(post("/api/v1/wallet/payments").contentType("application/json").content("{\"amount\":-1,\"method\":\"qris\"}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value("failed"));
        mvc.perform(post("/api/v1/vouchers/redeem").contentType("application/json").content("{\"code\":\"TELCO2026EXTRA\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.data.message").isString());
        mvc.perform(post("/api/v1/vouchers/redeem").contentType("application/json").content("{\"code\":\"TELCO2026EXTRA\"}"))
            .andExpect(status().isConflict()).andExpect(jsonPath("$.kode").value("VOUCHER_ALREADY_REDEEMED"));
    }
    @Test void loginSession() throws Exception {
        mvc.perform(post("/api/v1/auth/login").contentType("application/json"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.kode").value("INVALID_DATA"))
            .andExpect(jsonPath("$.message").value("Invalid data."));
        var result=mvc.perform(post("/api/v1/auth/login").contentType("application/json").content("{\"msisdn\":\"081234567890\",\"otp\":\"123456\"}"))
            .andExpect(status().isOk()).andReturn();
        var session=(MockHttpSession)result.getRequest().getSession(false);
        mvc.perform(get("/api/v1/auth/session").session(session)).andExpect(status().isOk()).andExpect(jsonPath("$.data.msisdn").value("081234567890"));
    }
    @Test void otherRoutes() throws Exception {
        mvc.perform(post("/api/v1/packages/pkg-01/purchases")).andExpect(status().isCreated()).andExpect(jsonPath("$.data.status").value("pending"));
        mvc.perform(get("/api/v1/profile/family")).andExpect(status().isOk()).andExpect(jsonPath("$.data.members").isArray());
        mvc.perform(get("/api/v1/sim/numbers")).andExpect(status().isOk()).andExpect(jsonPath("$.data[0].msisdn").isString());
    }
}
