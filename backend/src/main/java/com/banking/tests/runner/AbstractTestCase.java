package com.banking.tests.runner;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.dto.TestCaseStatus;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public abstract class AbstractTestCase implements TestCase {

    protected final ObjectMapper objectMapper;
    protected static final String BASE_URI = "http://localhost:8089";

    protected AbstractTestCase(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @FunctionalInterface
    protected interface TestBody {
        void execute(TestCaseResult result) throws Exception;
    }

    protected TestCaseResult run(TestBody body) {
        long start = System.currentTimeMillis();
        TestCaseResult result = new TestCaseResult();
        result.setName(getName());
        result.setCategory(getCategory());
        try {
            body.execute(result);
            result.setStatus(TestCaseStatus.PASSED);
        } catch (Throwable t) {
            result.setStatus(TestCaseStatus.FAILED);
            result.setErrorMessage(t.getMessage());
        } finally {
            result.setExecutionTimeMs(System.currentTimeMillis() - start);
        }
        return result;
    }

    protected Response post(String path, String payload) {
        return RestAssured.given()
                .baseUri(BASE_URI)
                .contentType("application/json")
                .body(payload)
                .post(path);
    }

    protected void assertStatus(Response response, int expected) {
        if (response.getStatusCode() != expected) {
            throw new AssertionError(
                    "Expected status code <" + expected + "> but was <" + response.getStatusCode() + ">"
            );
        }
    }
}
