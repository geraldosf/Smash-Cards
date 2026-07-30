package smashcards.Cards;

/**
 * Define atributos novos para uma carta escudo.
 */
public abstract class ShieldCard extends Card{

    /**
     * Valor de escudo que a classe irá aplicar.
     */
    protected int shieldPoints;

    /**
     * Inicia uma instancia de Carta com os atributos principais.
     * @param setName O nome da carta.
     * @param setManaCost O custo da carta.
     * @param setShield O quantidade de escudo da carta.
     * @param setDescription A descrição da carta.
     * @param setNickName A abreviação do nome da carta.
     */
    public ShieldCard(String setName, int setManaCost, int setShield, String setDescription, String setNickName, int price)
    {    
        super(setName, setManaCost, TargetType.Allies, setDescription, setNickName, price);
        shieldPoints = setShield;
    }
}