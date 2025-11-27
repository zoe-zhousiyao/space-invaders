package Space.Test;

import Space.Model.GameBoard.GameBoard;
import Space.Model.GameObject.Alien;
import Space.Model.GameObject.Cannon;
import Space.Model.GameObject.Defense;
import Space.Model.GameObject.GameObject;

import static org.junit.Assert.assertEquals;

public class Test {

    @org.junit.Test
    public void playerNumberTest(){

        GameBoard gameBoard = new GameBoard();

       int expected = 55;
       int observed = gameBoard.gameObjects.size();
       assertEquals(expected,observed);
    }

    @org.junit.Test
    public void defenseNumberTest(){
        GameBoard gameBoard = new GameBoard();
        int observed = 0;
        int expected = 4;
        for (int i = 0; i < gameBoard.gameObjects.size(); i++) {
            if (gameBoard.gameObjects.get(i) instanceof Defense){
                observed++;
            }
        }
        assertEquals(expected,observed);
    }

    @org.junit.Test
    public void playerLivesTest(){
        GameBoard gameBoard = new GameBoard();
        int expectedLives = 3;
        int observed = 0;
        for (int i = 0; i < gameBoard.gameObjects.size(); i++) {
            if (gameBoard.gameObjects.get(i) instanceof Cannon){
                observed = gameBoard.gameObjects.get(i).getLives();
            }
        }
        assertEquals(expectedLives,observed);
    }

    @org.junit.Test
    public void defenseLivesTest(){
        GameBoard gameBoard = new GameBoard();
        int expectedLives = 5;
        int observedLives = 0;
        for (int i = 0; i < gameBoard.gameObjects.size(); i++) {
            if (gameBoard.gameObjects.get(i) instanceof Defense){
                observedLives = gameBoard.gameObjects.get(i).getLives();
            }
        }
        assertEquals(expectedLives,observedLives);
    }

    @org.junit.Test
    public void defenseDieTest(){

        GameBoard gameBoard = new GameBoard();

        int expected = 0;
        int lives = 0;
        for (int i = 0; i < gameBoard.gameObjects.size(); i++) {
            if (gameBoard.gameObjects.get(i) instanceof Defense){

                if(gameBoard.gameObjects.get(i).isVisible() == false){
                    lives= gameBoard.gameObjects.get(i).getLives();
                }
            }
        }
        assertEquals(expected,lives);
    }

    @org.junit.Test
    public void alienVisibleTest(){
        GameBoard gameBoard = new GameBoard();

        boolean expected = true;
        boolean visible = false;
        for (int i = 0; i < gameBoard.gameObjects.size(); i++) {
            if (gameBoard.gameObjects.get(i) instanceof Alien){

//                if(gameBoard.gameObjects.get(i).isVisible() == false){
//                    lives= gameBoard.gameObjects.get(i).getLives();
//                }
               visible =  gameBoard.gameObjects.get(i).isVisible();
            }
        }
        assertEquals(expected,visible);
    }




}
