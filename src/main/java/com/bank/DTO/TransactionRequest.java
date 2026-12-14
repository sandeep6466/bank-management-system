package com.bank.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {
	
	private Long fromAccountId;// for transfer/withdraw
	
	private Long toaccontId; // for transfer/deposit
	
	private Double amount;

}
