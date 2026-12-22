Feature: Sample Karate Test

  Scenario: Say hello
    Given url 'https://httpbin.org/get'
    When method get
    Then status 200
