package com.world.monitor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.scheduling.enabled=false")
class MoitorApplicationTests {

	@Test
	void contextLoads() {
	}

}
