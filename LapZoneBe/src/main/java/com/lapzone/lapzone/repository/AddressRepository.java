package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByProvinceCode(String provinceCode);
    List<Address> findByDistrictCode(String districtCode);
    List<Address> findByWardCode(String wardCode);
}

