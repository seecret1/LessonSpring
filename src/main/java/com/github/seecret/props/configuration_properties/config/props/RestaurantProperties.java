package com.github.seecret.props.configuration_properties.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "app.restaurant")
//@Component
public class RestaurantProperties {

    private String name;

    private List<String> menu;

    private Map<String, EmployeeInfo> employees;

    @NestedConfigurationProperty
    private Address address;

    public String getName() {
        return name;
    }

    public List<String> getMenu() {
        return menu;
    }

    public Map<String, EmployeeInfo> getEmployees() {
        return employees;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMenu(List<String> menu) {
        this.menu = menu;
    }

    public void setEmployees(Map<String, EmployeeInfo> employees) {
        this.employees = employees;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
