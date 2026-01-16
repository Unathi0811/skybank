package com.skybankingsytem.skybank.user.model;
import com.skybankingsytem.skybank.customer.model.CustomerModel;
import com.skybankingsytem.skybank.user.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String name;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role; // CUSTOMER, ADMIN

    @OneToOne
    @JoinColumn(name = "customer_id")
    private CustomerModel customer; // optional
}
