package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.AmountReceivedDTO;
import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.DashboardResponse;
import com.nagpurproperty.NagpurProperty.Entity.AmountReceived;
import com.nagpurproperty.NagpurProperty.Entity.OfficeExpenses;
import com.nagpurproperty.NagpurProperty.Repository.AmountReceivedRepository;
import com.nagpurproperty.NagpurProperty.Service.OfficeExpensesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/office-expenses")
public class OfficeExpensesController {

    @Autowired
    private OfficeExpensesService officeExpensesService;


    @Autowired
    private AmountReceivedRepository amountReceivedRepository;

//    @PostMapping("/create")
//    public ResponseEntity<OfficeExpenses> createOfficeExpenses(@RequestBody OfficeExpenses officeExpenses) {
//        OfficeExpenses created = officeExpensesService.createExpenses(officeExpenses);
//        return ResponseEntity.ok(created);
//    }


    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<?> createOfficeExpenses(@RequestBody OfficeExpenses officeExpenses) {
        try {
            OfficeExpenses created = officeExpensesService.createExpenses(officeExpenses);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @GetMapping
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<List<OfficeExpenses>> getAllExpenses() {
        return ResponseEntity.ok(officeExpensesService.getAllExpenses());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<OfficeExpenses> getExpenseById(@PathVariable Long id) {
        OfficeExpenses expense = officeExpensesService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<OfficeExpenses> updateExpense(@PathVariable Long id, @RequestBody OfficeExpenses officeExpenses) {
        OfficeExpenses updated = officeExpensesService.updateExpense(id, officeExpenses);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
        officeExpensesService.deleteExpense(id);
        return ResponseEntity.ok("Expense deleted successfully");
    }

    @GetMapping("/show")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public DashboardResponse getDashboardData() {
        return officeExpensesService.getDashboard();
    }

    @PostMapping("/add-Amount")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<AmountReceived> addReciveAmount(@RequestBody AmountReceivedDTO amountReceivedDTO){
        AmountReceived amountReceived=officeExpensesService.addReciveAmount(amountReceivedDTO);
        return ResponseEntity.ok(amountReceived);
    }

    @PutMapping("/approve-amount/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<String> approveAmount(@PathVariable Long id) {
        AmountReceived amount = amountReceivedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amount not found"));
        amount.setStatus("APPROVED");
        amountReceivedRepository.save(amount);
        return ResponseEntity.ok("Amount approved successfully");
    }

    @GetMapping("/approved-amounts")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<List<AmountReceived>> getApprovedAmounts() {
        List<AmountReceived> list = amountReceivedRepository.findByStatus("APPROVED");
        return ResponseEntity.ok(list);
    }

    @GetMapping("/All-RecivedAmount")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<List<AmountReceived>> getAlLRecivedAmount(){
        List<AmountReceived> recived=officeExpensesService.getAlLRecivedAmount();
        return ResponseEntity.ok(recived);
    }

    @GetMapping("/amount-by-id/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public ResponseEntity<AmountReceived> getAmountById(@PathVariable Long id) {
        AmountReceived amountReceived = officeExpensesService.getAmountById(id);
        return ResponseEntity.ok(amountReceived);
    }

    @DeleteMapping("/deleteRecivedAmount/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public String deleteRecivedAmount(@PathVariable Long id){
        return officeExpensesService.deleteRecivedAmount(id);
    }

    @PutMapping("/update-AmountRecived/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Accountant')")
    public  ResponseEntity<AmountReceived> updateRecivedAmount(@PathVariable Long id,@RequestBody AmountReceived amountReceived){
        AmountReceived amountReceived1=officeExpensesService.updateRecivedAmount(id,amountReceived);
        return ResponseEntity.ok(amountReceived1);
    }
}




