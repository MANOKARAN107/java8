package com.junit;

/**
 * TestExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.junit
 * @created Feb 22, 2025
 */
import org.junit.Test;

import static org.junit.Assert.fail;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.equalTo;

public class TestExample {
    int a = -10;
    int b = -5;

    Example ex = new Example();

    @Test
    public void testIsPositive() {
        assertThat(ex.isPositive(a), equalTo(1));
        assertThat(ex.isPositive(b), equalTo(0));
    }
}