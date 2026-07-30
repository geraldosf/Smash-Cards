package smashcards.UI.Animations;

import smashcards.UI.Resolution.ResolutionSize;

/**
 * Classe que implementa o pattern de Command
 */
public interface Animation {

    public void animation();

    public enum AnimationSize
    {

        BONFIRE(40,35,ResolutionSize.WINDOW.getColumn()/2),
        HEART(40,20,50),
        SOUL(30,20,50),
        MARKET(40,35,ResolutionSize.WINDOW.getColumn()/2);
        

        private final int xLength;
        private final int yLength;
        private final int xInitCoord;

        private AnimationSize(int xLength, int yLength, int xInitCoord)
        {
            this.xLength = xLength;
            this.yLength = yLength;
            this.xInitCoord = xInitCoord;
        }

        public int getXLength()
        {
            return xLength;
        }
        public int getYLength()
        {
            return yLength;
        }

        public int getXInitCood()
        {
            return xInitCoord;
        }

    }
}
