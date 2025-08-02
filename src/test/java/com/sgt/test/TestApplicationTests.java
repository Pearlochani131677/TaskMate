package com.sgt.test;

import com.sgt.test.Service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TestApplicationTests {

	@Autowired
	AuthService authService;

	@Test
	void contextLoads() {
		authService.sendMail("sedxcvbij","ochanipearl@gmail.com");
	}

}
