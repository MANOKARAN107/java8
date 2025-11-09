package com.junit;

/**
 * MyTestSuite.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.junit
 * @created Feb 22, 2025
 */
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        TestOne.class,
        TestTwo.class
})

public class MyTestSuite {
}