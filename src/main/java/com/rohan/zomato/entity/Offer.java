package com.rohan.zomato.entity;

import com.rohan.zomato.enums.OfferStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "offers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String offerCode;

    private Double discountPercentage;

    private Double minimumOrderAmount;

    @Enumerated(EnumType.STRING)
    private OfferStatus status;
}
