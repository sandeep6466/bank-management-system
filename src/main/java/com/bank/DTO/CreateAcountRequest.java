package com.bank.DTO;

import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAcountRequest {
	private String accountType;
	
	private Double initialBalance;

}
