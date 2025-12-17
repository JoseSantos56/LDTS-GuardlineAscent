## LDTS_t15g03 - Guardline Ascent
### DESCRIPTION
Guardline Ascent é um jogo 2D cujo objetivo é recuperar uma jóia protegida por um exército. O jogador tem de progredir
verticalmente pelo mapa, ultrapassando obstáculos fixos e enfrentando um número progressivamente maior de soldados (com 
atributos e armas diferentes) de modo a alcançar o objeto que se encontra no topo. Existirão diferentes personagens, 
cada uma com um superpoder que poderá estar relacionado com a sua velocidade, a obtenção de um escudo ou até mesmo de 
uma arma superior. Para além disso, haverá um sistema de atribuição de pontos consoante a performance, que terá em conta 
o tempo demorado a recuperar a jóia e o hp (health points) final. Com um menu inicial, uma página de definições onde se 
personalizam a maioria das cores da aplicação, uma página de controlos e, claro, a arena onde irá decorrer toda a 
aventura, que inclui um menu de pausa, teremos um jogo que embora simples será entusiasmante e divertido de se jogar.

Este projeto foi desenvolvido pelos alunos Henrique Pinto (up202404812@up.pt), Inês Reis (up202406609@up.pt) e Jóse 
Dinis Santos (up202405578@up.pt) para a UC LDTS, no ano letivo de 2025/2026.

### IMPLEMENTED FEATURES
* Homepage: é possível navegar com as setas pelos 3 botões existentes. Ao pressionar a tecla Enter com o botão Exit 
selecionado, o jogo é fechado e o programa terminado. Com o Start ou o Settings, a página correspondente irá abrir.
* Settings: é possível navegar com as setas pelos 8 botões existentes. Ao pressionar a tecla Enter com o botão Return 
selecionado, o utlizador volta ao menu inicial, sendo guardadas até ao fim do programa todas as definições alteradas.
Através de qualquer um dos outros 7 botões, que ao serem selecionados e ativados abrem uma nova visão, da qual falarei 
em seguida, é possível escolher a cor de um determinado aspeto do jogo, seja a do personagem ou as das duas páginas 
descritas até este ponto.
* Color Input: é possível visualizar, em formato Hex, o valor atual da cor que se pretende alterar e também o valor que 
será definido após se pressionar a tecla Enter. É possível ainda: descartar qualquer ação ao pressionar a tecla Escape; 
introduzir caracteres válidos pressionando as teclas respetivas (até um limite de 6); apagar caracteres com a tecla 
Backspace. Só será possível acançar se o código fornecido for válido, aparecendo uma mensagem de erro caso contrário.
* Arena: neste momento, para além de se entrar e sair, apenas é possível observar um caracter com a cor escolhida, que 
representa o jogador que será mais tarde implementado.

### PLANNED FEATURES
* Criação da página de controlos
* Criação do menu de pausa, que deverá interromper a contagem do tempo
* Desenho e adição do mapa vertical com os obstáculos fixos
* Sistema de seleção do personagem/superpoder exclusivo
* Criação e posicionamento aleatório dos diversos tipos de soldados, tendo em conta a dificuldade progressiva + 
implementação da sua movimentação/reação à proximidade do jogador
* Implementação da movimentação do jogador, tendo em conta atributos como a velocidade
* Implementação da mecânica dos tiros e espadadas
* Implementação da recolha da jóia e consequente término do jogo
* Apresentação da mensagem e resultado final (número de pontos) + retorno ao menu inicial

### MOCKUPS

![Alt text](./images/homepage.jpeg)
![Alt text](./images/settings.jpeg)
![Alt text](./images/color_selection.jpeg)
![Alt text](./images/character_selection.jpeg)
![Alt text](./images/arena.jpeg)

### DESIGN
* Tendo-nos focado no planeamento e implementação correta das páginas iniciais, e não tendo começado ainda a desenvolver 
a parte que corresponde à jogabilidade, não utilizámos diretamente nenhum padrão de design nesta primeira entrega. Para 
além disso, queremos mencionar que não estamos satisfeitos com a base da nossa aplicação e iremos realizar uma grande 
reformulação assim que possível, de modo a irmos ao encontro daquilo que nos apercebemos tarde demais que é o esperado. 

### CODE SMELLS
* Neste momento, provavelmente devido ao design incorreto da nossa aplicação, constatamos a repetição de muito código 
que é similar.

### TESTING

![Alt text](./images/test_example.jpeg)
![Alt text](./images/coverage_example.jpeg)

### SELF_EVALUATION
* Henrique Pinto - 35%
* Inês Reis - 30%
* José Dinis Santos - 35%
* 