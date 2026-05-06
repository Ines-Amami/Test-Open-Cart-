@Scenariocomplet
Feature: Tester le site OpenCart
  Entant que utilisateur je veux tester le site OpenCart
  Background: Je veux tester Login et Add to cart
    Given Je suis Sur le Site OpenCart
    When Je clique Sur le Bouton My Account
    And je Clique Sur le Bouton Login
    And Je Saisie Email
    And je Saisie Password
    And je Clique sur le Bouton Loginn
    Then Je me Redirige vers la Page Home
    When je Clique sur le Bouton HoME
    And je clique sur Components
    And je clique sur Monitors
    And Je clique sur le bouton AddToCart
    And Je clique sur le bouton Shopping Cart
    And Je saisie la quantite
    And Je clique sur le bouton Update
    And Je saisie sur le bouton Checkout
    Then je me redirige vers la page Checkout
  @Checkout
  Scenario: Je souhaite tester Checkout
    When Je clique sur new adress
    And je saisie First Name
    And je saisie Last Name
    And je saisie Company
    And je saisie Adresse A
    And je saisie Adresse B
    And je saisie City
    And je saisie Post Code
    And je saisie Country
    And je saisie Region
    And je clique Sur le bouton continueA
    And je clique Sur le bouton continueB
    And je clique Sur le bouton continueC
    And je Croche Termsandconditions
    And je clique Sur le bouton continueD
    And je clique Sur le bouton confirm order
    Then Order pocessed