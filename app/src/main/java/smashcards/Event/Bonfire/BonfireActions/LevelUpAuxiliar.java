package smashcards.Event.Bonfire.BonfireActions;

import smashcards.ClickableObject;
import smashcards.Entities.Hero;
import smashcards.GameSaver.SaveGame;

import java.util.Vector;

/**
 * Classe auxiliar de LevelUp, permitindo formar uma matriz
 * com string e com integers
 */
public class LevelUpAuxiliar extends Vector<ClickableObject> implements ClickableObject{
    
    private int level;
    private String statusName;
    private Hero hero;

    protected enum StatusNames
    {
        HEALTH,
        MANA;
    }

    protected LevelUpAuxiliar(Hero hero, StatusNames statusNames)
    {
        this.hero = hero;
        switch (statusNames) 
        {
            case StatusNames.HEALTH:
                this.level = hero.getMaxHealth();
                this.statusName = "Vida";
                break;
            case StatusNames.MANA:
                this.level = hero.getMaxMana();
                this.statusName = "Mana";
                break;
            default:
                break;
        }
        this.add(this); //Para nao ficar vazio o vetor
    }

    /**
     * O clique eh aumentar a vida do heroi. Ou a mana
     */
    public void click()
    {
        if(this.hero.getCurrency() >= this.hero.getCost())
            levelUpHero();
    }

    public void levelUpHero()
    {
        String name = statusName;
        switch (name) {
            case "Vida":
                hero.increaseMaxHealthBy(10);
                hero.addHealth(10);
                break;
            case "Mana":
                hero.increaseMaxManaBy(10);
                hero.addMana(10);
                break;
            default:
                break;
        }
        this.hero.increaseCurrencyBy(-1 * this.hero.getCost()); //Diminuo as moedas
        this.hero.levelUp();
        refresh();
        SaveGame.saveToJsonHero(hero); //Precisod e salvar oq fiz
    }

    public int  getLevel()
    {
        return this.level;
    }

    public String getNameStatus()
    {
        return this.statusName;
    }

    /**
     * Atualiza os dados do heroi que aparecem no display
     */
    protected void refresh()
    {
        String name = statusName;
        switch (name) {
            case "Vida":
                this.level = hero.getMaxHealth();
                break;
            case "Mana":
                this.level = hero.getMaxMana();
                break;
            default:
                break;
        }
    }

}
