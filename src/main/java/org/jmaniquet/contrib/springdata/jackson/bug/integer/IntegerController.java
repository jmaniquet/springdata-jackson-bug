package org.jmaniquet.contrib.springdata.jackson.bug.integer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/integer")
public class IntegerController {

    @Autowired
    private IntegerService integerService;

    @PostMapping("/no-lombok")
    public ResponseEntity<Void> foo(@RequestBody IntegerDto foo) {
        integerService.doNothing(foo);
        return ResponseEntity.ok().build();
    }
}
