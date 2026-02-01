package com.project.data.exporter.endpoints.protocol;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Order details")
public class OrderDto {

    @Schema(description = "Internal database ID of the associated customer", example = "1")
    @NotNull
    private Long customerId;

    @Schema(description = "Currency code (ISO 4217)", example = "USD")
    @NotNull
    private String currency;

    @Schema(description = "Email address for order notifications", example = "orders@example.com")
    @Email
    private String customerEmail;

    @Schema(description = "Type of the designated pick-up point", example = "LOCKER")
    private String pickUpPointType;

    @Schema(description = "Selected payment method", example = "PAYPAL")
    private String paymentType;

    @Schema(example = "499.99")
    @NotNull
    private BigDecimal orderCost;

    @Schema(example = "15.50")
    @NotNull
    private BigDecimal deliveryCost;

    @Schema(example = "PROCESSING")
    private String orderStatus;

    @Schema(description = "Logistics tracking number", example = "TRACK123456789")
    private String trackingNumber;

    @Schema(description = "Tax identification number for the order", example = "US987654321")
    private String taxNumber;

    @Schema(description = "Company name associated with the order", example = "Global Logistics Inc.")
    private String companyName;

    @Schema(description = "Contact phone number for delivery", example = "+1555123456")
    private String phone;

    @Schema(description = "Current payment status", example = "PAID")
    private String paymentStatus;

    @Schema(description = "Current dispatch/shipping status", example = "SHIPPED")
    private String dispatchStatus;

    @Schema(description = "Estimated delivery date promised to the client")
    private LocalDateTime promiseDateSentToClient;

    @Schema(description = "Actual delivery date sent to the client")
    private LocalDateTime deliveryDateSentToClient;

    @Schema(description = "Shipping city", example = "New York")
    private String city;

    @Schema(description = "Shipping street address", example = "5th Avenue")
    private String street;

    @Schema(description = "Shipping postal code", example = "10001")
    private String zipCode;
}