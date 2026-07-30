package smashcards;

import java.util.Random;
import java.util.Vector;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;

/**
 * Classe para armazenar as entidades do jogo.
 */
public class Teams {

    private Vector <Hero> heroes;
    private Vector <Enemy> enemies;

    /**
     * Inicializa um time de herois e inimigos
     */
    public Teams()
    {
        heroes = new Vector<>();
        enemies = new Vector<>();
    }

    /**
     * Obtem o time de herois.
     * @return Vetor de heróis contendo os heróis vivos.
     */
    public Vector<Hero> getHeroes(){
        return heroes;
    }

    /**
     * Obtem o time de inimigos.
     * @return Vetor de inimigos contendo os inimigos vivos.
     */
    public Vector<Enemy> getEnemies(){
        return enemies;
    }

    /**
     * Escolhe um herói aleatóriamente.
     * @return Entidade representando o herói escolhido.
     */
    public Entity getRandomHero(){
        Random random = new Random();

        return heroes.get(random.nextInt(heroes.size()));
    }

    /**
     * Escolhe um herói aleatóriamente.
     * @return Entidade representando o herói escolhido.
     */
    public Entity getRandomEnemy(){
        Random random = new Random();

        return enemies.get(random.nextInt(enemies.size()));
    }

    /**
     * Verifica se ha algum inimigo no time de viloes.
     * @return True se há inimigos vivo, False caso contrário.
     */
    public boolean isThereEnemy(){
        if(enemies.size() == 0){
            return false;
        }
        return true;
    }

    /**
     * Verifica se ha algum heroi no time de herois
     * @return Retorna False se estiver vazio e True se estiver com algum heroi
     */
    public boolean isThereHeroes(){
        if(heroes.size() == 0){
            return false;
        }
        return true;
    }

    /**
     * Remove todas as entidades mortas em cada time, tanto de herois quanto de inimigos
     * @param toBeRemoved Vetor que possui as entidades a serem removidas.
     */
    public void removeDeadEntities(Vector<Entity> toBeRemoved)
    {
        Entity character;

        for(int i = 0; i < heroes.size(); i++)
        {
            character = heroes.get(i);

            if(!character.isAlive())
            {
                toBeRemoved.add(character);
                heroes.remove(i);
            }
        }

       for(int i = 0; i < enemies.size(); i++)
        {
            character = enemies.get(i);

            if(!character.isAlive())
            {
                toBeRemoved.add(character);
                enemies.remove(i);
            }
        }
    }

    /**
    * Checa se o jogo deve ser finalizado.
    * @return True caso o jogo tenha sido finalizado false caso o jogo deva continuar.
     */
    public boolean shouldEndGame()
    {
        if(heroes.size() == 0 || enemies.size() == 0)
        {
            return true;
        }
        return false;
    }

    /**
     * Adiciona um heroi no time de herois.
     * @param player Hero para ser adicionado.
     */
    public void addPlayer(Hero player)
    {
        heroes.add(player);
    }

    /**
     * Adiciona um inimigo no time de inimigos.
     * @param enemy Enemy para ser adicionado.
     */
    public void addEnemy(Enemy enemy)
    {
        enemies.add(enemy);
    }
}
