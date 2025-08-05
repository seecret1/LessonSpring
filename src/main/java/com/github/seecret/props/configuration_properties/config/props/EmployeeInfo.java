package com.github.seecret.props.configuration_properties.config.props;


public class EmployeeInfo {

    private PositionType position;

    private Integer salary;

    public PositionType getPosition() {
        return position;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setPosition(PositionType position) {
        this.position = position;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "EmployeeInfo{" +
                "position=" + position +
                ", salary=" + salary +
                '}';
    }
}
