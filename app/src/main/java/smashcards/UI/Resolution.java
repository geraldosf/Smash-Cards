package smashcards.UI;

public final class Resolution {
    
    public enum ResolutionSize
    {
        WINDOW(150,40),
        BONFIRE_BOX_DISTANCE(9,0),
        LEVEL_UP_BOX(30,6),
        LEVEL_UP_BOX_DISTANCE(0,10);

        private final int column;
        private final int row;

        private ResolutionSize(int column, int row)
        {
            this.column = column;
            this.row = row;
        }

        public int getRow()
        {
            return row;
        }

        public int getColumn()
        {
            return column;
        }
    }

    public enum InitialPosition
    {
        BONFIRE_BOX((ResolutionSize.WINDOW.getColumn() - 4*ResolutionSize.BONFIRE_BOX_DISTANCE.getColumn())/3,6),
        LEVEL_UP_BOX(110,10);

        private final int initX;
        private final int initY;

        private InitialPosition(int x, int y)
        {
            this.initX = x;
            this.initY = y;
        }

        public int getInitX()
        {
            return this.initX;
        }
        public int getInitY()
        {
            return this.initY;
        }
    }
}
