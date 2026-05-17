package com.radian1001.projects.Lovable_clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bootstraps the Lovable Clone backend.
 *
 * Why this class exists:
 * Spring Boot needs a single startup class to initialize component scanning,
 * auto-configuration, and the application context.
 *
 * Where it is used:
 * This is the runtime entry point used by the IDE, Maven, or the packaged jar.
 *
 * TODO:
 * Add startup notes for security and infrastructure once those modules are finalized.
 */
@SpringBootApplication
public class LovableCloneApplication {

	/**
	 * Starts the Spring application.
	 *
	 * Where it is used:
	 * Called by the JVM when the backend process is launched.
	 */
	public static void main(String[] args) {
		SpringApplication.run(LovableCloneApplication.class, args);
	}

}
