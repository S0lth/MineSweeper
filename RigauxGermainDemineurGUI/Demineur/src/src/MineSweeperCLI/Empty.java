package MineSweeperCLI;

public class Empty  extends Case{

    Empty(int x , int y){
        super(x,y);
    }
    @Override
    /**
     * @brief change the statut of this to discoverd and loop on all element in neighbor and disvoverd it
     */
    public void discover() throws notEnoughFlagExcetion, caseAlreadyDiscoverException {

        if (this.statut == Statut.COVERED){
            this.statut = Statut.DISCOVER;
            listObserver.forEach(e->e.update());
            Game.getInstance().decrementDiscover();
            for (Case aCase : neighbor) {
                    aCase.discover();

            }
        }
    }
    /**
     *
     * @param x
     */
    public void setNeighborr( Case x){
        this.neighbor.add(x);
    }

    /**
     *
     * @return
     */
    public String toString(){
        if(this.statut == Statut.MARKED){
            return "|M|";
        }else {
            return this.statut == Statut.COVERED ? "| |" : "|x|";
        }
    }
}
