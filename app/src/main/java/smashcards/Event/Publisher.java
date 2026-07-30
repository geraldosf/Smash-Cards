package smashcards.Event;

import smashcards.Entities.Entity;

import smashcards.Effects.Effect;

/**
 * Interface de um Publisher para os efeitos.
 */
public interface Publisher 
{
    /**
     * Adiciona na lista de subscribers uma nova entidade
     * para ser notificada quando for chamada
     * @param e Evento para ser inscrito.
     * @param entity Entidade que possui o efeito.
     * @param effect define o efeito que eh adicionado
     */
    public void addSubscriber(Battle.Event e, Entity entity, Effect effect);

    /**
     * Remove da lista de subscribers uma entidade
     * para não ser notificada quando for chamada
     * @param e Evento para remover a inscrição.
     * @param entity Entidade que possui o efeito.
     * @param effect define o efeito que eh adicionado
     */
    public void removeSubscriber(Battle.Event e, Entity entity, Effect effect);

    /**
     * Notifica todos os efeitos que eles devem agir.
     * @param e Evento para notificar.
     * @param entity Entidade que possui os efeitos.
     */
    public void notifyEffects(Battle.Event e, Entity entity);
}
