package com.example.todolist


import android.graphics.Paint
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withParent
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.`is`
import org.hamcrest.TypeSafeMatcher
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class TaskCompletionTest {

    @Rule
    @JvmField
    var mActivityScenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun taskCompletionTest() {
        //  Add the first task
        onView(withId(R.id.newTaskBtn)).perform(click())
        onView(withId(R.id.name)).perform(typeText("First Task"), closeSoftKeyboard())
        onView(withId(R.id.desc)).perform(typeText("First Description"), closeSoftKeyboard())
        onView(withId(R.id.saveBtn)).perform(click())

        //  Add the second task
        onView(withId(R.id.newTaskBtn)).perform(click())
        onView(withId(R.id.name)).perform(typeText("Second Task"), closeSoftKeyboard())
        onView(withId(R.id.desc)).perform(typeText("Second Description"), closeSoftKeyboard())
        onView(withId(R.id.saveBtn)).perform(click())

        //  Click the complete button for the first task (index 0)
        onView(withId(R.id.recyclerViewTasks))
            .perform(
                RecyclerViewActions.actionOnItemAtPosition<TaskViewHolder>(
                    0, clickChildViewWithId(R.id.completeButton)
                )
            )

        // Verify that the first task has moved to the second position (index 1)
        onView(withId(R.id.recyclerViewTasks))
            .perform(RecyclerViewActions.scrollToPosition<TaskViewHolder>(1))

        // Verify that the completed task ("First Task") is now at the second position
        onView(withText("First Task"))
            .check(matches(isDisplayed()))

        //  Verify that the task name and description are crossed off
        onView(
            allOf(
                withId(R.id.taskName),
                withText("First Task")
            )
        ).check(matches(hasStrikeThrough()))

        onView(
            allOf(
                withId(R.id.taskDescription),
                withText("First Description")
            )
        ).check(matches(hasStrikeThrough()))
    }

    // Helper function to click on a child view in a RecyclerView item (completeButton)
    private fun clickChildViewWithId(id: Int) =
        ViewActions.actionWithAssertions(object : ViewAction {
            override fun getConstraints(): Matcher<View> = isAssignableFrom(View::class.java)
            override fun getDescription() = "Click on a child view with specified id."
            override fun perform(uiController: UiController?, view: View) {
                val v = view.findViewById<View>(id)
                v.performClick()
            }
        })

    // Custom matcher to check if the text has a strike-through
    private fun hasStrikeThrough(): Matcher<View> {
        return object : TypeSafeMatcher<View>() {
            override fun describeTo(description: Description) {
                description.appendText("has strike-through")
            }

            override fun matchesSafely(view: View): Boolean {
                return (view as TextView).paintFlags and Paint.STRIKE_THRU_TEXT_FLAG != 0
            }
        }
    }
}
