package com.klef.fsad.entity;


import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "hospital")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    

    private String status;

    // Constructors
    public Hospital() {}

    public Hospital(String name, String description, Date date, String status) {
        this.name = name;
        this.description = description;
       
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

   

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
