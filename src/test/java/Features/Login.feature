Feature:tester la fonctionnalité de login
  Scenario:tester login avec données valides
    Given je suis sur Site Open Cart
    When je clique sur le bouton My acccount
    And je clique sur le bouton pour Login
    And je saisie E-Mail Address
    And je saisie la password
    And je clique sur le bouton login
    Then je redirig ver la page home