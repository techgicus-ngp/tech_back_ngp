package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.AmountReceivedDTO;
import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.DashboardResponse;
import com.nagpurproperty.NagpurProperty.Entity.AmountReceived;
import com.nagpurproperty.NagpurProperty.Entity.OfficeExpenses;
import com.nagpurproperty.NagpurProperty.Service.OfficeExpensesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/office-expenses")
@PreAuthorize("hasRole('Admin')")

public class OfficeExpensesController {

    @Autowired
    private OfficeExpensesService officeExpensesService;

    @PostMapping("/create")
    public ResponseEntity<OfficeExpenses> createOfficeExpenses(@RequestBody OfficeExpenses officeExpenses) {
        OfficeExpenses created = officeExpensesService.createExpenses(officeExpenses);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<OfficeExpenses>> getAllExpenses() {
        return ResponseEntity.ok(officeExpensesService.getAllExpenses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OfficeExpenses> getExpenseById(@PathVariable Long id) {
        OfficeExpenses expense = officeExpensesService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<OfficeExpenses> updateExpense(@PathVariable Long id, @RequestBody OfficeExpenses officeExpenses) {
        OfficeExpenses updated = officeExpensesService.updateExpense(id, officeExpenses);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
        officeExpensesService.deleteExpense(id);
        return ResponseEntity.ok("Expense deleted successfully");
    }

    @GetMapping("/show")
    public DashboardResponse getDashboardData() {
        return officeExpensesService.getDashboard();
    }

    @PostMapping("/add-Amount")
    public ResponseEntity<AmountReceived> addReciveAmount(@RequestBody AmountReceivedDTO amountReceivedDTO){
        AmountReceived amountReceived=officeExpensesService.addReciveAmount(amountReceivedDTO);
        return ResponseEntity.ok(amountReceived);
    }
    @GetMapping("/All-RecivedAmount")
    public ResponseEntity<List<AmountReceived>> getAlLRecivedAmount(){
        List<AmountReceived> recived=officeExpensesService.getAlLRecivedAmount();
        return ResponseEntity.ok(recived);
    }

    @GetMapping("/amount-by-id/{id}")
    public ResponseEntity<AmountReceived> getAmountById(@PathVariable Long id) {
        AmountReceived amountReceived = officeExpensesService.getAmountById(id);
        return ResponseEntity.ok(amountReceived);
    }

    @DeleteMapping("/deleteRecivedAmount/{id}")
    public String deleteRecivedAmount(@PathVariable Long id){
        return officeExpensesService.deleteRecivedAmount(id);
    }

    @PutMapping("/update-AmountRecived/{id}")
    public  ResponseEntity<AmountReceived> updateRecivedAmount(@PathVariable Long id,@RequestBody AmountReceived amountReceived){
        AmountReceived amountReceived1=officeExpensesService.updateRecivedAmount(id,amountReceived);
        return ResponseEntity.ok(amountReceived1);
    }
}




