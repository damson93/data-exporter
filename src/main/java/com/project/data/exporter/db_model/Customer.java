package com.project.data.exporter.db_model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

import static com.project.data.exporter.db_model.Customer.TABLE_NAME;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = TABLE_NAME)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Customer extends BaseEntity {

    static final String TABLE_NAME = "customers";
    private static final String CUSTOMERS_SEQUENCE = "customers_seq";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CUSTOMERS_SEQUENCE)
    @SequenceGenerator(name = CUSTOMERS_SEQUENCE, sequenceName = CUSTOMERS_SEQUENCE)
    private Long id;

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @NotNull
    @Email
    private String email;

    private String phone;
    private String taxNumber;
    private String companyName;
    private String city;
    private String street;
    private String streetNumber;
    private String zipCode;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Order> orders = new ArrayList<>();
}