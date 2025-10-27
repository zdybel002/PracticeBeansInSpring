package com.javastart.helloworld.springbeans.service;

public class JavaConfig {

    private final String timeOfInitialisation;

    private Integer dayOfMonth;

    public JavaConfig(String timeOfInitialisation) {
        this.timeOfInitialisation = timeOfInitialisation;
    }

    public String hello(){
        return "Hello from JavaConfig" + "time: " + timeOfInitialisation + "  dayOfMounth:  " +  dayOfMonth;
    }

    public void setDayOfMonth(Integer dayOfMonth) {
        this.dayOfMonth = dayOfMonth;
    }
}
