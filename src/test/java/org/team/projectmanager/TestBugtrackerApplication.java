package org.team.projectmanager;

import org.springframework.boot.SpringApplication;

public class TestBugtrackerApplication {

	static void main(String[] args) {
		SpringApplication.from(BugtrackerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
