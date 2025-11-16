package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.*;
import com.lapzone.lapzone.entity.Address;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.AddressRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class AddressService {
    private static final String PROVINCES_API_BASE_URL = "https://provinces.open-api.vn/api";
    
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    // Lấy danh sách tỉnh/thành phố từ API ngoài
    public List<AddressDto> getProvinces() {
        try {
            String url = PROVINCES_API_BASE_URL + "/p/";
            ResponseEntity<List<ProvinceApiResponse>> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<ProvinceApiResponse>>() {}
            );

            List<ProvinceApiResponse> provinces = response.getBody();
            if (provinces == null) {
                return List.of();
            }

            return provinces.stream()
                    .map(p -> {
                        AddressDto dto = new AddressDto();
                        dto.setProvinceCode(p.getCode());
                        dto.setProvinceName(p.getName());
                        return dto;
                    })
                    .collect(Collectors.toList());
        } catch (RestClientException e) {
            log.error("Error fetching provinces from API: {}", e.getMessage(), e);
            return List.of();
        }
    }

    // Lấy danh sách quận/huyện theo tỉnh
    public List<AddressDto> getDistricts(String provinceCode) {
        try {
            String url = PROVINCES_API_BASE_URL + "/p/" + provinceCode + "?depth=2";
            ResponseEntity<ProvinceApiResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    ProvinceApiResponse.class
            );

            ProvinceApiResponse province = response.getBody();
            if (province == null || province.getDistricts() == null) {
                return List.of();
            }

            return province.getDistricts().stream()
                    .map(d -> {
                        AddressDto dto = new AddressDto();
                        dto.setProvinceCode(province.getCode());
                        dto.setProvinceName(province.getName());
                        dto.setDistrictCode(d.getCode());
                        dto.setDistrictName(d.getName());
                        return dto;
                    })
                    .collect(Collectors.toList());
        } catch (RestClientException e) {
            log.error("Error fetching districts from API for province {}: {}", provinceCode, e.getMessage(), e);
            return List.of();
        }
    }

    // Lấy danh sách phường/xã theo quận/huyện
    public List<AddressDto> getWards(String districtCode) {
        try {
            String url = PROVINCES_API_BASE_URL + "/d/" + districtCode + "?depth=2";
            ResponseEntity<DistrictApiResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    DistrictApiResponse.class
            );

            DistrictApiResponse district = response.getBody();
            if (district == null || district.getWards() == null) {
                return List.of();
            }

            // Chỉ trả về thông tin district và ward, không cần province
            return district.getWards().stream()
                    .map(w -> {
                        AddressDto dto = new AddressDto();
                        dto.setDistrictCode(district.getCode());
                        dto.setDistrictName(district.getName());
                        dto.setWardCode(w.getCode());
                        dto.setWardName(w.getName());
                        return dto;
                    })
                    .collect(Collectors.toList());
        } catch (RestClientException e) {
            log.error("Error fetching wards from API for district {}: {}", districtCode, e.getMessage(), e);
            return List.of();
        }
    }

    @Transactional
    public AddressDto createAddress(Long userId, CreateAddressRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Nếu set làm default, bỏ default của các address khác
        if (request.getIsDefault() != null && request.getIsDefault()) {
            List<Address> userAddresses = addressRepository.findAll().stream()
                    .filter(a -> a.getUsers() != null && a.getUsers().contains(user))
                    .collect(java.util.stream.Collectors.toList());
            userAddresses.forEach(a -> a.setIsDefault(false));
            addressRepository.saveAll(userAddresses);
        }

        Address address = new Address();
        address.setProvinceCode(request.getProvinceCode());
        address.setProvinceName(request.getProvinceName());
        address.setDistrictCode(request.getDistrictCode());
        address.setDistrictName(request.getDistrictName());
        address.setWardCode(request.getWardCode());
        address.setWardName(request.getWardName());
        address.setStreetAddress(request.getStreetAddress());
        address.setIsDefault(request.getIsDefault() != null ? request.getIsDefault() : false);

        // Tạo full address
        String fullAddress = String.format("%s, %s, %s, %s",
                request.getStreetAddress() != null ? request.getStreetAddress() : "",
                request.getWardName(),
                request.getDistrictName(),
                request.getProvinceName()).trim();
        address.setFullAddress(fullAddress);

        Address saved = addressRepository.save(address);
        
        // Link với user
        user.setAddress(saved);
        userRepository.save(user);

        return mapToDto(saved);
    }

    public List<AddressDto> getUserAddresses(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Lấy tất cả addresses có user này
        return addressRepository.findAll().stream()
                .filter(a -> a.getUsers() != null && a.getUsers().contains(user))
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public AddressDto updateAddress(Long addressId, CreateAddressRequest request) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        address.setProvinceCode(request.getProvinceCode());
        address.setProvinceName(request.getProvinceName());
        address.setDistrictCode(request.getDistrictCode());
        address.setDistrictName(request.getDistrictName());
        address.setWardCode(request.getWardCode());
        address.setWardName(request.getWardName());
        address.setStreetAddress(request.getStreetAddress());
        address.setIsDefault(request.getIsDefault() != null ? request.getIsDefault() : false);

        String fullAddress = String.format("%s, %s, %s, %s",
                request.getStreetAddress() != null ? request.getStreetAddress() : "",
                request.getWardName(),
                request.getDistrictName(),
                request.getProvinceName()).trim();
        address.setFullAddress(fullAddress);

        Address updated = addressRepository.save(address);
        return mapToDto(updated);
    }

    @Transactional
    public void deleteAddress(Long addressId) {
        addressRepository.deleteById(addressId);
    }

    private AddressDto mapToDto(Address address) {
        AddressDto dto = new AddressDto();
        dto.setId(address.getId());
        dto.setProvinceCode(address.getProvinceCode());
        dto.setProvinceName(address.getProvinceName());
        dto.setDistrictCode(address.getDistrictCode());
        dto.setDistrictName(address.getDistrictName());
        dto.setWardCode(address.getWardCode());
        dto.setWardName(address.getWardName());
        dto.setStreetAddress(address.getStreetAddress());
        dto.setFullAddress(address.getFullAddress());
        dto.setIsDefault(address.getIsDefault());
        return dto;
    }
}

