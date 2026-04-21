package edu.commonwealthu.mrodriguez.cmsc230.test;

import java.util.ArrayList;
import java.util.List;

/**
 * A class representing a test case for SumLab.
 * Contains an ArrayList to use as input, as well as the expected sum.
 * This file is distributed to students, and students may alter it if they wish,
 * but it will be reverted to its initial state before auto-grading.
 */
public class TestCase {
    /**
     * The name of the test.
     */
    private final String name;

    /**
     * The input list to find the sum of.
     */
    private final ArrayList<Integer> input;

    /**
     * The expected sum.
     */
    private final int expected;

    /**
     * Construct a new test case with the specified values (no point value).
     * Intended for use by students writing their own tests.
     *
     * @param name     The name of the test.
     * @param input    The list to find the sum of.
     * @param expected The expected sum of that list.
     */
    public TestCase(String name, List<Integer> input, int expected) {
        this.name = name;
        this.input = (input == null) ? null : new ArrayList<>(input);
        this.expected = expected;
    }

    /**
     * Get the input list.
     *
     * @return The input list.
     */
    public ArrayList<Integer> getInput() {
        return input;
    }

    /**
     * Get the name of the test.
     *
     * @return The name of the test.
     */
    public String getName() {
        return name;
    }

    /**
     * Get the expected result.
     *
     * @return The expected result.
     */
    public int getExpected() {
        return expected;
    }
}