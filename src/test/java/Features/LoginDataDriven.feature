Feature:tester la fonctionnalité data driven login
  Scenario:tester login avec donnée valides
    Given je suis sur le suites OpenCart
    When je clique sur le bouton My account
    When je clique sur le bouton pour login
    And je saisie E-Mail Address "ines@gmail.com"
    And je saisie la password "ines@gmail.com"
    And je clique sur le btn login
    Then je rediriges ver la page home