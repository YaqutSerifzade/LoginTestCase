
Feature: VSIS Login

  Scenario: Try Digital login
    Given the user navigate to the "https://mygovid.gov.az/auth/with-pin"
    When the user fill the "<username>"
    And the user create a new "<password>"
    And user click the signUpBtn
    Then Verify the errorMsj text is "<error messages>"

