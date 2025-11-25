package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

	@PostMapping("bank/openAccount")
	String openAccount(@RequestBody Customer customer) {
		BnakService bs = new BnakService();
		String nsg = bs.addAccount(customer);

		return nsg;
	}

}
