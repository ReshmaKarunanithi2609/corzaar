@regression @merchant
Feature: CORZAAR IMS merchant module

Background:
Given User is logged in as the "Merchant" portal user

Scenario: TC01 verify the merchant lands on the overview page
Then User will see the text "My Institute"

Scenario: TC02 verify the overview KPI cards
Then User will see the text "Total Revenue"
And User will see the text "Student Enrollments"
And User will see the text "Published Courses"
And User will see the text "Cohort Batches"

Scenario: TC03 verify the Course Studio table columns
When User opens the "Course Studio" menu
Then User will see the text "Course Details"
And User will see the text "Tuition Fee"
And User will see the text "Status"
And User will see the text "Actions"

Scenario: TC04 verify the new course program form
When User opens the "Course Studio" menu
And User clicks the "New Course Program" button
Then User will see the text "Create New Course Program"
And User will see the text "Modular Curriculum"

Scenario: TC05 verify the new course form can be cancelled
When User opens the "Course Studio" menu
And User clicks the "New Course Program" button
And User clicks the "Cancel" button
Then User will not see the text "Create New Course Program"

Scenario: TC06 verify the merchant can create a course
When User creates a new course
Then User will see the text "Course Created"

Scenario: TC07 verify the new course is under review
When User opens the "Course Studio" menu
Then User will see the new course with status "under_review"

Scenario: TC08 verify the edit course form opens
When User opens the "Course Studio" menu
And User clicks the edit icon of the new course
Then User will see the edit form of the new course

Scenario: TC09 verify the merchant can save course changes
When User opens the "Course Studio" menu
And User clicks the edit icon of the new course
And User updates the course overview to "Data science covered full topics"
And User clicks the "Save Changes" button
Then User will see the course saved without the "Save Failed" error

Scenario: TC10 verify the delete course confirmation can be cancelled
When User opens the "Course Studio" menu
And User clicks the delete icon of the new course
Then User will see the text "Delete Course Program"
When User clicks the "Cancel" button
Then User will see the new course with status "under_review"

Scenario: TC11 verify the merchant cannot delete a course
When User opens the "Course Studio" menu
And User clicks the delete icon of the new course
And User clicks the "Yes, Delete Course" button
Then User will see the text "Delete Failed"
And User will see the new course with status "under_review"

Scenario: TC12 verify the Batches and Attendance page
When User opens the "Batches & Attendance" menu
Then User will see the text "Create Cohort Batch"
And User will see the text "Batch & Program"

Scenario: TC13 verify the Certificates and Approvals page
When User opens the "Certificates & Approvals" menu
Then User will see the text "Pending Approvals"
And User will see the text "Templates Studio"

Scenario: TC14 verify the Funnel Insights page
When User opens the "Funnel Insights" menu
Then User will see the text "Top Performing Programs"
And User will see the text "Curriculum Completion"

Scenario: TC15 verify the overview shows courses in review
When User opens the "Overview" menu
Then User will see the text "in review"
