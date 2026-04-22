package com.elevate.server.entities;
import java.util.List;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String password;

    @ElementCollection
    @CollectionTable(name = "user_completed_experiments", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "experiment_id")
    private List<Long> completedExperiments;


   
}







