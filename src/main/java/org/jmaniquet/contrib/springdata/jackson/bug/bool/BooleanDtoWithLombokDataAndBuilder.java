package org.jmaniquet.contrib.springdata.jackson.bug.bool;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BooleanDtoWithLombokDataAndBuilder implements BooleanDto {

    private boolean booleanPrimitive;
    private Boolean booleanObject;
}
