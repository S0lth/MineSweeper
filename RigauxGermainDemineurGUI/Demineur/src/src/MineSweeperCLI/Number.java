package MineSweeperCLI;

public class Number extends Case{

    private int value;

    Number(int x , int y){
        super(x,y);
        this.value= 1;
    }

    /**
     *
     * @brief change the this.statut from COVERED to DISCOVER  and uptade each element of this.listOvserver
     */
    @Override
    public void discover(){
        if (this.statut == Statut.COVERED){
            this.statut = Statut.DISCOVER;
            listObserver.forEach(e->e.update());
            Game.getInstance().decrementDiscover();
        }

    }

    /**
     *
     */
    public void incrmeent(){
        this.value++;
    }

    /**
     * @brief add x to this.neighbor
     * @param x a Case
     */
    public void setNeighborr(Case x){
        this.neighbor.add(x);
    }
    public int getValue(){
        return this.value;
    }

    /**
     *
     * @return a String look like this |M| if this.status == MARKEd or like this | | if this is just covred
     */
    public String toString(){
        if(this.statut == Statut.MARKED){
            return "|M|";
        }else {
            return this.statut == Statut.COVERED ? "| |" : "|" + this.value + "|";
        }
    }


}
