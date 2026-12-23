@regression @learner
Feature: CORZAAR IMS learner module

Background:
Given User is logged in as the "Learner" portal user

Scenario: TC01 verify the learner lands on the learning space after login
Then User will see the page url contains "/learning"
And User will see the text "Learning Space"

Scenario: TC02 verify the Live Online filter and reset
When User opens the "/courses" page
And User ticks the "Live Online" delivery format
Then User will see the "Live Online" delivery format ticked
And User will see fewer or equal programs than before the filter
When User resets the course filters
Then User will see the "Live Online" delivery format unticked

Scenario: TC03 verify the In-Person delivery format filter
When User opens the "/courses" page
And User ticks the "In-Person / Classroom" delivery format
Then User will see fewer programs than before the filter

Scenario: TC04 verify the Self-Paced delivery format filter
When User opens the "/courses" page
And User ticks the "Self-Paced" delivery format
Then User will see the text "Digital Marketing Sprint"

Scenario: TC05 verify the course details page
When User opens the course "Product Design Foundations"
Then User will see the text "Northstar Design School"
And User will see the text "14,999"
And User will see the text "Full lifetime access to course syllabus"

Scenario: TC06 verify the learner can enroll in a course
When User enrolls in the course "Product Design Foundations"
And User opens the "/learning" page
Then User will see the text "Product Design Foundations"

Scenario: TC07 verify the learner can complete a lesson
When User enrolls in the course "Product Design Foundations"
And User opens the "/learning" page
And User selects the program "Product Design Foundations"
And User completes the lesson "Design research"
Then User will see the lesson "Design research" marked as completed

Scenario: TC08 verify a course can be added to the cart with order summary
When User adds the course "Data Analytics with Python" to the cart
And User opens the "/cart" page
Then User will see the text "Review Your Enrollment Order"
And User will see the text "Data Analytics with Python"
And User will see the text "Promo Coupon Code"
And User will see the text "Total Due"

Scenario: TC09 verify a course can be removed from the cart
When User adds the course "Data Analytics with Python" to the cart
And User opens the "/cart" page
And User removes the course "Data Analytics with Python" from the cart
Then User will see the course "Data Analytics with Python" removed from the cart

Scenario: TC10 verify the learner can pay and enroll from the cart
When User pays and enrolls the course "Applied AI for Teams" from the cart
And User opens the "/learning" page
Then User will see the text "Applied AI for Teams"

Scenario: TC11 verify the header search with no matching course
When User opens the "/courses" page
And User searches "ai course" in the header search
Then User will see the text "No matching programs found"

Scenario: TC12 verify the certificate number is required on the Verify page
When User opens the "/verify" page
And User clicks the "Verify Credential Status" button
Then User will see the certificate number required message

Scenario: TC13 verify the Rewards Wallet and referral code
When User opens the "/wallet" page
Then User will see the text "Rewards Wallet & Referrals"
And User will see the text "Request Direct UPI Cashout"
When User clicks the "Copy Code" button
Then User will see the text "Copied"

Scenario: TC14 verify the learner can save the profile
When User opens the "/profile" page
And User enters "Rahul Sharma" in the "Full Legal Name" field
And User clicks the "Save Profile Changes" button
Then User will see the text "Profile Updated"

Scenario: TC15 verify the learner can sign out
When User opens the "/profile" page
And User clicks the "Sign Out" button
Then User will see the login page
