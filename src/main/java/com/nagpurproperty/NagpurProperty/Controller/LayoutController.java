package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LayoutDto.LayoutHoldRequest;
import com.nagpurproperty.NagpurProperty.DTO.LayoutDto.LayoutRequestDto;
import com.nagpurproperty.NagpurProperty.Entity.Layout;
import com.nagpurproperty.NagpurProperty.Service.LayoutService;
import jakarta.annotation.security.PermitAll;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LayoutController {

    @Autowired
    private LayoutService layoutService;

    @PostMapping("/createLayout")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    ResponseEntity<Layout> createLayout(@RequestBody LayoutRequestDto layoutRequestDto){
        Layout createLayout=layoutService.createLayout(layoutRequestDto);
        return ResponseEntity.ok(createLayout);
    }

    @GetMapping("/show-layout")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    ResponseEntity<List<Layout>> showlayout(){
        List<Layout> showlayout=layoutService.showLayout();
        return ResponseEntity.ok(showlayout);
    }
    @GetMapping("/show-layout/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    ResponseEntity<Layout> showlayoutById(@PathVariable Long id){
        Layout showlayout =layoutService.showLayoutById(id);
        return ResponseEntity.ok(showlayout);
    }


    // @GetMapping("/layouts/project/{projectId}")
    // public ResponseEntity<List<Layout>> getLayoutsByProjectId(@PathVariable Long projectId) {
    //     List<Layout> layouts = layoutService.getLayoutsByProjectId(projectId);
    //     return ResponseEntity.ok(layouts);
    // }

    @PutMapping("/layouts/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Layout> updateLayout(@PathVariable Long id, @RequestBody LayoutRequestDto layoutDto) {
        Layout updatedLayout = layoutService.updateLayout(id, layoutDto);
        return ResponseEntity.ok(updatedLayout);
    }

    @DeleteMapping("/layouts/{layoutId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<String> deleteLayout(@PathVariable Long layoutId) {
        layoutService.deleteLayout(layoutId);
        return ResponseEntity.ok("Plot deleted successfully!");
    }
    @PatchMapping("/hold-layout/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Layout> holdLayoutRequest(@PathVariable Long id, @RequestBody LayoutHoldRequest layoutHoldRequest){
        Layout layout=layoutService.holdLayout(id,layoutHoldRequest);
        return ResponseEntity.ok().body(layout);

    }


}
