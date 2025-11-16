package com.lapzone.lapzone.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "province_code")
    private String provinceCode; // Mã tỉnh/thành phố

    @Column(name = "province_name")
    private String provinceName;

    @Column(name = "district_code")
    private String districtCode; // Mã quận/huyện

    @Column(name = "district_name")
    private String districtName;

    @Column(name = "ward_code")
    private String wardCode; // Mã phường/xã

    @Column(name = "ward_name")
    private String wardName;

    @Column(name = "street_address")
    private String streetAddress; // Số nhà, tên đường

    @Column(name = "full_address", columnDefinition = "TEXT")
    private String fullAddress; // Địa chỉ đầy đủ đã format

    @Column(name = "is_default")
    private Boolean isDefault = false;

    @OneToMany(mappedBy = "address", fetch = FetchType.LAZY)
    private List<User> users;

    @OneToMany(mappedBy = "shippingAddress", fetch = FetchType.LAZY)
    private List<Order> orders;
}

