package com.vil.dxl.payments;

import java.util.List;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.vil.dxl.payments.service.PaymentMandateTools;
import com.vil.dxl.payments.service.ProductDetailsService;

@SpringBootApplication
public class SpringAiMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiMcpServerApplication.class, args);
	}

	/*@Bean
	public List<ToolCallback> toolcallback(PaymentMandateTools paymentMandateTools) {
		return List.of(ToolCallbacks.from(paymentMandateTools));
	}*/

}
