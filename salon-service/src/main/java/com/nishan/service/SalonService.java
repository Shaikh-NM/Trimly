package com.nishan.service;

import com.nishan.model.Salon;
import com.nishan.dto.SalonDTO;
import com.nishan.dto.UserDTO;

import java.util.List;

public interface SalonService {
    Salon createSalon(SalonDTO salon, UserDTO user);

    Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId) throws Exception;

    List<Salon> searchSalonByCity(String city);
}
