package com.example.squareslist

import android.widget.ListView
import android.widget.SeekBar
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.equalTo
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private fun setProgress(value: Int) = activityRule.scenario.onActivity {
        it.findViewById<SeekBar>(R.id.seekBar).progress = value
    }

    private fun assertSquares(vararg expected: Int) {
        activityRule.scenario.onActivity {
            val adapter = it.findViewById<ListView>(R.id.listView).adapter
            assertEquals(expected.toList(), List(adapter.count) { i -> adapter.getItem(i) })
        }
        expected.forEach { square ->
            onData(equalTo(square)).inAdapterView(withId(R.id.listView))
                .check(matches(withText(square.toString())))
        }
    }

    private val twentySquares = IntArray(20) { (it + 1) * (it + 1) }

    @Test
    fun onCreate() {
        onView(withId(R.id.seekBar)).check(matches(isDisplayed()))
        onView(withId(R.id.listView)).check(matches(isDisplayed()))
        assertSquares()
    }

    @Test
    fun oneNumber() {
        setProgress(1)
        assertSquares(1)
    }

    @Test
    fun tenNumbers() {
        setProgress(10)
        assertSquares(1, 4, 9, 16, 25, 36, 49, 64, 81, 100)
    }

    @Test
    fun twentyNumbers() {
        setProgress(20)
        assertSquares(*twentySquares)
    }

    @Test
    fun leftBorderListView() {
        setProgress(5)
        setProgress(0)
        assertSquares()
    }

    @Test
    fun rightBorderListView() {
        setProgress(21)
        assertSquares(*twentySquares)
    }

    @Test
    fun listSurvivesRecreation() {
        setProgress(3)
        activityRule.scenario.recreate()
        assertSquares(1, 4, 9)
    }
}
