package com.example.To.Do.List.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)// ise value apne app har call per auto update hoti rahegi
    private Long id;
    private String tittle;
    private boolean completed;
}
