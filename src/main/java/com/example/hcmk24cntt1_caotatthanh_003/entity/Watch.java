package com.example.hcmk24cntt1_caotatthanh_003.entity

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "watch")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Watch {
    @Id
    private Long id ;

    private String model_name;
    private String brand;
    private Double price;
    private String movement_type;
    private String status;
    private List<Watch> is_deleted;
}
