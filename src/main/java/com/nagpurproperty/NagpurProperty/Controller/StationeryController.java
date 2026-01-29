package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.IssueUpdateRequest;
import com.nagpurproperty.NagpurProperty.Entity.IssueStationeryProduct;
import com.nagpurproperty.NagpurProperty.Entity.Stationery;
import com.nagpurproperty.NagpurProperty.Service.StationeryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stationery")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
public class StationeryController {

    @Autowired
    private StationeryService stationeryService;

    @PostMapping("/create")
    public ResponseEntity<Stationery> createStationery(@RequestBody Stationery stationery) {
        return ResponseEntity.ok(stationeryService.createStationery(stationery));
    }

    @GetMapping
    public ResponseEntity<List<Stationery>> getAll() {
        return ResponseEntity.ok(stationeryService.getAllStationery());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stationery> getById(@PathVariable Long id) {
        return ResponseEntity.ok(stationeryService.getStationeryById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Stationery> update(@PathVariable Long id, @RequestBody Stationery stationery) {
        return ResponseEntity.ok(stationeryService.updateStationery(id, stationery));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        stationeryService.deleteStationery(id);
        return ResponseEntity.ok("Stationery deleted successfully");
    }


    //--------------------------Issue   Stationery Section-----------
    @PostMapping("/issue/{productId}")
    public ResponseEntity<IssueStationeryProduct> issueProduct(
            @PathVariable Long productId,
            @RequestBody Map<String, Object> request
    ) {
        String issueFrom = (String) request.get("issueFrom");
        String issueTo = (String) request.get("issueTo");
        String productname = (String) request.get("productname");
        Double qty = Double.valueOf(request.get("qty").toString());

        IssueStationeryProduct issued =
                stationeryService.issueProduct(productId, issueFrom, issueTo, productname, qty);

        return ResponseEntity.ok(issued);
    }

    @DeleteMapping("/issue/delete/{issueId}")
    public ResponseEntity<String> deleteIssue(@PathVariable Long issueId) {

        String result = stationeryService.deleteIssue(issueId);

        return ResponseEntity.ok(result);
    }
    @PutMapping("/issue/update/{issueId}")
    public ResponseEntity<IssueStationeryProduct> updateIssue(
            @PathVariable Long issueId,
            @RequestBody IssueUpdateRequest dto
    ) {
        IssueStationeryProduct updated = stationeryService.updateIssue(issueId, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/issue/{issueId}")
    public ResponseEntity<IssueStationeryProduct> getIssueById(@PathVariable Long issueId) {
        IssueStationeryProduct issue = stationeryService.getIssueById(issueId);
        return ResponseEntity.ok(issue);
    }



}
