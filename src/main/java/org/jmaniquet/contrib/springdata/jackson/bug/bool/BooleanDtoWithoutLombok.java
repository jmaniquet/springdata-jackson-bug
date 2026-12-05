package org.jmaniquet.contrib.springdata.jackson.bug.bool;

public class BooleanDtoWithoutLombok implements BooleanDto {

    private boolean booleanPrimitive;
    private Boolean booleanObject;

    @Override
	public boolean isBooleanPrimitive() {
        return booleanPrimitive;
    }
    public void setBooleanPrimitive(boolean booleanPrimitive) {
        this.booleanPrimitive = booleanPrimitive;
    }
    @Override
	public Boolean getBooleanObject() {
        return booleanObject;
    }
    public void setBooleanObject(Boolean booleanObject) {
        this.booleanObject = booleanObject;
    }
}
