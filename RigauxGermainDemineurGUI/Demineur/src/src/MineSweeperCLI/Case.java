package MineSweeperCLI;
import java.util.ArrayList;
import java.util.List;

public abstract class Case {




    public enum Statut{
        DISCOVER , MARKED , COVERED
    }

    Statut statut ;
    private int x ;
    private int y;
    ArrayList<Case> neighbor = new ArrayList();
    List<Observer> listObserver = new ArrayList<Observer>();

    public Case(int x, int y){
        this.x = x;
        this.y = y ;
        this.statut = Statut.COVERED;
    }

    /**
     *
     * @return true if this.statut go from Covered to Marked else return false if this.statut go from marked to Covererd
     * @throws caseAlreadyDiscoverException throw if this.status == discoverd
     * @throws notEnoughFlagExcetion throw if this is not marked and Game.getInstance().getBoard().getNbBomb == 0
     */
    public boolean mark() throws caseAlreadyDiscoverException, notEnoughFlagExcetion {
        if (this.statut == Statut.DISCOVER){
            throw new caseAlreadyDiscoverException();
        }else{
            if (Game.getInstance().getBoard().getNbBomb()==0 && this.statut != Statut.MARKED ){
                throw new notEnoughFlagExcetion();
            }else {
                boolean res = Statut.COVERED == this.statut;
                this.statut = res ? Statut.MARKED : Statut.COVERED;
                listObserver.forEach(e -> e.update());
                return res;
            }
        }
    }

    /**
     *
     * @param x a case to add in this.neighbor
     */
    public void setNeighborr( Case x){
        this.neighbor.add(x);
    }

    /**
     *
     * @brief change this.status to Discover
     */
    public void discover() throws notEnoughFlagExcetion, caseAlreadyDiscoverException {
        this.statut = Statut.DISCOVER;
    }

    /**
     *
     * @return this.status
     */
    public Statut getStatut() {
        return this.statut;
    }

    /**
     *
     * @param o Obsevr to add ine this.listObesever
     */
    public void addObserver(Observer o ){
        this.listObserver.add(o);
    }

    /**
     *
     * @return x
     */
    public int getX(){
        return this.x;
    }

    /**
     *
     * @return y
     */
    public int getY(){
        return this.y;
    }
}
