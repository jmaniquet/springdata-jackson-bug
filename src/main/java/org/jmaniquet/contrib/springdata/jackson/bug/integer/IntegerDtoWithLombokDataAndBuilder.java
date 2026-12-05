package org.jmaniquet.contrib.springdata.jackson.bug.integer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IntegerDtoWithLombokDataAndBuilder implements IntegerDto {

    private int intPrimitive;
    private Integer intObject;
}
