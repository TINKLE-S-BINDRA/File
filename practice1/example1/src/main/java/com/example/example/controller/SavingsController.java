package com.example.example.controller;

import com.example.example.model.InterestProjection;
import com.example.example.model.SavingsRecord;
import com.example.example.service.SavingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/savings")
public class SavingsController {

    private final SavingsService savingsService;

    @Autowired
    public SavingsController(SavingsService savingsService) {
        this.savingsService = savingsService;
    }

    // ----------------------------
    // LIST ALL SAVINGS RECORDS
    // ----------------------------
    @GetMapping
    public String listSavingsRecords(
            Model model,
            @ModelAttribute("errorMessage") String errorMessage,
            @ModelAttribute("message") String message) {

        model.addAttribute("savingsRecords", savingsService.getAllRecords());
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("message", message);
        return "savings/list";
    }

    // ----------------------------
    // ADD FORM
    // ----------------------------
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("savingsRecord", new SavingsRecord());
        return "savings/add";
    }

    // ----------------------------
    // PROCESS ADD FORM
    // ----------------------------
    @PostMapping("/add")
    public String addSavingsRecord(
            @Valid @ModelAttribute("savingsRecord") SavingsRecord savingsRecord,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "savings/add";
        }

        if (savingsService.getRecordById(savingsRecord.getCustomerNumber()) != null) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "The record you are trying to add is already exists!. Choose a different customer number.");
            return "redirect:/savings";
        }

        boolean success = savingsService.addRecord(savingsRecord);

        if (!success) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error adding record.");
            return "redirect:/savings";
        }

        redirectAttributes.addFlashAttribute("message", "Record added successfully!");
        return "redirect:/savings";
    }

    // ----------------------------
    // EDIT FORM
    // ----------------------------
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        SavingsRecord record = savingsService.getRecordById(id);

        if (record == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Record not found");
            return "redirect:/savings";
        }

        model.addAttribute("savingsRecord", record);
        return "savings/edit";
    }

    // ----------------------------
    // PROCESS EDIT FORM
    // ----------------------------
    @PostMapping("/edit/{id}")
    public String updateSavingsRecord(
            @PathVariable Long id,
            @Valid @ModelAttribute("savingsRecord") SavingsRecord savingsRecord,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "savings/edit";
        }

        // Keep ID stable
        savingsRecord.setCustomerNumber(id);

        savingsService.updateRecord(savingsRecord);

        redirectAttributes.addFlashAttribute("message", "Record updated successfully!");
        return "redirect:/savings";
    }

    // ----------------------------
    // DELETE RECORD
    // ----------------------------
    @GetMapping("/delete/{id}")
    public String deleteSavingsRecord(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        savingsService.deleteRecord(id);

        redirectAttributes.addFlashAttribute("message", "Record deleted successfully!");
        return "redirect:/savings";
    }

    // ----------------------------
    // PROJECTED INVESTMENT
    // ----------------------------
    @GetMapping("/projected-investment/{id}")
    public String showProjectedInvestment(@PathVariable Long id,
                                          Model model,
                                          RedirectAttributes redirectAttributes) {

        SavingsRecord record = savingsService.getRecordById(id);

        if (record == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Record not found");
            return "redirect:/savings";
        }

        List<InterestProjection> projections =
                savingsService.calculateProjectedInvestment(record);

        model.addAttribute("projections", projections);
        model.addAttribute("customerName", record.getCustomerName());
        model.addAttribute("customerNumber", record.getCustomerNumber());

        return "savings/projected-investment";
    }

    // ----------------------------
    // GENERIC FORM SUBMIT HANDLER
    // ----------------------------
    @PostMapping("/submit")
    public String handleFormSubmit(RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("message",
                "Form submitted successfully!");

        return "redirect:/savings";
    }
}
