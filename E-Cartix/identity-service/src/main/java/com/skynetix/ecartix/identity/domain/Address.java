package com.skynetix.ecartix.identity.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "addresses", indexes = @Index(name = "idx_addresses_user_id", columnList = "user_id"))
public class Address extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "address_type", nullable = false, length = 20)
    private String addressType;

    @Column(name = "recipient_name", nullable = false, length = 160)
    private String recipientName;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Column(name = "line1", nullable = false, length = 180)
    private String line1;

    @Column(name = "line2", length = 180)
    private String line2;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String state;

    @Column(name = "postal_code", nullable = false, length = 12)
    private String postalCode;

    @Column(nullable = false, length = 2)
    private String countryCode = "IN";

    @Column(name = "is_default", nullable = false)
    private boolean defaultAddress;

    protected Address() {
    }

    public Address(User user, String addressType, String recipientName, String phoneNumber,
                   String line1, String line2, String city, String state,
                   String postalCode, String countryCode, boolean defaultAddress) {
        this.user = user;
        this.addressType = addressType;
        this.recipientName = recipientName;
        this.phoneNumber = phoneNumber;
        this.line1 = line1;
        this.line2 = line2;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.countryCode = countryCode == null ? "IN" : countryCode.toUpperCase(java.util.Locale.ROOT);
        this.defaultAddress = defaultAddress;
    }
}
