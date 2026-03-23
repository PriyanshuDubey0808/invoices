package com.example.invoice.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDto {

private Long id;
private String name;
private String email;
private String phone;
private String address;
}