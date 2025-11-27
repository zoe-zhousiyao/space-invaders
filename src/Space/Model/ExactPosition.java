package Space.Model;

import Space.Model.GameObject.Dimension;
import Space.Model.GameObject.GameObject;

public class ExactPosition implements Position {

	@Override
	public Dimension getPosition(GameObject g) {

		return g.getPosition();

	}

}
