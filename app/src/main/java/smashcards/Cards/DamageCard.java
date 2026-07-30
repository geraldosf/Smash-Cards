package smashcards.Cards;

/**
 * Define atributos novos para uma carta dano.
 */
public abstract class DamageCard extends Card {

    /**
     * Inteiro que representa o dano que será causado pela carta.
     */
    protected int damage;
    
    /**
     * Inicia uma instancia de Carta com os atributos principais.
     * @param setName O nome da carta.
     * @param setManaCost O custo da carta.
     * @param setDamage O dano da carta.
     * @param setDescription A descrição da carta.
     * @param setNickName A abreviação do nome da carta.
     */
    public DamageCard(String setName, int setManaCost, int setDamage, String setDescription, String setNickName, int price)
    {
        super(setName, setManaCost, TargetType.Enemies, setDescription, setNickName, price);
        damage = setDamage;
    }
}