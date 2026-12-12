package com.example.calculator

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private fun assertAnswer(expected: String) {
        onView(withId(R.id.answer)).check(matches(withText(expected)))
    }

    private fun check(a: String, b: String, buttonId: Int, expected: String) {
        onView(withId(R.id.arg1)).perform(typeText(a), closeSoftKeyboard())
        onView(withId(R.id.arg2)).perform(typeText(b), closeSoftKeyboard())
        onView(withId(buttonId)).perform(click())
        assertAnswer(expected)
    }

    @Test
    fun addFuncTest() = check("84", "17", R.id.add, "101")

    @Test
    fun subFuncTest() = check("17", "84", R.id.subtr, "-67")

    @Test
    fun mulFuncTest() = check("84", "17", R.id.mul, "1428")

    @Test
    fun divFuncTest() = check("84", "17", R.id.divide, "4")

    @Test
    fun divByZeroTest() = check("12", "0", R.id.divide, "Div by zero")

    @Test
    fun emptyArgsTest() = check("", "", R.id.divide, "Input Error")

    @Test
    fun inputErrArg1Test() = check("12r", "1", R.id.divide, "Input Error")

    @Test
    fun inputErrArg2Test() = check("12", "1r", R.id.divide, "Input Error")

    @Test
    fun answerSurvivesRecreation() {
        check("84", "17", R.id.add, "101")
        activityRule.scenario.recreate()
        assertAnswer("101")
    }
}
