package Space.Model;

import Space.Model.GameObject.Dimension;
import Space.Model.GameObject.GameObject;

public class vaguePosition implements Position {

	@Override
	public Dimension getPosition(GameObject g) {

		return new Dimension(Math.round(g.getPosition().x), Math.round(g.getPosition().y),
				Math.round(g.getPosition().width), Math.round(g.getPosition().height));

	}

}
