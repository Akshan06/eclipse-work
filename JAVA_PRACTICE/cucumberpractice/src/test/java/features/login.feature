@login
Feature: Testing login functionality

Scenario:	Testing positive test case
Given user is on the home screen
And account is already created
When correct username is entered
And correct password is entered
Then user is successfully logged in
			