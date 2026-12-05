package org.jmaniquet.contrib.springdata.jackson.bug.bool;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/boolean")
public class BooleanController {

    @Autowired
    private BooleanService booleanService;

    @PostMapping("/no-lombok")
    public ResponseEntity<Void> foo(@RequestBody BooleanDtoWithoutLombok foo) {
        booleanService.doNothing(foo);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/lombok/data-only")
    public ResponseEntity<Void> foo(@RequestBody BooleanDtoWithLombokData foo) {
        booleanService.doNothing(foo);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/lombok/data-and-builder")
    public ResponseEntity<Void> foo(@RequestBody BooleanDtoWithLombokDataAndBuilder foo) {
        booleanService.doNothing(foo);
        return ResponseEntity.ok().build();
    }
}
