package MineSweeperCLI;

public class Bomb extends Case{

    Bomb(int x , int y){
        super(x,y);
    }

    /**
     *
     * @brief change this.status to discover update all element in this.listObserver and discover all others bomb
     */
    @Override
    public void discover() throws notEnoughFlagExcetion, caseAlreadyDiscoverException {
        if (this.statut == Statut.COVERED){
            this.statut = Statut.DISCOVER;
            listObserver.forEach(e->e.update());
            Game.getInstance().getBoard().discoverBomb();
        }
    }

    /**
     *
     * @param x a Case add x to this.neighbor
     */
    public void setNeighborr(Case x){

        this.neighbor.add(x);
    }

    /**
     *
     * @return
     */
    public String toString(){
        if(this.statut == Statut.MARKED){
            return "|M|";
        }else{
            return this.statut == Statut.COVERED ?   "|B|" : "|B|";
        }

    }

}
