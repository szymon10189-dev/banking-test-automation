package com.banking.tests.controller;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.dto.TestCaseSummary;
import com.banking.tests.service.TestCaseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test-cases")
@CrossOrigin(origins = "http://localhost:5173")
public class TestCaseController {

    private final TestCaseService testCaseService;

    public TestCaseController(TestCaseService testCaseService) {
        this.testCaseService = testCaseService;
    }

    @GetMapping
    public ResponseEntity<List<TestCaseSummary>> getAllTestCases(
            @RequestParam(required = false) String filter) {
        return ResponseEntity.ok(testCaseService.getAllTestCases(filter));
    }

    @PostMapping("/run-all")
    public ResponseEntity<List<TestCaseResult>> runAllTestCases() {
        return ResponseEntity.ok(testCaseService.runAllTestCases());
    }

    @PostMapping("/{name}/run")
    public ResponseEntity<TestCaseResult> runTestCase(@PathVariable String name) {
        return ResponseEntity.ok(testCaseService.runTestCase(name));
    }
}
