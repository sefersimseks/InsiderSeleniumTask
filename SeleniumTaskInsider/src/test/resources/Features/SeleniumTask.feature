@all @test
Feature: Insider Test Case

  @test1
  Scenario: check Home page open
    Given OPEN BROWSER AND HOME PAGE
    When CHECK HOME PAGE IS OPENED OR NOT

  @test2
  Scenario:check Career page open
    Given OPEN CAREER PAGE
    When CHECK CAREER PAGE

  @test3
  Scenario: check QA jobs
    Given OPEN QA CAREER AND FILTER JOB
    When CHECK LOCATION
    When CHECK ALL JOB
    When CHECK VIEW ROLE