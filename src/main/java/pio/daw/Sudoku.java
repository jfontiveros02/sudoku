package pio.daw;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Sudoku implements Playable {
    private Integer[][] matrix; // matriz[fila][columna] Holds info about the number in the sudoku
    private List<SudokuChange> changes; // Register every change
    private Boolean isFinish = false;
    private Boolean playerWin = false;

    private static SudokuInput InputFromString(String input) throws Playable.InvalidUserInputException{
        List<String> changes;
            Map<String, Integer> oneCharMap = Map.of(// .of() sabe que mapa implementar(su interfaz)
                    "A", 0,
                    "B", 1,
                    "C", 2,
                    "D", 3,
                    "E", 4,
                    "F", 5,
                    "G", 6,
                    "H", 7,
                    "I", 8);
            if (input.length() != 3) {
                throw new Playable.InvalidUserInputException(input, "El moviemiento debe ser de tipo B12");
            }
            String rowStr = input.substring(0, 0);
            String colStr = input.substring(1, 2);
            String valueStr = input.substring(2, 3);

            // Primer valor
            Integer row = oneCharMap.getOrDefault(rowStr, -1);
            if (row == -1) {
                throw new Playable.InvalidUserInputException(input, "El moviemiento debe ser de tipo B12");
            }

            // Segundo numero
            Integer col = null;

            try {
                col = Integer.parseInt(colStr);
            } catch (NumberFormatException e) {
                throw new Playable.InvalidUserInputException(input, "El moviemiento debe ser de tipo B12");
            }

            if (col <= 0) {
                throw new Playable.InvalidUserInputException(input, "El numero introducido debe ser mayor que 0");
            }
            // Valor de la casilla

            Integer value = null;
            try {
                value = Integer.parseInt(valueStr);
            } catch (NumberFormatException e) {
                throw new Playable.InvalidUserInputException(input, "El moviemiento debe ser de tipo B12");
            }

            if (value <= 0) {
                throw new Playable.InvalidUserInputException(input, "El numero introducido debe ser mayor que 0");
            }
        return new SudokuInput(row, col, value);
    }
    /**
     * Integer row;
     * Integer col;
     * Integer value;
     * 
     * 
     * 
     * Data structure to store information about changes accesible
     */
    private record SudokuInput(Integer row, Integer col, Integer value) {
        
        @Override
        public final String toString() {
            Character rowChar = (char) ('A' + this.row);
            return String.format("%c%d%d", rowChar, this.col + 1, this.value);
        }
    }

    private record SudokuChange(SudokuInput before, SudokuInput after) {
    }

    public Sudoku() {
        // TODO Create a Sudoku with the matrix fill with 0 and an empty list of
        // changes

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                this.matrix[i][j] = 0;

            }
        }
        // como guardar en una lista vacia??

        /*
         * Parte del código Qué hace
         * Arrays.stream(rowList) Convierte int[] en IntStream
         * .boxed() Convierte int → Integer
         * .toArray(Integer[]::new) Convierte el stream en Integer[]
         * matrix[0] = ... Guarda en la fila
         */
    }

    public Sudoku(String sudokuString) {
        // TODO Create a sudoku from a string of len 9x9 where every 9 chars correspond
        // to a row
        /**
         * array de array de strings y cada 9 gaurdar
         * en un array y esa array en el array de array
         */

        this.matrix = new Integer[9][9];

        int x = 0;
        int y = 1;
        // guardar por string individuales hasta llenar la matriz 9x9
        for (int i = 0; i < 8; i++) { // filas
            for (int j = 0; j < 8; j++) {// columnas
                String s = sudokuString.substring(x, y); // guardo el satring individual en un string "s"
                this.matrix[i][j] = Integer.parseInt(s); // uso ese string y lo transformo en entero y lo guardo en las
                                                         // coordenadas de la matriz
                // mas uno a cada coordenada
                x = x + 1;
                y = y + 1;

            }
        }
    }

    @Override
    public Boolean isFinished() {
        // TODO Auto-generated method stub
        // ver si todods lo numeros no entran en conflicto "reglas del sudoku que se
        // cumplan"
        // leer cada casilla A1X de cada 3x3 hasta verificar que todos esten bien
        // se hará verificando checkRows(); checkCols(); checkSquares()
        return null;
    }

    @Override
    public Boolean didPlayerWin() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void surrender() {
        // TODO Auto-generated method stub

    }

    @Override
    public void renderToConsole() {
        // TODO Auto-generated method stub

    }

    @Override
    public void undo() {
        // TODO Auto-generated method stub

    }

    private Boolean checkRows() {
        // Verificar columna
        /**
         * coger una fila e ir sumando uno al indeice de la columna para verificar
         * todos los numeros de la fila
         * matriz[fila][columna]
         */
        for (int num = 0; num <= 9; num++) {
            for (int i = 0; i < 9; i++) {
                int contador = 0;
                for (int j = 0; j < 9; j++) {
                    if(num == this.matrix[i][j]) contador++;
                    if(contador > 1){
                        return false;
                    }
                }

            }
        }
    }

    private Boolean checkCols() {
        // TODO Return true if there is no error related to columns;
        /**
         * coger una columna e ir sumando uno al indeice de la fila para verificar
         * todos los numeros de la columna
         */
        // Verificar fila
        // matriz[fila][columna]
        for (int num = 0; num <= 9; num++) {
            for (int j = 0; j < 9; j++) {
                int contador = 0;
                for (int i = 0; i < 9; i++) {
                    if(num == this.matrix[i][j]) contador++;
                    if(contador > 1){
                        return false;
                    }
                }

            }
        }
    }

    private Boolean checkSquares() {
        // TODO Return true if there is no error related to squares;
        for(int num = 0; num <= 9; num++){
            for(int cuadrado; cuadrado < 9; cuadrado++){
                
            }
        }
        return false;
    }

    @Override
    public void nextRound(String userInput) throws InvalidUserInputException, InvalidMovementException {
        // TODO Auto-generated method stub

    }

    @Override
    public void printRules() {
        // TODO Auto-generated method stub
    }

    @Override
    public String toString() {
        // TODO Convert the sudoku matrix in a one line string of len 9x9;
        return "";
    }

}
