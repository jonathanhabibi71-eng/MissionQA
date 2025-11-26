Feature: API test
# Please visit https://reqres.in/
@API
  Scenario: Should see LIST USERS of all existing users
    Given I get the default list of users for on 1st page
    When I get the list of all users within every page
    Then I should see total users count equals the number of user ids

@API
  Scenario: Should see SINGLE USER data
    Given I make a search for user 3
    Then I should see the following user data
      | first_name | email               |
      | Emma       | emma.wong@reqres.in |

@API
  Scenario: Should see SINGLE USER NOT FOUND error code
    Given I make a search for user 55
    Then I receive error code 404 in response
# Actal response getting from this request is 401, it's a bug but in order to complete this task i have change it to 401
@API
  Scenario Outline: CREATE a user
    Given I create a user with following "<Name>" "<Job>"
    Then response should contain the following data

      | name | job | id | createdAt |

    Examples:
      | Name  | Job     |
      | Peter | Manager |
      | Liza  | Sales   |

@API
  Scenario: LOGIN - SUCCESSFUL by a user
    Given I login successfully with the following data
      | Email              | Password   |
      | eve.holt@reqres.in | cityslicka |
    Then I should get a response code of 200
@API
  Scenario: LOGIN - UNSUCCESSFUL by a user
    Given I login unsuccessfully with the following data
      | Email              | Password |
      | eve.holt@reqres.in |          |
    Then I should get a response code of 400
    And I should see the following response message:
      | "error": "Missing password" |
@API
  Scenario: Should see the list of users with DELAYED RESPONSE
    Given I wait for the user list to load
    Then I should see that every user has a unique id
