package com.banking.tests.service;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.dto.TestCaseSummary;
import com.banking.tests.testcases.interfaces.TestCase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TestCaseService {

    private final List<TestCase> testCases;

    public TestCaseService(List<TestCase> testCases) {
        this.testCases = testCases;
    }

    public List<TestCaseSummary> getAllTestCases(String filter) {
        return testCases.stream()
                .filter(tc -> filter == null || filter.isBlank()
                        || tc.getName().toLowerCase().contains(filter.toLowerCase()))
                .map(tc -> new TestCaseSummary(tc.getName(), tc.getCategory(), tc.getDescription()))
                .toList();
    }

    public List<TestCaseResult> runAllTestCases() {
        return testCases.stream()
                .map(TestCase::execute)
                .toList();
    }

    public TestCaseResult runTestCase(String name) {
        return testCases.stream()
                .filter(tc -> tc.getName().equalsIgnoreCase(name))
                .findFirst()
                .map(TestCase::execute)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Test case not found: " + name));
    }
}
