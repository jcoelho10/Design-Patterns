package josenildo.designpatterns.gui;

import java.awt.Graphics;

import javax.swing.JPanel;

import josenildo.designpatterns.shape.Shape;

@SuppressWarnings("serial")
public class DrawPanel extends JPanel {

	private Shape shape;
	
	public void drawShape(Shape shape) {
		this.shape = shape;
		repaint();
	}
	
	@Override
	public void paint(Graphics g) {
		if (shape != null) {
			shape.draw(g);
		}
	}
}
