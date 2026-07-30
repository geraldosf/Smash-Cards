    
package smashcards.UI.SpecialEvents.BattleEvents;

import java.util.Vector;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;
import smashcards.UI.Designer;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor.ANSI;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.GameObject;
import smashcards.Cards.Card;
import smashcards.Effects.Effect;

/**
 * Classe que gerencia o seletor de ações do jogador.
 */
public class ActionSelector extends GameObject{

    /**
     * Enum que define os estados do seletor.
     */
    public enum Mode {
        /**
        * Quadro limpo.
        */
        None, 
        /**
         * Desenhando as opções.
         */
        Options, 
        /**
         * Desenhando as cartas.
         */
        CardSelector,
        /**
         * Desenhando um anuncio.
         */
         Announcing
    }

    private int size_x;
    private int size_y;

    private int selectedIndex;
    private int cardIndex;
    private String selectArrow = "-->";

    private Vector<String> announcements;

    private Mode mode;
    
    /**
     * Inicializa uma instancia de seletor na tela.
     * @param x Posição inicial x.
     * @param y Posição inicial y.
     * @param size_x Tamanho no eixo x.
     * @param size_y Tamanho no eixo y.
     */
    public ActionSelector(int x, int y, int size_x, int size_y){

        this.x = x;
        this.y = y;
        this.size_x = size_x;
        this.size_y = size_y;

        mode = Mode.None;

        selectedIndex = 0;
        cardIndex = 0;
        
        announcements = new Vector<>();
    }

    @Override
    public void draw(TextGraphics tg) {

        Designer.drawBox(tg, x, y, size_x, size_y,false);

        if(mode == Mode.Options){
            showOptions(tg);
        }

        mode = Mode.None;
    }

    /**
     * Método para desenhar as opções principais na tela.
     * @param tg Controlador de texto da tela.
     */
    public void showOptions(TextGraphics tg){

        mode = Mode.Options;

        int x = 2 * this.size_x / 4 + 20; // Metade da metade da tela em x;
        int y = this.y +  1 * this.size_y / 5; // Metade da tela de y

        int size_x = 15;
        int size_y = 2;

        String useCard = "  Usar Carta  ";
        String pass = "    Passar    ";
        String examine = "    Examine";

        Designer.drawBox(tg, x, y, size_x, size_y,false);
        tg.putString(x + 1, y + 1, useCard);

        Designer.drawBox(tg, x + size_x + 10, y, size_x, size_y,false);
        tg.putString(x + size_x + 11, y + 1, examine);

        if(selectedIndex == 0){
            tg.putString(x - 4, y + 1, selectArrow);
        }
        else if(selectedIndex == 2){
            tg.putString(x + size_x + 7, y + 1, selectArrow);
        }

        y = this.y +  3 * this.size_y / 5;

        Designer.drawBox(tg, x, y, size_x, size_y,false);

        tg.putString(x + 1, y + 1, pass);

        if(selectedIndex == 1){
            tg.putString(x - 4, y + 1, selectArrow);
        }
    }

    /**
     * Método para desenhar as cartas na tela.
     * @param tg Controlador de texto da tela.
     * @param cards Cartas da mão do jogador para serem desenhadas.
     */
    public void showCards(TextGraphics tg, Vector<Card> cards){

        mode = Mode.CardSelector;
        int i = 0;
        int x, y;

        for(Card card : cards){

            x = 3 + (13 * i);
            y = this.y + 2;

            if(cardIndex == i){
                tg.setForegroundColor(ANSI.BLUE_BRIGHT);
            } else{
                tg.setForegroundColor(ANSI.WHITE);
            }
            card.setPosition(x, y);
            card.draw(tg);
            tg.putString(x + Designer.CARD_WIDHT / 2 - card.getNickName().length() / 2, y - 1, card.getNickName());
            String cost = String.valueOf(card.getCost());
            tg.putString(3 + (13 * i) + Designer.CARD_WIDHT / 2 - cost.length() / 2,this.y + 2 + Designer.CARD_HEIGHT,String.valueOf(Symbols.DIAMOND) + cost);

            i++;
        }

        Designer.drawBox(tg, size_x - 10, this.y + size_y / 2 - 1, 7,2,false);

        if(cardIndex == cards.size()){
            tg.setForegroundColor(ANSI.BLUE_BRIGHT);
        } else{
            tg.setForegroundColor(ANSI.WHITE);
        }

        tg.putString(size_x - 9, this.y + size_y / 2, "Voltar");

        tg.setForegroundColor(ANSI.WHITE);
    }

