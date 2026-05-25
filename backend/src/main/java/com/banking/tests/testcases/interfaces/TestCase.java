package com.banking.tests.testcases.interfaces;

import com.banking.tests.dto.TestCaseResult;

public interface TestCase {
    String getName();
    String getCategory();
    String getDescription();
    TestCaseResult execute();
}
