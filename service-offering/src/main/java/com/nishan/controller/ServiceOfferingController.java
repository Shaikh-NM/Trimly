package com.nishan.controller;

import com.nishan.model.ServiceOffering;
import com.nishan.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/service-offerings")
public class ServiceOfferingController {
    private final ServiceOfferingService serviceOfferingService;

    @GetMapping("/salon/{id}")
    public ResponseEntity<Set<ServiceOffering>> getServicesBySalonId(
            @PathVariable("id") Long salonId,
            @RequestParam(required = false) Long categoryId
    ) {
        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getAllServiceBySalonId(salonId, categoryId);
        return ResponseEntity.ok(serviceOfferings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServiceById(
            @PathVariable("id") Long serviceId
    ) throws Exception {
        ServiceOffering serviceOffering = serviceOfferingService.getServiceById(serviceId);
        return ResponseEntity.ok(serviceOffering);
    }

    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServicesByIds(
            @PathVariable("ids") Set<Long> serviceIds
    ) throws Exception {
        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getServicesByIds(serviceIds);
        return ResponseEntity.ok(serviceOfferings);
    }
}
