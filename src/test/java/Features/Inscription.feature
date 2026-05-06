Feature:tester la fonctionnalité d'inscription
  Scenario:tester l'inscription avec données valides
    Given je suis sur le Site Open Cart
    When je clique sur le bouton My Account
    And je clique sur le bouton Register
    And je saisie First name
    And je saisie Last name
    And je saisie E-mail
    And je saisie Telephone
    And je saisie Password
    And je saisie Password Confirm
    And je clique sur le bouton subscribe
    And je clique sur le bouton policy privacy
    And je clique sur le bouton Continue
    Then je redirige vers la page home