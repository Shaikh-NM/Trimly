package com.nishan.dto;

import lombok.Data;

@Data
public class ServiceDTO {
    private Long id;

    private String Name;

    private String description;

    private int price;

    private int duration;

    private Long salonId;

    private Long category;

    private String image;
}
