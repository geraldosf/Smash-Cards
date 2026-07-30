# Projeto MC322 - SmashCards 🃏⚔️

Este projeto foi desenvolvido na disciplina MC322 (Programação Orientada a Objetos) da Unicamp. O projeto consiste em um jogo de cartas via terminal, inspirado em *Slay the Spire*, onde o jogador controla um personagem e utiliza um baralho de cartas para batalhar contra inimigos.

O projeto foi desenvolvido em Java e executado via terminal, utilizando Gradle para automação de build, execução e testes.

* [1. Estrutura do Projeto](#estrutura)
* [2. Como Executar o Projeto](#build)
* [3. Sobre o jogo](#sobre)
* [4. Tecnologias Utilizadas](#tecnologias)
* [4. Bibliotecas Externas Utilizadas](#bibliotecas)
* [5. Autores](#nózes)

No jogo você é um Aventureiro que busca pelo topo da torre, cada andar os inimigos se tornão mais fortes e mais desafiadores.

---

## <a name="estrutura"></a>💻 1. Estrutura do Projeto

O projeto segue a estrutura padrão do Gradle para projetos Java:

```text
.
├─ app/
│  ├─ build.gradle.kts
│  ├─ src/
│  │  ├─ main/
│  │  │  └─ java/
│  │  │     └─ smashcards/
│  │  │        ├─ App.java
│  │  │        ├─ Battle.java
│  │  │        ├─ Dealer.java
│  │  │        ├─ DeckManager.java
│  │  │        ├─ GameManager.java
│  │  │        ├─ GameMap.java
│  │  │        ├─ GameObject.java
│  │  │        ├─ Publisher.java
│  │  │        ├─ Teams.java
│  │  │        ├─ TurnManager.java
│  │  │        ├─ Cards/
│  │  │        │  ├─ Card.java
│  │  │        │  ├─ DamageCard.java
│  │  │        │  ├─ ShieldCard.java
│  │  │        │  ├─ Geral/
│  │  │        │  │  ├─ ScarletPoison.java
│  │  │        │  │  ├─ SwordCard.java
│  │  │        │  │  └─ DestinyThief.java
│  │  │        │  ├─ Programmer/
│  │  │        │  │  └─ GraphAlgorithm.java
│  │  │        │  └─ Wizard/
│  │  │        │     ├─ AirSlash.java
│  │  │        │     ├─ EarthShield.java
│  │  │        │     ├─ FireBall.java
│  │  │        │     ├─ FireWall.java
│  │  │        │     ├─ Thunder.java
│  │  │        │     ├─ ThunderBolt.java
│  │  │        │     └─ WindBreeze.java
│  │  │        ├─ Entities/
│  │  │        │  ├─ Entity.java
│  │  │        │  ├─ Hero.java
│  │  │        │  ├─ Enemy.java
│  │  │        │  ├─ Wizard.java
│  │  │        │  └─ Knight.java
│  │  │        ├─ Moves/
│  │  │        │  ├─ Bless.java
│  │  │        │  ├─ Fireball.java
│  │  │        │  ├─ Firewall.java
│  │  │        │  ├─ HolyShield.java
│  │  │        │  ├─ Slash.java
│  │  │        │  └─ IceFreeze.java
│  │  │        ├─ Effects/
│  │  │        │  ├─ Effect.java
│  │  │        │  ├─ Burn.java
│  │  │        │  ├─ Poison.java
│  │  │        │  ├─ Freeze.java
│  │  │        │  ├─ DestinyTaken.java
│  │  │        │  ├─ SacredJudgment.java
│  │  │        │  ├─ ThunderCharge.java
│  │  │        │  └─ Stun.java
│  │  │        └─ UI/
│  │  │           ├─ ActionSelector.java
│  │  │           ├─ BattleStatus.java
│  │  │           ├─ BattleWatch.java
│  │  │           ├─ Designer.java
│  │  │           ├─ LanternScreen.java
│  │  │           └─ ScreenManager.java
│  │  └─ test/
│  │     └─ java/
│  │        └─ smashcards/        # testes unitários
│  ├─ build/
│  └─ docs/
│     └─ javadoc/
├─ src/                         # (se houver)
│  └─ main/
│     └─ java/
├─ build.gradle.kts
├─ settings.gradle.kts
├─ gradlew
├─ gradlew.bat
├─ gradle/
└─ README.md
```

## <a name="build"></a>2. 🛠️ Como Executar o Projeto:

Para compilar o jogo, abra o terminal na pasta **raiz** do projeto com os arquivos do Gradle e execute o comando

```bash
./gradlew build
```
  Para executar após compilação, deve-se utilizar o seguinte comando:
```
./gradlew run
```
Observação sobre salvamento/carregamento:
- O jogo possui um sistema de salvamento automático em JSON. A cada iteração principal o jogo grava o estado atual em:
  - src/main/java/smashcards/GameSaver/HeroProperties.json  (estado do herói — HP, tipo)
  - src/main/java/smashcards/GameSaver/MapProperties.json   (topologia do mapa e stage atual)
- Ao iniciar o jogo, o launcher pergunta "New Game" ou "Load". Se escolher "Load", o jogo tenta carregar esses arquivos usando `HeroLoader` e `JsonToMap`.
- O baralho (deck) não é salvo — isso é intencional para manter a aleatoriedade entre sessões.

## <a name="sobre"></a> 3. 🃏 Sobre o jogo
![image](./assets/Readme_img_1.png)

### 🧑‍🔧 Mecânicas:
***Baralho randômico:*** Ao iniciar o jogo você receberá 10 cartas aleatórias dentre as seguintes:
  * ⚔️ AirSlash
  * 🌩️🚫🛡️ ThunderBolt
  * 🛡️ EarthShield
  * 🔥🧱 FireWall
  * 🔥🎱 FireBall
  * 🌩️ Thunder
  * 🚶 WindBreeze
  * ⚡ Charge
  * 🔥💨 Flamethower
  * ✨ Spark
  * 🌊 Surge
  * 🏃 Swift

***Efeitos:*** Cartas podem aplicar efeitos como:
  * &#x10DA; Burn: Queima o alvo causando dano por turno.
  * &#x02AE; FireProtection: Se protege recebendo escudo por turno.
  * &#x10B5; ThunderCharge: Acumula dano ao passar dos turnos para descarregar de uma vez ao alvo.
  * &#x03EA; Poison: Causa dano por turno ao alvo.
  * &#x0278; Stun: Impede o alvo de atacar por um turno.
  * &#x01F6; DestinyTaken: Faz um inimigo atacar seus aliados.
  * &#x024E; Freeze: Impede o alvo de atacar por um turno e da 10 de dano. 

***Mapa:*** Você pode percorrer num mapa pré-determinado em sua estrutura, mas cada vez que inicia o jogo terá encontros randômicos !

***Novidades (mapa e salvamento)***
- Mapa randomizado: cada nova partida gera um mapa (grafo) randômico. Esse mapa pode também ser salvo/restaurado via JSON.
- Locais de descanso: Além dos combates, o mapa gera automaticamente estágios de Fogueira, Templo, Mercado e Memórias.
- Salvamento em JSON: o jogo salva automaticamente o estado do herói (vida/tipo) e a estrutura do mapa. Essa funcionalidade permite retomar um jogo salvo escolhendo "Load" no launcher.

- **Eventos e Escolhas:** O mapa agora conta com locais estratégicos que exigem decisões do jogador:
  * ⛩️ **Templo (Temple):** Local sagrado que permite realizar o **Level UP**, fortalecendo os atributos do personagem.
  * 💰 **Mercado (Market):** Área de comércio para adquirir novas vantagens ou gerenciar seus recursos.
  * 🌌 **Memórias (Memories):** Permite reenfrentar inimigos já derrotados, ideal para testar novas estratégias ou acumular recursos extras.

### 🃏 Como jogar:
![image](./assets/Readme_img_2.png)


- O jogo se inicia no primeiro andar, ***o jogo deve ser jogado pelas setas do teclado***;

- Cada turno o jogador puxa 4 cartas do baralho de compra e pode escolher entre:
* Usar carta -> Abre o menu para o jogador utilizar uma carta, ao selecionar uma carta é mostrado sua descrição.
* Passar -> Passa o turno para a próxima entidade.
* Examine -> Seleciona uma entidade para obter mais informações como a descrição dos efeitos que foram aplicados na entidade.

- O jogador pode utilizar quantas cartas quiser enquanto houver mana.

- Na segunda divisão da tela tela será mostrado a vida, mana e shield de cada um dos players e a vida, o shield e a próxima ação de cada um dos inimigos, à direita da barra de vida pode-se ver os ícones dos efeitos que estão afetando a entidade.

- Sempre no inicio do combate e após todas as entidades fazerem seus turnos os inimigos escolherão randomicamente suas ações, essas ações podem ser vistas abaixo da barra de Shield deles.

- O combate termina quando:

    os heróis são derrotado, ou
    todos os inimigos são derrotados

Ao finalizar um combate o resultado é printado no terminal, caso o jogador tenha vencido será iniciado o próximo andar.

***Desafios te aguardam na escalada ao topo de torre !!!***

## <a name="tecnologias"></a>📱 4. Tecnologias Utilizadas
* Java 25
* Gradle
* JUnit5
* JavaDoc
* Visual Studio Code
* Git
* Github

Também foi usada LLMs (Copilot) para configurar o arquivo build.gradle.kts com as bilbiotecas externas utilizadas,
além de auxiliar na documentação de métodos ainda sem JavaDoc e na criação desse ReadMe.

## <a name="bibliotecas"></a>📚 5. Bibliotecas Externas Utilizadas
* Lanterna 3.1.1.
* JGraphT 1.5.2
* Gson 2.10.1
* JaCoCo 0.8.13
* Mockito 5.20.0

***Atenção*** Foi removido dos testes unitarios com Jacoco a pasta de UI, pois ela é exclusivamente para a interface do jogo, sendo muito difícil realizar os testes unitários dela. Essa questão foi discutida e aceita pelos PEDs durante as aulas de LAB.

## <a name="nózes"></a>🧑‍💻 6. Autores
Projeto desenvolvido por:

*  @geraldosf
*  @GabrielPFaraco
