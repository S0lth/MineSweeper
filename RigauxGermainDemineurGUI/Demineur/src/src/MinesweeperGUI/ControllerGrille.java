package MinesweeperGUI;

import MineSweeperCLI.Number;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import MineSweeperCLI.*;
import javafx.util.Duration;

public class ControllerGrille {
    public Label chrono =new Label();
    public Label nbBombleft;
    public Label leftCase;
    @FXML
    public GridPane nav;
    public GridPane info;
    Timeline timeline;
    @FXML
    private GridPane gridPane;

    private Button[][] tab;
    private CaseObserver[][] tabObs;
    Case[][] caseMetier;
    protected int diffcult = 1;
    @FXML
    private Button facile;
    @FXML
    private Button moyen;
    @FXML
    private Button difficile;

    public void initialize() {
        facile = new Button("Facile");
        moyen = new Button("Moyen");
        difficile = new Button("Difficile");
        facile.addEventHandler(MouseEvent.MOUSE_CLICKED, new Difficulty(facile));
        moyen.addEventHandler(MouseEvent.MOUSE_CLICKED, new Difficulty(moyen));
        difficile.addEventHandler(MouseEvent.MOUSE_CLICKED, new Difficulty(difficile));
        facile.getStyleClass().add("choose");
        moyen.getStyleClass().add("choose");
        difficile.getStyleClass().add("choose");
        facile.setUserData("1");
        moyen.setUserData("2");
        difficile.setUserData("3");
        nav.add(facile, 0, 0);
        nav.add(moyen, 1, 0);
        nav.add(difficile, 2, 0);


        int height = diffcult*10;
        int lenght = diffcult*15;
        int nbBomb= diffcult*10;
        if(diffcult == 3) {
            height = 2*10;
            lenght = 2*15;

        }

        tab = new Button[height][lenght];
        tabObs = new CaseObserver[height][lenght];
        Board myBoard = new Board(lenght,height,nbBomb);
        myBoard.generateBoard();
        caseMetier = Game.getInstance(myBoard).getBoard().getBoard();
        nbBombleft = new Label();
        leftCase = new Label();
        nbBombleft.setText("nombre de bombe restante:"+ Game.getInstance().getBoard().getNbBomb());
        leftCase.setText("Case restante a découvrir" + Game.getInstance().getNbtoDiscoverd());
        info.add(nbBombleft, 0, 1);
        info.add(leftCase, 0, 2);
        try{
            info.add(chrono, 0, 0);
        } catch (Exception _) {
        }

        leftCase.getStyleClass().add("txt");
        nbBombleft.getStyleClass().add("txt");


        chrono.setText(Game.getInstance().getChrono().toString());
        chrono.getStyleClass().add("chrono");
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    chrono.setText(Game.getInstance().getChrono().toString());
                })
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < lenght; col++) {
                Button b = new Button(" ");
                b.getStyleClass().add("flat-button");
                b.setText("  ");
                tab[row][col]= b;
                tabObs[row][col] = new CaseObserver(b , row , col);
                caseMetier[row][col].addObserver(tabObs[row][col]);
                gridPane.add(b, col, row);
                b.addEventHandler(MouseEvent.MOUSE_CLICKED, new ActionCase(row,col));
            }
        }

    }




    private class ActionCase implements EventHandler<MouseEvent>{
        int i ;
        int j;
        public ActionCase(int i , int j) {
            this.i = i;
            this.j = j;
        }
        public void handle(MouseEvent event) {
            if(event.getButton() == MouseButton.PRIMARY && caseMetier[i][j].getStatut() != Case.Statut.MARKED){
                try {
                    Game.getInstance().getBoard().discover(i,j);
                } catch (notEnoughFlagExcetion e) {
                    throw new RuntimeException(e);
                } catch (caseAlreadyDiscoverException e) {
                    throw new RuntimeException(e);
                }
                tab[i][j].getStyleClass().add("no-border");
                if(Game.getInstance().controlGameStatement() == -1 ){
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Game Over");
                    alert.setHeaderText(null);
                    alert.setContentText("Vous avez perdu !");
                    alert.showAndWait();
                    gridPane.getChildren().clear();

                    restart();

                }else if (Game.getInstance().controlGameStatement() == 1){
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("gagner");
                    alert.setHeaderText(null);
                    alert.setContentText("Vous avez gagner félicitation");
                    alert.showAndWait();
                    gridPane.getChildren().clear();
                    restart();

                }

            }else if(event.getButton() == MouseButton.SECONDARY){
                if(!(Game.getInstance().getBoard().getBoard()[i][j].getStatut() == Case.Statut.COVERED && Game.getInstance().getBoard().getNbBomb() ==0)) {
                    try {
                        Game.getInstance().getBoard().markCase(i, j);
                    } catch (caseAlreadyDiscoverException e) {
                        throw new RuntimeException(e);
                    } catch (notEnoughFlagExcetion a) {
                        throw new RuntimeException(a);
                    }
                }
            }
            nbBombleft.setText("nombre de bombe restante:"+ Game.getInstance().getBoard().getNbBomb());
            leftCase.setText("Case restante a découvrir" + Game.getInstance().getNbtoDiscoverd());
        }
        public void restart(){
            Game.restart();
            nbBombleft.setText("");
            leftCase.setText("");
            initialize();
        }

    }

    private class CaseObserver implements Observer {

        Button b;
        int row;
        int col;
        CaseObserver(Button b ,int i , int j) {
            this.b = b;
            this.row = i;
            this.col = j;
        }

        @Override
        public void update() {

            if(caseMetier[row][col].getStatut() == Case.Statut.DISCOVER){
                b.getStyleClass().add("discover");
                b.setText("  ");
                b.setMouseTransparent(true);
                if(caseMetier[row][col] instanceof Number){
                    b.setText(String.valueOf(caseMetier[row][col].toString().charAt(1)));
                    b.getStyleClass().add( "num"+String.valueOf(((Number) caseMetier[row][col]).getValue() ));
                }else if (caseMetier[row][col] instanceof Bomb){
                    b.getStyleClass().remove("marked");

                    b.getStyleClass().add("bomb");
                }
            }else if(caseMetier[row][col].getStatut() == Case.Statut.MARKED){
                b.getStyleClass().add("marked");

            }else if (caseMetier[row][col].getStatut() == Case.Statut.COVERED){
                b.getStyleClass().remove("marked");
                b.getStyleClass().add("flat-button");
            }
        }

    }


    private class Difficulty implements EventHandler<MouseEvent>{

        Button b;

        Difficulty(Button b){
            this.b = b;
        }
        @Override
        public void handle(MouseEvent mouseEvent) {
            diffcult =  Integer.parseInt((String) b.getUserData());

            gridPane.getChildren().clear();
            nav.getChildren().clear();

            nbBombleft.setText("");
            leftCase.setText("");
            Game.restart();
            initialize();
        }
    }
}

