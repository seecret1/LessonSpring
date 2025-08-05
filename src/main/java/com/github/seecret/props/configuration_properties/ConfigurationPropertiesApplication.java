package com.github.seecret.props.configuration_properties;

import com.github.seecret.props.configuration_properties.config.props.RestaurantProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class ConfigurationPropertiesApplication {

	@Autowired
	private RestaurantProperties restaurantProperties;

	public static void main(String[] args) {
		SpringApplication.run(ConfigurationPropertiesApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onReady() {
		System.out.println("Name: " + restaurantProperties.getName());
		System.out.println("Menu: " + restaurantProperties.getMenu());
		System.out.println("Employees: " + restaurantProperties.getEmployees());
		System.out.println("Address: " + restaurantProperties.getAddress());
	}
}
