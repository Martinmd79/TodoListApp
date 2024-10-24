package com.example.todolist


import android.view.View
import android.view.ViewGroup
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anything
import org.hamcrest.Matchers.`is`
import org.hamcrest.TypeSafeMatcher
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class TasksSortingTest {

    @Rule
    @JvmField
    var mActivityScenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun tasksSortingTest() {
        // Add "Task B"
        onView(withId(R.id.newTaskBtn)).perform(click())
        onView(withId(R.id.name)).perform(typeText("Task B"), closeSoftKeyboard())
        onView(withId(R.id.desc)).perform(typeText("Description B"), closeSoftKeyboard())
        onView(withId(R.id.saveBtn)).perform(click())

        //  Add "Task A"
        onView(withId(R.id.newTaskBtn)).perform(click())
        onView(withId(R.id.name)).perform(typeText("Task A"), closeSoftKeyboard())
        onView(withId(R.id.desc)).perform(typeText("Description A"), closeSoftKeyboard())
        onView(withId(R.id.saveBtn)).perform(click())

        // Click the sort button
        onView(withId(R.id.sortButton)).perform(click())

        // Select "Alphabetically" in the sort dialog
        onView(withText("Alphabetically")).perform(click())

        // Verify that "Task A" is now at the first position (index 0)
        onView(withId(R.id.recyclerViewTasks))
            .perform(RecyclerViewActions.scrollToPosition<TaskViewHolder>(0))
        onView(allOf(withId(R.id.taskName), withText("Task A")))
            .check(matches(isDisplayed()))

    }
}
