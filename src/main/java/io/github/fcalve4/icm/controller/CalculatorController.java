package io.github.fcalve4.icm.controller;

import io.github.fcalve4.icm.calculator.ICMCalculator;
import io.github.fcalve4.icm.model.IcmRequest;
import io.github.fcalve4.icm.model.IcmResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// -------------------------------------------------------------------------
/**
 *  Write a one-sentence summary of your class here.
 *  Follow it with additional details about its purpose, what abstraction
 *  it represents, and how to use it.
 * 
 *  @author fredd
 *  @version Jan 26, 2026
 */

@RestController
public class CalculatorController {
    
    private ICMCalculator calc;
    
    public CalculatorController() {
        calc = new ICMCalculator();
    }
    
    @PostMapping("/api/v1/icm/calculate")
    public ResponseEntity<IcmResponse> calculate(@RequestBody IcmRequest request) {
        IcmResponse result = calc.calculate(request);
        return ResponseEntity.ok(result);
    }


}
