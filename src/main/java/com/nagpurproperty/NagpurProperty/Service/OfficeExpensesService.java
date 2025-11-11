package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.AmountReceivedDTO;
import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.DashboardResponse;
import com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto.OfficeExpensesDTO;
import com.nagpurproperty.NagpurProperty.Entity.AmountReceived;
import com.nagpurproperty.NagpurProperty.Entity.OfficeExpenses;
import com.nagpurproperty.NagpurProperty.Repository.AmountReceivedRepository;
import com.nagpurproperty.NagpurProperty.Repository.OfficeExpensesRepository;
import jakarta.persistence.EntityNotFoundException;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfficeExpensesService {

    @Autowired
    private OfficeExpensesRepository officeExpensesRepository;

    @Autowired
    private AmountReceivedRepository amountReceivedRepository;

//    public OfficeExpenses createExpenses(OfficeExpenses officeExpenses) {
//        return officeExpensesRepository.save(officeExpenses);
//    }

    public OfficeExpenses createExpenses(OfficeExpenses officeExpenses) {
        // Step 1: Calculate total approved received amount
        double totalReceived = amountReceivedRepository.findByStatus("APPROVED")
                .stream()
                .mapToDouble(r -> r.getAmountReceived() != null ? r.getAmountReceived() : 0.0)
                .sum();

        // Step 2: Calculate total used (already saved expenses)
        double totalUsed = officeExpensesRepository.findAll()
                .stream()
                .mapToDouble(e -> e.getAmount() != null ? e.getAmount() : 0.0)
                .sum();

        // Step 3: Calculate remaining balance
        double balance = totalReceived - totalUsed;

        // Step 4: Validate
        if (officeExpenses.getAmount() > balance) {
            throw new RuntimeException("Insufficient balance. Available: " + balance);
        }

        // Step 5: Save valid expense
        return officeExpensesRepository.save(officeExpenses);
    }


    public List<OfficeExpenses> getAllExpenses() {
        return officeExpensesRepository.findAll();
    }

    public OfficeExpenses getExpenseById(Long id) {
        return officeExpensesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with ID: " + id));
    }

    public OfficeExpenses updateExpense(Long id, OfficeExpenses officeExpenses) {
        OfficeExpenses existing = getExpenseById(id);
        existing.setDate(officeExpenses.getDate());
        existing.setReciverName(officeExpenses.getReciverName());
        existing.setGiverName(officeExpenses.getGiverName());
        existing.setAmount(officeExpenses.getAmount());
        existing.setRemark(officeExpenses.getRemark());




        return officeExpensesRepository.save(existing);
    }


    public void deleteExpense(Long id) {
        officeExpensesRepository.deleteById(id);
    }

//    public DashboardResponse getDashboard() {
//        List<OfficeExpenses> expenses = officeExpensesRepository.findAll();
//        List<AmountReceived> received = amountReceivedRepository.findAll();
//
//        double totalAmount = received.stream()
//                .mapToDouble(r -> r.getAmountReceived() != null ? r.getAmountReceived() : 0.0)
//                .sum();
//
//        double usedAmount = expenses.stream()
//                .mapToDouble(e -> e.getAmount() != null ? e.getAmount() : 0.0)
//                .sum();
//
//        double balance = totalAmount - usedAmount;
//
//        // Convert AmountReceived -> DTO
//        List<AmountReceivedDTO> receivedDTOs = received.stream().map(r -> {
//            AmountReceivedDTO dto = new AmountReceivedDTO();
//            dto.setId(r.getId());
//            dto.setRemark(r.getRemark());
//            dto.setAmountReceived(r.getAmountReceived());
//            dto.setDate(r.getDate());
//            return dto;
//        }).toList();
//
//        // Convert OfficeExpenses -> DTO
//        List<OfficeExpensesDTO> expensesDTOs = expenses.stream().map(e -> {
//            OfficeExpensesDTO dto = new OfficeExpensesDTO();
//            dto.setId(e.getId());
//            dto.setDate(e.getDate().toString()); // LocalDate -> String
//            dto.setReciverName(e.getReciverName());
//            dto.setGiverName(e.getGiverName());
//            dto.setAmount(e.getAmount());
//            dto.setRemark(e.getRemark());
//            return dto;
//        }).toList();
//
//        DashboardResponse response = new DashboardResponse();
//        response.setTotalAmount(totalAmount);
//        response.setUsedAmount(usedAmount);
//        response.setBalanceAmount(balance);
//        response.setAmountReceived(receivedDTOs);
//        response.setOfficeExpenses(expensesDTOs);
//
//        return response;
//    }


    public DashboardResponse getDashboard() {
        List<OfficeExpenses> expenses = officeExpensesRepository.findAll();

        // Fetch only approved received amounts
        List<AmountReceived> received = amountReceivedRepository.findByStatus("APPROVED");

        double totalAmount = received.stream()
                .mapToDouble(r -> r.getAmountReceived() != null ? r.getAmountReceived() : 0.0)
                .sum();

        double usedAmount = expenses.stream()
                .mapToDouble(e -> e.getAmount() != null ? e.getAmount() : 0.0)
                .sum();

        double balance = totalAmount - usedAmount;

        // Convert AmountReceived -> DTO
        List<AmountReceivedDTO> receivedDTOs = received.stream().map(r -> {
            AmountReceivedDTO dto = new AmountReceivedDTO();
            dto.setId(r.getId());
            dto.setRemark(r.getRemark());
            dto.setAmountReceived(r.getAmountReceived());
            dto.setDate(r.getDate());
         //   dto.setStatus(r.getStatus());
            return dto;
        }).toList();

        // Convert OfficeExpenses -> DTO
        List<OfficeExpensesDTO> expensesDTOs = expenses.stream().map(e -> {
            OfficeExpensesDTO dto = new OfficeExpensesDTO();
            dto.setId(e.getId());
            dto.setDate(e.getDate().toString());
            dto.setReciverName(e.getReciverName());
            dto.setGiverName(e.getGiverName());
            dto.setAmount(e.getAmount());
            dto.setRemark(e.getRemark());
            return dto;
        }).toList();

        DashboardResponse response = new DashboardResponse();
        response.setTotalAmount(totalAmount);
        response.setUsedAmount(usedAmount);
        response.setBalanceAmount(balance);
        response.setAmountReceived(receivedDTOs);
        response.setOfficeExpenses(expensesDTOs);

        return response;
    }


//    public AmountReceived addReciveAmount(AmountReceivedDTO amountReceivedDTO) {
//        AmountReceived amountReceived= new AmountReceived();
//        amountReceived.setRemark(amountReceivedDTO.getRemark());
//        amountReceived.setAmountReceived(amountReceivedDTO.getAmountReceived());
//        amountReceived.setDate(amountReceivedDTO.getDate());
//        return amountReceivedRepository.save(amountReceived);
//    }

    public AmountReceived addReciveAmount(AmountReceivedDTO amountReceivedDTO) {
        AmountReceived amountReceived = new AmountReceived();
        amountReceived.setRemark(amountReceivedDTO.getRemark());
        amountReceived.setAmountReceived(amountReceivedDTO.getAmountReceived());
        amountReceived.setDate(amountReceivedDTO.getDate());
        amountReceived.setStatus("PENDING"); // user-added = pending
        return amountReceivedRepository.save(amountReceived);
    }


    public List<AmountReceived> getAlLRecivedAmount() {

        return amountReceivedRepository.findAll();
    }

    public String deleteRecivedAmount(Long id) {
         amountReceivedRepository.deleteById(id);
         return "Delete Amount Successfuly....!!";
    }

    public AmountReceived updateRecivedAmount(Long id, AmountReceived amountReceived) {
        AmountReceived amountReceived1=amountReceivedRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Id is not found " +id));

        amountReceived1.setRemark(amountReceived.getRemark());
        amountReceived1.setAmountReceived(amountReceived.getAmountReceived());
        amountReceived1.setDate(amountReceived.getDate());
        return amountReceivedRepository.save(amountReceived1);

    }

    public AmountReceived getAmountById(Long id) {
        return amountReceivedRepository.findById(id).orElseThrow(()-> new RuntimeException("Id is not Found"));
    }
}


