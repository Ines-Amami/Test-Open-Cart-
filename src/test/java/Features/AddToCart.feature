Feature:tester la fonctionnalité pour ADDTOCART
  Scenario:tester l'ajouter d'un panier
    Given je suis sur le site OPENCART
    When je clique sur le bouton My Accccount
    And je cliques sur le bouton pour LOGIN
    And je saisies ADDRESS MAIL
    And je saisie le password
    And je cliques sur le bouton logins
    And je clique sur le bouton Camera
    And clique sur le bouton AddToCart
    And je clique sur le bouton Cart
    And Je saisi la quantite
    And je refresh la quantité
    Then un produit est ajouté au panier



