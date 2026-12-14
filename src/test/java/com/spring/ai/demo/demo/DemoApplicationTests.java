package com.spring.ai.demo.demo;

import com.spring.ai.demo.demo.helper.Helper;
import com.spring.ai.demo.demo.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void saveDataToVectorDatabase() {
		System.out.println("Saving data to database");
		this.chatService.save(Helper.getEmiratesPolicies());
		System.out.println("Data saved to DB");
	}

}
