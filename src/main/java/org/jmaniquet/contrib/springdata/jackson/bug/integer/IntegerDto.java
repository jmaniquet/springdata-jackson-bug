package org.jmaniquet.contrib.springdata.jackson.bug.integer;

public class IntegerDto {

    private int intPrimitive;
    private Integer intObject;

    public int getIntPrimitive() {
        return intPrimitive;
    }
    public void setIntPrimitive(int intPrimitive) {
        this.intPrimitive = intPrimitive;
    }
	public Integer getIntObject() {
        return intObject;
    }
    public void setIntObject(Integer intObject) {
        this.intObject = intObject;
    }
}
