package smashcards;

import java.util.Vector;


/**
 * Classe usada para percorrer na UI com os inputs
 * </p> Um exemplo e lidar com a travessia no grupo de inimigos, em que o usuario
 * clica nas setas de esquerda,direita, baixo e cima
 */
public class MatrixTraversal {
    
    private Vector< ? extends Vector< ? extends ClickableObject>> matrix;
    private int currentRow;
    private int currentColumn; 
    private int totalRow;
    private int totalColumn;
    private static MatrixTraversal matrixTraversal;

    private MatrixTraversal()
    {
    }

    public static MatrixTraversal getMatrixTraversal()
    {
        if(matrixTraversal == null)
            matrixTraversal = new MatrixTraversal();
        return matrixTraversal;
    }

    public Vector< ? extends Vector< ? extends ClickableObject>> getMatrix()
    {
        return this.matrix;
    }

    /**
     * Metodo para definir a matriz a ser percorrida
     * @param matrix matriz que sera percorrida
     * @param totalColumn colunas totais da matriz
     * @param totalRow linhas totais da matriz
     * @param shouldReset verifica se precisa de resetar a coordenada da matriz, ou nao
     */
    public void setMatrix(Vector<? extends Vector<? extends ClickableObject>> matrix, 
        int totalColumn, int totalRow)
    {
        this.matrix = matrix;
        currentRow = 0; //Reseto o indice de percurso
        currentColumn = 0;
        this.totalColumn =totalColumn;
        this.totalRow = totalRow;
    }

    public void matrixRefresh(int rowValue, int columnValue)
    {
        currentRow = refreshRow(rowValue);
        currentColumn = refreshColumn(columnValue);
    }

    private int refreshRow(int value)
    {
        int temp = (currentRow + value) % totalRow;
        if(temp < 0) //voltei atras,value eh negativo
            temp = totalRow + temp;
        return temp;
    }

    private int refreshColumn(int value)
    {
        int temp = (currentColumn + value) % totalColumn;
        if(temp < 0) //voltei atras,value eh negativo
            temp = totalColumn + temp;
        return temp;
    }

    /**
     * Acha a coordenada ij na matriz
     * @return Retorna da fomra a_ij
     */
    public Integer[] selectedValueCoord()
    {
        return new Integer[]{currentRow,currentColumn};
    }

    public void confirm()
    {
        matrix.get(currentRow).get(currentColumn).click();
    }
}
