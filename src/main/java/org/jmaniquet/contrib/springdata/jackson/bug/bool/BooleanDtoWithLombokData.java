package org.jmaniquet.contrib.springdata.jackson.bug.bool;

import lombok.Data;

@Data
public class BooleanDtoWithLombokData implements BooleanDto {

    private boolean booleanPrimitive;
    private Boolean booleanObject;
}
