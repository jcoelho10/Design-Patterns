package josenildo.designpatterns;

import java.awt.Color;

import josenildo.designpatterns.gui.Window;
import josenildo.designpatterns.shape.ColorShape;
import josenildo.designpatterns.shape.DashLineShape;
import josenildo.designpatterns.shape.Shape;
import josenildo.designpatterns.shape.Square;

/**
 * 
 * @author NIDO
 * 
 * O Decorator pattern permite que um usuário adicione novas funcionalidades a um objeto existente sem alterar sua estrutura. 
 * Esse tipo de padrão de projeto vem sob o padrão estrutural, pois esse padrão atua como um wrapper para a classe existente. 
 * Esse padrão cria uma classe decoradora que envolve a classe original e fornece funcionalidade adicional, 
 * mantendo a assinatura dos métodos da classe intacta. Estamos demonstrando o uso do padrão decorador através do exemplo a seguir, 
 * no qual vamos decorar uma forma com alguma cor sem alterar a classe da forma.
 *
 */
public class App {

	public static void main(String[] args) {
		
		Window w = new Window("Shapes", 300,300);
		w.show();
		
		Shape shape = new DashLineShape(new ColorShape(new Square(), Color.YELLOW));
		
		w.drawShape(shape);
	}
}


