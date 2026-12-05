package org.jmaniquet.contrib.springdata.jackson.bug.integer;

import lombok.Data;

@Data
public class IntegerDtoWithLombokData implements IntegerDto {

    private int intPrimitive;
    private Integer intObject;
}
