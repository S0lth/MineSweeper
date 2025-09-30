package MineSweeperCLI;

public class Game {
    private static Game game;
    private chrnometer chrono;
    private int nbtoDiscoverd;
    private Board board;

    private Game(Board board ){
        this.board = board;
        this.nbtoDiscoverd = this.board.getHeight() * this.board.getLenght() - board.getNbBomb();
        this.chrono = new chrnometer();
        this.chrono.start();
    }

    /**
     * @brief get instance of this game , if this is null then game was created 
     * @return this
     */
    public static Game getInstance(Board b){
        if(game == null){
            game = new Game(b);
        }
        return game;
    }

    public static Game getInstance(){
        return game;
    }



    /**
     * @brief call this.board.markCase if markCase return true call incrmenentMarked else call decrement
     * @param x
     * @param y
     */
    public void markCase(int x , int y) {
        try {

          this.board.markCase(x, y);
        }catch (caseAlreadyDiscoverException e){
            System.out.println("impossible de marquer une case découverte");
        }catch (notEnoughFlagExcetion e){
            System.out.println("nombre max de case marqué atteidn");
        }
    }

    /**
     * @biref check the statement of this.game
     * @return if this.nbtodiscover == 0 return 1 if one bomb in board.listBomb == Status.Discover return -1 else return 0
     */
    public int controlGameStatement(){
        int res =0;
        if (this.nbtoDiscoverd == 0){
            res = 1;
        }else if (this.board.getlistBomb().stream()
                .anyMatch(c -> c.getStatut() == Case.Statut.DISCOVER)){
            res = -1;
        }
        return res;
    }

    /**
     *
     * @return this.Board
     */
    public Board getBoard(){
        return this.board;
    }

    /**
     * @brief decrement nbtoDiscoverd
     */
    public void decrementDiscover(){
        this.nbtoDiscoverd--;
    }

    /**
     * @brief set this.game at null
     */
    public static void restart(){
        game = null;

    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "il reste "+ this.nbtoDiscoverd + "case a découvrir \t timer:  "+ chrono.getSec()+"\n" + this.board.toString();
    }

    /**
     *
     * @return this.chrono
     */
    public chrnometer getChrono() {
        return chrono;
    }

    /**
     *
     * @return this.nbtoDiscoverd
     */
    public int getNbtoDiscoverd(){
        return this.nbtoDiscoverd;
    }
}
