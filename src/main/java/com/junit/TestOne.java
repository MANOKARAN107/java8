package com.junit;

/**
 * TestOne.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.junit
 * @created Feb 22, 2025
 */
import org.junit.Test;
import static org.junit.Assert.fail;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.equalTo;

public class TestOne {
    String test = "Test one !";

    @Test
    public void test2() {
        assertThat(test, equalTo("Test one !"));
    }
}
