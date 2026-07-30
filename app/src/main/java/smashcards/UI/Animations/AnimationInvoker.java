package smashcards.UI.Animations;

import java.util.HashMap;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.Animations.AnimationEnums.AnimationNames;
import smashcards.UI.LanternScreen;

/**
 * Classe usada para mapear todas as animacoes que serao utilizdas
 * e imprimidas pelo Lantern
 */
public class AnimationInvoker {
    
    private HashMap<AnimationNames,Animation> invoker;
    private static AnimationInvoker animationInvoker;

    private AnimationInvoker(LanternScreen lScreen, TextGraphics tg)
    {
        mapAnimations(lScreen,tg);
    }

    public static AnimationInvoker getAnimationInvoker(LanternScreen lScreen, TextGraphics tg)
    {
        if(animationInvoker == null)
            animationInvoker = new AnimationInvoker(lScreen,tg);
        return animationInvoker;
    }


    private void mapAnimations(LanternScreen lScreen, TextGraphics tg)
    {
        HashMap<AnimationNames,Animation> map = new HashMap<>();
        map.put(AnimationNames.BONFIRE, new BonfireAnim(lScreen, tg));
        map.put(AnimationNames.HEART, new HeartAnim(lScreen, tg));
        map.put(AnimationNames.SOUL,new SoulAnim(lScreen, tg));
        map.put(AnimationNames.MARKET, new MarketAnim(lScreen, tg));
        this.invoker = map;
    }

    public void startAnimation(AnimationNames name)
    {
        Animation newAnimation = invoker.get(name);
        newAnimation.animation();
    }
}
