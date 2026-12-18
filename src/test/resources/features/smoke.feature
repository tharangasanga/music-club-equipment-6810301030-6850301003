Feature: Project Setup Smoke Test

  Scenario: Cucumber runner is wired up properly
    Given the project test suite is initialized
    When Cucumber executes this scenario
    Then it should pass successfully
