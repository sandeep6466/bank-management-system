package com.bank.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
// login request Dto
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {
	 private String email;
	 private String password;

}
