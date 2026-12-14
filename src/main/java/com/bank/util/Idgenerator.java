package com.bank.util;

import java.util.concurrent.ThreadLocalRandom;

public class Idgenerator {
	
	public static String gerateAccountNumber()
	{
		 long rand =ThreadLocalRandom.current().nextLong(100000000L, 999999999L);
		return "ACC"+rand;
		
	}

}
