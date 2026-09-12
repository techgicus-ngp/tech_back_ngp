package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.IssueUpdateRequest;
import com.nagpurproperty.NagpurProperty.Entity.IssueStationeryProduct;
import com.nagpurproperty.NagpurProperty.Entity.Stationery;
import com.nagpurproperty.NagpurProperty.Repository.IssueStationeryProductRepository;
import com.nagpurproperty.NagpurProperty.Repository.StationeryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StationeryService {

    @Autowired
    private StationeryRepository stationeryRepository;

    @Autowired
    private IssueStationeryProductRepository issueProductRepository;


    public Stationery createStationery(Stationery stationery) {
        return stationeryRepository.save(stationery);
    }

    public List<Stationery> getAllStationery() {
        return stationeryRepository.findAll(Sort.by(Sort.Direction.DESC, "date"));
    }

    public Stationery getStationeryById(Long id) {
        return stationeryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stationery not found with ID: " + id));
    }

    public Stationery updateStationery(Long id, Stationery stationery) {
        Stationery existing = getStationeryById(id);
        existing.setAmount(stationery.getAmount());
        existing.setRemark(stationery.getRemark());
        existing.setQty(stationery.getQty());
        existing.setTotalPrice(stationery.getTotalPrice());
        existing.setDate(stationery.getDate());

        return stationeryRepository.save(existing);
    }

    public void deleteStationery(Long id) {
        stationeryRepository.deleteById(id);
    }


    public IssueStationeryProduct issueProduct(Long productId, String issueFrom, String issueTo, String productname, Double qty) {

        Stationery product = stationeryRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQty() < qty) {
            throw new RuntimeException("Insufficient stock");
        }

        // Reduce stock
        product.setQty((int) (product.getQty() - qty));
        product.setTotalPrice(product.getQty() * product.getAmount());
        stationeryRepository.save(product);

        // Save issue log
        IssueStationeryProduct issue = new IssueStationeryProduct();
        issue.setStationery(product);
        issue.setIssuefrom(issueFrom);
        issue.setIssueto(issueTo);
        issue.setProductname(productname);
        issue.setQty(qty);
        issue.setIssueDate(LocalDate.now());

        return issueProductRepository.save(issue);
    }

    public String deleteIssue(Long issueId) {

        IssueStationeryProduct issue = issueProductRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        // Get main product
        Stationery product = issue.getStationery();

        // Add back stock
        product.setQty((int) (product.getQty() + issue.getQty()));
        product.setTotalPrice(product.getQty() * product.getAmount());

        stationeryRepository.save(product);

        // Delete issue entry
        issueProductRepository.delete(issue);

        return "Issue deleted & stock updated";
    }

    public IssueStationeryProduct updateIssue(Long issueId, IssueUpdateRequest dto) {

        IssueStationeryProduct issue = issueProductRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        Stationery product = issue.getStationery();

        double oldQty = issue.getQty();
        double newQty = dto.getQty();

        // STOCK ADJUSTMENT
        if (newQty > oldQty) {
            double diff = newQty - oldQty;

            if (product.getQty() < diff) {
                throw new RuntimeException("Insufficient stock to increase issue qty");
            }

            product.setQty((int) (product.getQty() - diff));

        } else if (newQty < oldQty) {
            double diff = oldQty - newQty;
            product.setQty((int) (product.getQty() + diff));
        }

        // Update total price
        product.setTotalPrice(product.getQty() * product.getAmount());
        stationeryRepository.save(product);

        // Update issue entry
        issue.setIssuefrom(dto.getIssuefrom());
        issue.setIssueto(dto.getIssueto());
        issue.setProductname(dto.getProductname());
        issue.setQty(newQty);

        return issueProductRepository.save(issue);
    }

    public IssueStationeryProduct getIssueById(Long issueId) {
        return issueProductRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found with ID: " + issueId));
    }

}
