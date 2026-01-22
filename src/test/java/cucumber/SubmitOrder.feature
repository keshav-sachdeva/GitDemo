
  Scenario Outline: Login Scenario
    Given The application login page is open
    When the username <username> and wrong password <password> is entered and login button is clicked
    Then I should get error message "Incorrect email or password."
                   Examples:
                    |username                   |  password
                    |sachdeva.keshav@gmail.com  | Rajma@chawal