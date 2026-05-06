Feature:tester la fonctionnalité de login Invalide
Scenario Outline:teste login avec données Invalide
Given je suis sur le site OpenCart
When je tape sur le bouton My account
When je clique sur le bouton pour Logi
And je tape "<addressmail>"
And je saisie  "<password>"
And jes cliques sur le boton login
Then Echecs de redirection vers la page home et afichage de message erreur
Examples:
|    addressmail      |    password    |
|    ines@gmail.com   |    ines123     |
|    in@gm.com        |   1234iness    |
|    gmail.com        |    123iness    |
|    inesgmail        |       +ine     |
