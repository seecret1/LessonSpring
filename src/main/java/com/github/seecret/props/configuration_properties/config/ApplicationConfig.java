package com.github.seecret.props.configuration_properties.config;

import com.github.seecret.props.configuration_properties.config.props.RestaurantProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(RestaurantProperties.class)
public class ApplicationConfig {

//    @ConfigurationProperties(prefix = "app.restaurant")
//    @Bean
//    public RestaurantProperties restaurantProperties() {
//        return new RestaurantProperties();
//    }
}
