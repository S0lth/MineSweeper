package MineSweeperCLI;

public class chrnometer extends Thread{
    private int sec = 0;

    /**
     * @brief start this with loop and increment this.sec until Game.getInstance().controlGameStatement() != 0)
     */
    public void run(){
        while(Game.getInstance().controlGameStatement() == 0){
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            sec++;
        }
    }

    /**
     *
     * @return this.sec
     */
    public int getSec(){
        return this.sec;
    }

    public String toString(){
        return String.valueOf(this.sec);
    }
}
