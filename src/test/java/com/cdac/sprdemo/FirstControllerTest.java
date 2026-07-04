package com.cdac.sprdemo;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import com.cdac.sprdemo.controller.FirstController;

@WebMvcTest(FirstController.class)
public class FirstControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void testHello() throws Exception{
		mockMvc.perform(get("/api/hello"))
				.andExpect(status().isOk())
				.andExpect(content().string("Welcome to SpringBoot Demo for Devops"));
	}
	
	@Test
	public void testGreet() throws Exception{
		mockMvc.perform(get("/api/greet/Mahesh"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hello Mahesh"));
	}
	
	
	
}
