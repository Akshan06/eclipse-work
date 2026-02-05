@outline
Feature: Outline example

	Scenario Outline: Title of your scenario outline
		Given I want to write a step with <name>
		When i check for the <value> in step
		Then I verify the <status> in step
		
		Examples:
    		|name   | value | status  |
    		|"name1"| 5     |"success"|
			|"name2"| 7     |"Fail"   |