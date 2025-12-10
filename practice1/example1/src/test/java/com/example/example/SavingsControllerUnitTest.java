package com.example.example;


import com.example.example.controller.SavingsController;
import com.example.example.model.InterestProjection;
import com.example.example.model.SavingsRecord;
import com.example.example.service.SavingsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SavingsControllerUnitTest {

    @Mock
    private SavingsService savingsService;

    @Mock
    private Model model;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private SavingsController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // LIST
    @Test
    void testListSavingsRecords() {
        List<SavingsRecord> list = List.of(
                new SavingsRecord(1L, "Alice", 5000.0, 5, "Savings-Deluxe")
        );

        when(savingsService.getAllRecords()).thenReturn(list);

        String view = controller.listSavingsRecords(model);

        verify(model).addAttribute("savingsRecords", list);
        assertEquals("savings/list", view);
    }

    // SHOW ADD FORM
    @Test
    void testShowAddForm() {
        String view = controller.showAddForm(model);

        verify(model).addAttribute(eq("savingsRecord"), any(SavingsRecord.class));
        assertEquals("savings/add", view);
    }

    // ADD SUCCESS
    @Test
    void testAddRecordSuccess() {
        SavingsRecord rec = new SavingsRecord(10L, "Bob", 3000, 4, "Savings-Deluxe");

        when(savingsService.getRecordById(10L)).thenReturn(null);
        when(savingsService.addRecord(rec)).thenReturn(true);

        String view = controller.addRecord(rec, null, redirectAttributes);

        verify(savingsService).addRecord(rec);
        verify(redirectAttributes).addFlashAttribute("message", "Savings record added successfully.");
        assertEquals("redirect:/savings", view);
    }

    // ADD DUPLICATE
    @Test
    void testAddRecordDuplicate() {
        SavingsRecord rec = new SavingsRecord(5L, "Ana", 2000, 4, "Savings-Deluxe");

        when(savingsService.getRecordById(5L)).thenReturn(rec);

        String view = controller.addRecord(rec, null, redirectAttributes);

        verify(redirectAttributes).addFlashAttribute("errorMessage", "Customer number already exists.");
        verify(savingsService, never()).addRecord(any());
        assertEquals("redirect:/savings", view);
    }

    // ADD FAILURE
    @Test
    void testAddRecordServiceFailure() {
        SavingsRecord rec = new SavingsRecord(20L, "Fail", 1500, 3, "Savings-Deluxe");

        when(savingsService.getRecordById(20L)).thenReturn(null);
        when(savingsService.addRecord(rec)).thenReturn(false);

        String view = controller.addRecord(rec, null, redirectAttributes);

        verify(redirectAttributes).addFlashAttribute("errorMessage", "Failed to add record.");
        assertEquals("redirect:/savings", view);
    }

    // SHOW EDIT FORM FOUND
    @Test
    void testShowEditFormFound() {
        SavingsRecord rec = new SavingsRecord(1L, "Editor", 1000, 5, "Savings-Deluxe");

        when(savingsService.getRecordById(1L)).thenReturn(rec);

        String view = controller.showEditForm(1L, model);

        verify(model).addAttribute("savingsRecord", rec);
        assertEquals("savings/edit", view);
    }

    // SHOW EDIT FORM NOT FOUND
    @Test
    void testShowEditFormNotFound() {
        when(savingsService.getRecordById(99L)).thenReturn(null);

        String view = controller.showEditForm(99L, model);

        verify(model).addAttribute("errorMessage", "Savings record not found.");
        assertEquals("redirect:/savings", view);
    }

    // UPDATE
    @Test
    void testUpdateRecordSuccess() {
        SavingsRecord rec = new SavingsRecord(7L, "Updated", 2500, 4, "Savings-Deluxe");

        String view = controller.updateRecord(7L, rec, null, redirectAttributes);

        verify(savingsService).updateRecord(rec);
        verify(redirectAttributes).addFlashAttribute("message", "Record updated successfully.");
        assertEquals("redirect:/savings", view);
    }

    // DELETE
    @Test
    void testDeleteRecord() {
        String view = controller.deleteRecord(3L, redirectAttributes);

        verify(savingsService).deleteRecord(3L);
        verify(redirectAttributes).addFlashAttribute("message", "Record deleted successfully.");
        assertEquals("redirect:/savings", view);
    }

    // PROJECTED INVESTMENT SUCCESS
    @Test
    void testProjectedInvestmentSuccess() {
        SavingsRecord rec = new SavingsRecord(9L, "Proj", 3000, 4, "Savings-Deluxe");

        when(savingsService.getRecordById(9L)).thenReturn(rec);
        when(savingsService.calculateProjectedInvestment(rec))
                .thenReturn(List.of(new InterestProjection(1, 3000, 100, 3100)));

        String view = controller.projectedInvestment(9L, model);

        verify(model).addAttribute(eq("projections"), any());
        verify(model).addAttribute("customerName", "Proj");
        verify(model).addAttribute("customerNumber", 9L);

        assertEquals("savings/projected-investment", view);
    }

    // PROJECTED NOT FOUND
    @Test
    void testProjectedInvestmentNotFound() {
        when(savingsService.getRecordById(100L)).thenReturn(null);

        String view = controller.projectedInvestment(100L, model);

        verify(model).addAttribute("errorMessage", "Savings record not found.");
        assertEquals("redirect:/savings", view);
    }

    // SUBMIT
    @Test
    void testSubmit() {
        String view = controller.handleSubmit(redirectAttributes);

        verify(redirectAttributes).addFlashAttribute("message", "Form submitted.");
        assertEquals("redirect:/savings", view);
    }
}
