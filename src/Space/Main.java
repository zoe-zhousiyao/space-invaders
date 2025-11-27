package Space;
import Space.Framework.Game;

public class Main   {

    public static void main(String[] args) {
        long now = System.currentTimeMillis();
        Game.main(args);
        long end=System.currentTimeMillis();
        System.out.println((end-now)/1000);
    }

}
