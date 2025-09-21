package com.nishan.controller;

import com.nishan.mapper.SalonMapper;
import com.nishan.model.Salon;
import com.nishan.dto.SalonDTO;
import com.nishan.dto.UserDTO;
import com.nishan.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/salons")
public class
SalonController {
    private final SalonService salonService;

    @PostMapping("/")
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.createSalon(salonDTO, userDTO);
        SalonDTO salonMaptoDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonMaptoDTO);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SalonDTO> updateSalon(@PathVariable("id") Long salonId,
                                                @RequestBody SalonDTO salonDTO
    ) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.updateSalon(salonDTO, userDTO, salonId);
        SalonDTO salonMapToDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonMapToDTO);
    }

    @GetMapping("/")
    public ResponseEntity<List<SalonDTO>> getSalons(@RequestBody SalonDTO salonDTO) {
        List<Salon> salons = salonService.getAllSalons();
        List<SalonDTO> salonMapToDTO = salons.stream()
                .map(SalonMapper::mapToDTO)
                .toList();
        return ResponseEntity.ok(salonMapToDTO);
    }

    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDTO> getSalonById(@PathVariable("salonId") Long id) throws Exception {
        Salon salon = salonService.getSalonById(id);
        SalonDTO salonMapToDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonMapToDTO);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>> searchSalonsByCity(@RequestParam("city") String city, @RequestBody SalonDTO salonDTO) throws Exception {
        List<Salon> salons = salonService.searchSalonByCity(city);
        List<SalonDTO> salonMapToDTO = salons.stream()
                .map(SalonMapper::mapToDTO)
                .toList();
        return ResponseEntity.ok(salonMapToDTO);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<SalonDTO> getSalonByOwnerId(@PathVariable("ownerId") Long id, @RequestBody SalonDTO salonDTO) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.getSalonByOwnerId(userDTO.getId());
        SalonDTO salonMapToDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonMapToDTO);
    }
}
