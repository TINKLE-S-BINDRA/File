package com.example.example;

import com.example.example.model.SavingsRecord;
import com.example.example.repository.SavingsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SavingsControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SavingsRepository savingsRepository;

    @BeforeEach
    void setUp() {
        savingsRepository.deleteAll();
    }

    @Test
    void testListRecords() throws Exception {
        savingsRepository.save(new SavingsRecord(1L, "Alice", 5000, 5, "Savings-Deluxe"));

        mockMvc.perform(get("/savings"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("savingsRecords"))
                .andExpect(view().name("savings/list"));
    }

    @Test
    void testAddRecordSuccess() throws Exception {

        mockMvc.perform(post("/savings/add")
                        .param("customerNumber", "10")
                        .param("customerName", "Bob")
                        .param("customerDeposit", "3000")
                        .param("numberOfYears", "4")
                        .param("savingsType", "Savings-Deluxe"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/savings"));

        SavingsRecord saved = savingsRepository.findById(10L).orElse(null);

        assertThat(saved).isNotNull();
        assertThat(saved.getCustomerName()).isEqualTo("Bob");
    }

    @Test
    void testDeleteRecord() throws Exception {

        savingsRepository.save(
                new SavingsRecord(3L, "Del", 1000, 3, "Savings-Deluxe")
        );

        mockMvc.perform(get("/savings/delete/3"))
                .andExpect(status().is3xxRedirection());

        assertThat(savingsRepository.existsById(3L)).isFalse();
    }

    @Test
    void testProjectedInvestmentNotFound() throws Exception {

        mockMvc.perform(get("/savings/projected-investment/999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attributeExists("errorMessage"));
    }
}
