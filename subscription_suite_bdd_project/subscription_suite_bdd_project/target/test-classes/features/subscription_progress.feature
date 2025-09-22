Feature: Progressão de assinatura por desempenho e contribuição

  Scenario: Ganhar 3 créditos ao concluir curso com média >= 7.0
    Given a BASIC student named "Ana" with 0 completed courses and 0 credits
    When the student finishes a course with average 7.5
    Then the student should have 1 completed course
    And the student should have 3 credits
    And the student plan should be BASIC

  Scenario: Não ganhar créditos com média < 7.0
    Given a BASIC student named "Bruno" with 0 completed courses and 0 credits
    When the student finishes a course with average 6.9
    Then the student should have 1 completed course
    And the student should have 0 credits

  Scenario: Top contribuidor do mês ganha +1 crédito
    Given a BASIC student named "Carla" with 0 completed courses and 0 credits
    When the month closes and the student is top contributor
    Then the student should have 1 credit

  Scenario: Upgrade para PREMIUM ao completar 12 cursos
    Given a BASIC student named "Diego" with 11 completed courses and 0 credits
    When the student finishes a course with average 8.0
    Then the student plan should be PREMIUM
    And the student should have 12 completed courses
    And the student should have 1 voucher and 3 coins
