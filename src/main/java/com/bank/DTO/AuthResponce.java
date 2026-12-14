package com.bank.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

// athentication reponce with java web token
public class AuthResponce {
	private String token;
	private String tokenType=" bearer";

}
