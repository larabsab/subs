Feature: Matrícula em curso usando créditos ou voucher

  Scenario: Matricular consumindo 1 crédito
    Given a BASIC student named "Ana" with 0 completed courses and 2 credits
    When the student enrolls in course "ML-101"
    Then the student should be enrolled in "ML-101"
    And the student should have 1 credit

  Scenario: Impedir matrícula sem créditos nem voucher
    Given a BASIC student named "Bruno" with 0 completed courses and 0 credits
    When the student tries to enroll in course "DS-201"
    Then the enrollment should be rejected with "INSUFFICIENT_CREDIT_OR_VOUCHER"

  Scenario: Converter moedas e depois matricular
    Given a BASIC student named "Carla" with 0 completed courses and 0 credits and 3 coins
    When the student converts coins to credits
    And the student enrolls in course "AI-300"
    Then the student should be enrolled in "AI-300"
    And the student should have 0 coins
    And the student should have 0 credits

  Scenario: Usar voucher para matrícula sem consumir crédito
    Given a BASIC student named "Diego" with 0 completed courses and 1 credit and 1 voucher
    When the student enrolls in course "SEC-101" using a voucher
    Then the student should be enrolled in "SEC-101"
    And the student should have 1 credit
    And the student should have 0 vouchers

  Scenario: Impedir matrícula duplicada
    Given a BASIC student named "Eva" with 0 completed courses and 2 credits
    When the student enrolls in course "ML-101"
    And the student tries to enroll in course "ML-101"
    Then the enrollment should be rejected with "ALREADY_ENROLLED"
