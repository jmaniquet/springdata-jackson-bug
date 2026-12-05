package org.jmaniquet.contrib.springdata.jackson.bug.integer;

public class IntegerDtoWithoutLombok implements IntegerDto {

    private int intPrimitive;
    private Integer intObject;

    @Override
	public int getIntPrimitive() {
        return intPrimitive;
    }
    public void setIntPrimitive(int intPrimitive) {
        this.intPrimitive = intPrimitive;
    }
    @Override
	public Integer getIntObject() {
        return intObject;
    }
    public void setIntObject(Integer intObject) {
        this.intObject = intObject;
    }
}
