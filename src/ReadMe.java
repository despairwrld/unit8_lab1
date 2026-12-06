public class ReadMe {
    /* # Lab Reflection: Git Version Control + Debugging (BuggyProgram)

        ## Student Name
        Addison Wiseman

            ## GitHub Repository URL
    https://github.com/despairwrld/unit8_lab1/tree/master

            ---

            # Commit 1: Initial Commit

            ## What did you include in this commit?
            I included the original BuggyProgram starter code and the project files needed to begin the lab.
            -

            ## What was the purpose of this commit?
            The purpose was to save the original version of the project before making any changes.
            This gave me a starting point to track my progress and compare the code as I fixed each issue.
            -

            ---

            # Commit 2: Task 1 (getGrade)

            ## Which tests in Task1Test were failing before your fix?
            The tests checking the Exceeds, Meets, and Does Not Meet classifications did not match the
            results returned by the original method.
            -

            ## What was the issue in the code?
            The conditions in the nested if/else statements assigned the wrong performance categories to the scores.
            The score boundaries and returned labels did not match the expected behavior.
            -

            ## What change did you make to fix it?
            I corrected the conditional statements so that scores are assigned to the correct
            categories based on the expected outputs.
            -

            ## How did the tests help guide your fix?
            The JUnit tests showed which scores were returning the wrong categories. I used those expected results
            to identify what needed to change in the conditional statements.
            -

            ---

            # Commit 3: Task 2 (sumEvenNumbers)

            ## Which tests in Task2Test were failing before your fix?
            The tests checking the sum of even numbers failed because the original method did not correctly calculate
            the total.
            -

            ## What was the issue in the code?
            The sum variable was initialized incorrectly, and the loop used an incorrect array boundary.
            This caused the method to produce an incorrect total and potentially access an index outside the array.
            -

            ## What change did you make to fix it?
            I initialized the sum to zero and corrected the loop condition so it only accesses valid array indexes.
            The method then adds only the even numbers to the total.
            -

            ## How did the tests help guide your fix?
            The tests helped identify that the method was not returning the expected sum. They also helped verify that
            the method handled the array correctly after the changes.
            -

            ---

            # Commit 4: Task 3 (sumRange)

            ## Which tests in Task3Test were failing before your fix?
            The Task3Test cases were used to check whether the method calculated the sum across the specified range.
            -

            ## What was the issue in the code?
            I used the test results to evaluate the loop boundaries and the calculation of the running total.
            -

            ## What change did you make to fix it?
            I updated the method based on the expected behavior identified through the tests and verified that the
            range calculation returned the correct result.
            -

            ## How did the tests help guide your fix?
            The tests provided expected results for different ranges, which helped me check the loop's behavior and
            confirm whether the method was calculating the total correctly.
            -

            ---

            # Overall Reflection

            ## Which task was the easiest to fix? Why?
            Task 1 was the easiest for me because the issue was in the conditional statements. Once I understood
            which scores belonged in each category, correcting the logic was fairly straightforward.
            -

            ## Which task was the most difficult? Why?
            Task 2 was the most challenging because I had to pay attention to both the calculation and the array
            boundaries. It helped me understand how a small mistake in a loop can cause incorrect results or an array
            index error.
            -

            ## How did Git help you track your progress through the debugging process?
            Git allowed me to save my progress after completing each task. By making separate commits, I could keep
            track of what I changed and maintain a history of the different stages of the project.
            -

            ## Why is it important to make small, frequent commits when debugging code?
            Small commits make it easier to identify when a problem was introduced and understand what changed.
            They also make it easier to go back to an earlier version if a fix causes another issue.
            -

            ## What did you learn about using JUnit tests to guide debugging?
            I learned that JUnit tests can help identify problems without having to manually test every possible input.
            They provide expected results that I can compare against my code, making it easier to find and correct mistakes.
            -

            ---

            # Commit 5: Final Reflection

            ## What did you complete or update before making this final commit?
            I completed the three debugging tasks, reviewed the changes made to BuggyProgram, and finished the ReadMe
            reflections documenting my work throughout the lab.
            -

            ## Why is it useful to document your work after completing a programming task?
            Documenting my work helps explain what I changed, why I made those changes, and what I learned during the
            process. It also makes it easier for someone else to understand the project and follow the decisions made
            while debugging.
            -
     */
}