    /**
     * Método para mostrar as informações da carta e o menu de seleção.
     * @param tg tg Controlador de texto da tela.
     * @param cards Cartas da mão do jogador para serem desenhadas.
     */
    public void selectCardOption(TextGraphics tg, Vector<Card> cards){
        showCards(tg, cards);

        Card selectedCard = cards.get(cardIndex);

        int x = 3 + (13 * cardIndex) + Designer.CARD_WIDHT;
        int y = this.y + 2;

        int size_x = selectedCard.getDescription().length() + 2;
        int size_y = 3;

        int size_cardName = selectedCard.getName().length();

        Designer.clearBox(tg, x, y, size_x, size_y);
        Designer.drawBox(tg, x, y, size_x, size_y,false);
        tg.putString(x + size_x / 2 - size_cardName / 2, y + 1, selectedCard.getName());        
        tg.putString(x + 1 , y + 2, selectedCard.getDescription());

        Designer.clearBox(tg, x, y + 3, size_x, 3);
        Designer.drawBox(tg, x, y + 3, size_x, 3,false);
        tg.putString(x + 5, y + 4, "Usar");
        tg.putString(x + 5, y + 5, "Voltar");

        if(selectedIndex == 0){
            tg.putString(x + 3, y + 4, String.valueOf(Symbols.INVERSE_WHITE_CIRCLE));
        }
        else if(selectedIndex == 1){
            tg.putString(x + 3, y + 5, String.valueOf(Symbols.INVERSE_WHITE_CIRCLE));
        }
    }

    /**
     * Método para desenhar a opção Examinar.
     * @param tg Controlador de texto da tela.
     * @param heroes Vetor com os heróis.
     * @param enemies Vetor com os inimigos.
     * @param index Indice da entidade selecionada.
     */
    public void examineOption(TextGraphics tg, Vector<Hero> heroes, Vector<Enemy> enemies, int index){

        Entity selected;

        if(index < heroes.size()){
            selected = heroes.get(index);
        }
        else {
            selected = enemies.get(index - heroes.size());
        }

        tg.putString(x + 1, y + 1, "Name: " + selected.getName());
        tg.putString(x + 20, y + 1, "Efeitos:");

        int i = 1;

        for(Effect effect : selected.getStatusEffects().values()){
            tg.putString(x + 20, y + 1 + i, effect.getSymbol() + " " + effect.getName() + ": " + effect.getDescription() + " (" + effect.getStacks() + " turno)");
            i++;  
        }
        
    }

    /**
     * Método para selecionar uma opção.
     * @param index Indice da opção.
     */
    public void select(int index){
        selectedIndex = index;
    }

    /**
     * Método para selecionar uma opção.
     * @param index Indice da carta.
     */
    public void selectCard(int index){
        cardIndex = index;
    }

    /**
     * Metódo para zerar a seleção.
     */
    public void resetSelection(){
        selectedIndex = 0;
    }

    /**
     * Método para anunciar um texto na área de anuncio.
     * @param tg Controlador de texto da tela.
     * @param announcement String para ser anunciada.
     */
    public void Announce(TextGraphics tg, String announcement){
        mode = Mode.Announcing; 
        announcements.add(announcement);

        int i = 0;

        for(String announce : announcements){
            tg.putString(x + 3, y + 1 + i, announce);
            i++;
        }
    }

    /**
     * Método para limpar todos os anuncios.
     */
    public void clearAnnounce(){
        announcements.clear();
    }

}
