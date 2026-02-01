package com.project.data.exporter.db_model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.project.data.exporter.db_model.Order.TABLE_NAME;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = TABLE_NAME)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Order extends BaseEntity {

    static final String TABLE_NAME = "orders";
    private static final String ORDERS_SEQUENCE = "orders_seq";

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = ORDERS_SEQUENCE)
    @SequenceGenerator(name = ORDERS_SEQUENCE, sequenceName = ORDERS_SEQUENCE)
    private Long id;

    @NotNull
    private String currency;

    @Email
    private String customerEmail;

    private String pickUpPointType;
    private String paymentType;

    @NotNull
    private BigDecimal orderCost;

    @NotNull
    private BigDecimal deliveryCost;

    private String orderStatus;
    private LocalDateTime promiseDateSentToClient;
    private LocalDateTime deliveryDateSentToClient;
    private String trackingNumber;
    private String paymentStatus;
    private String dispatchStatus;
    private String phone;
    private String city;
    private String zipCode;
    private String street;
    private String taxNumber;
    private String companyName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;
}