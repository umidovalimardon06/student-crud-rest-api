package com.umidov.springbootrestapicrud.enitity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Table
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String fullName;
    private String email;
    private String address;
}
