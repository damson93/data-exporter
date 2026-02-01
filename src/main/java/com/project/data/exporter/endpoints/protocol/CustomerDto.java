package com.project.data.exporter.endpoints.protocol;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Customer information")
public class CustomerDto {

    @Schema(description = "Customer's first name", example = "John")
    @NotNull
    private String firstName;

    @Schema(description = "Customer's last name", example = "Doe")
    @NotNull
    private String lastName;

    @Schema(description = "Primary contact email address", example = "john.doe@example.com")
    @NotNull
    @Email
    private String email;

    @Schema(description = "Contact phone number", example = "+442079460958")
    private String phone;

    @Schema(description = "Tax identification number (VAT/NIP)", example = "GB123456789")
    private String taxNumber;

    @Schema(description = "Full registered company name", example = "Global Solutions Ltd.")
    private String companyName;

    @Schema(description = "City of residence or registration", example = "London")
    private String city;

    @Schema(description = "Street name", example = "Baker Street")
    private String street;

    @Schema(description = "Building or apartment number", example = "221B")
    private String streetNumber;

    @Schema(description = "Postal or ZIP code", example = "NW1 6XE")
    private String zipCode;
}