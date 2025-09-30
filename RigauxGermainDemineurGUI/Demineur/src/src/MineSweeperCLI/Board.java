package MineSweeperCLI;

import java.util.ArrayList;

public class Board{
    private int lenght;
    private int height;
    Case [][] board;
    ArrayList<Bomb> listBomb =  new ArrayList();
    private int nbBomb;


    public Board(int height , int lenght , int nbBomb) {
        this.lenght = lenght;
        this.height = height;
        this.board = new Case[lenght][height];
        this.nbBomb = nbBomb;
    }

    /**
     * @brief filled the matrix which serves as a board with bombs around it with Number type boxes and the rest with empty type boxes
     */
    public void generateBoard(){
        dropBomb();
        for (int i = 0 ; i < lenght ; i++){
            for (int j = 0 ; j<height ; j++){
                if (this.board[i][j]==null){
                    this.board[i][j] = new Empty(i,j);

                }
            }
        }
        for (int i = 0 ; i < lenght ; i++){
            for (int j = 0 ; j<height ; j++){
                if(! (this.board[i][j] instanceof Bomb)){
                    giveItNeighbour(i,j);

                }
            }
        }
    }

    /**
     * @brief randomly places the bombs in the matrix serving as a tray
     */
    public void dropBomb(){
        int x = 0;
        int y = 0;
        for(int i = 0 ; i < nbBomb ; i++){
            do {
                x = (int) (Math.random()*100001) % lenght;
                y = (int) (Math.random()*100001) % height;
            }while(this.board[x][y]!=null);

            this.board[x][y] = new Bomb(x,y);

            this.listBomb.add((Bomb)this.board[x][y]);
        }
        for (Bomb b :listBomb){
            giveItNeighbour(b.getX(),b.getY());
        }

    }

    /**
     *
     * @param x the position of the box on the vertical axis of my 2-dimensional table between 1 and board.size()-1
     * @param y the position of the box on the horizontal axis of my board has 2 dimensions between 1 and board.size()-1
     *
     */
    public void giveItNeighbour(int x , int y){

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i >= 0 && i < lenght && j >= 0 && j < height ){
                    if (i != x || j != y) {
                        if (this.board[x][y] instanceof Bomb){
                            if ((this.board[i][j]==null)){
                                this.board[i][j] = new Number(i,j);
                            }else if(! (this.board[i][j] instanceof Bomb)){
                                ((Number) this.board[i][j]).incrmeent();
                            }
                        }
                        this.board[x][y].setNeighborr(this.board[i][j]);
                    }
                }
            }
        }
    }

    /**
     * @brief browse all the elements of listBomb which contains all the bombs of the game and call discover on them
     */
    public void discoverBomb() throws notEnoughFlagExcetion, caseAlreadyDiscoverException {
        for(Bomb x : listBomb){
            if(x.getStatut() == Case.Statut.MARKED){
                x.mark();
            }
            x.discover();
        }
    }

    /**
     *
     * @param x the position of the box on the vertical axis of my 2-dimensional table between 1 and board.size()-1
     * @param y the position of the box on the horizontal axis of my board has 2 dimensions between 1 and board.size()-1
     * @return res a Boolean value corresponding to true if a box has been marked and false if the box has been unmarked
     * @throws caseAlreadyDiscoverException
     */
    public boolean  markCase(int x , int y) throws caseAlreadyDiscoverException, notEnoughFlagExcetion {
        boolean res ;

                res = board[x][y].mark();
                if (res) {
                    nbBomb--;
                } else {
                    nbBomb++;
                }


        return res;
    }

    /**
     *
     * @param x the position of the box on the vertical axis of my 2-dimensional table between 1 and board.size()-1
     * @param y the position of the box on the horizontal axis of my board has 2 dimensions between 1 and board.size()-1
     *
     */
    public void discover(int x , int y) throws notEnoughFlagExcetion, caseAlreadyDiscoverException {
        if(this.board[x][y].getStatut() == Case.Statut.COVERED){
            this.board[x][y].discover();

        }
    }

    /**
     *
     * @return base a String who contains the board who look like this | || ||1||m|
     */
    public String toString(){

        String base = "il reste "+ nbBomb + " bombe \n";
        for (int i = 0 ; i < lenght ; i++){
            for (int j = 0 ; j<height ; j++){

                base += this.board[i][j].toString();
            }
            base +="\n";
        }
        return base;
    }

    /**
     *
     * @return this.height the heigth of this.board
     */
    public int getHeight() {
        return this.height;
    }

    /**
     *
     * @return this.lenght the lenght of this.board
     */
    public int getLenght() {
        return this.lenght;
    }

    /**
     *
     * @return this.listBomb
     */
    public ArrayList<Bomb> getlistBomb() {
        return this.listBomb;
    }

    /**
     *
     * @return this.nbBomb
     */
    public int getNbBomb() {
        return this.nbBomb;
    }

    public Case[][] getBoard() {
        return board;
    }
}
