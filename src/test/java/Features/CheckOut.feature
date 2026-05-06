Feature:tester la fonctionnalité pour checkOut
  Scenario:tester l'ajouter d'un panier
    Given Je me rend sur le site OpenCart
    When je cliquer sur le bouton My Acccount
    And je Cliquer sur le bouton pour Login
    And Je saisier l'Address
    And Je saisi le password
    And  Je clique sur le boutons login
    And Je clique sur les bouton Camera
    And Je clique sur le bouton AddTOCart du Nikon D
    And je clique sur le boutons Cart
    And Je saisie la quantit
    And je refreshe le quantité
    And Je clique  sur le bouton Checkout
    And  Je rempli le Firstname
    And  je saisie le Lastname
    And  je saisier l'address1
    And  je saisie le city
    And je saisie le PostCode
    And  je saisie le Country
    And  je saisier le Region
    And je clique sur le bouton continue step2
    And je clique sur le bouton continue step3
    And je clique sur le bouton continue step4
    And je cliquer sur le bouton Terms & Conditions
    And je cliquer sur le bouton continu step5
    And je cliquer sur le bouton Confirm Order
    And je cliquer sur le bouton BackHome
    Then Je retourner vers la page du produit

