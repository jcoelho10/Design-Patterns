package josenildo.designpatterns;

/**
 * 
 * @author NIDO
 *
 *O Composite pattern é usado onde precisamos tratar um grupo de objetos de maneira semelhante a um único objeto. 
 *O padrão composto compõe objetos em termos de uma estrutura de árvore para representar parte e toda a hierarquia. 
 *Esse tipo de padrão de projeto vem sob o padrão estrutural, pois esse padrão cria uma estrutura em árvore de grupo de objetos. 
 *Este padrão cria uma classe que contém um grupo de seus próprios objetos. Esta classe fornece maneiras de modificar seu grupo 
 *de mesmos objetos. Estamos demonstrando o uso do padrão composto por meio do exemplo a seguir, no qual mostraremos 
 *a hierarquia dos funcionários de uma organização.
 */
public class App {

	public static void main(String[] args) {
		SceneGroup group1 = new SceneGroup();
		
		Triangle t1 = new Triangle();
		SceneGroup group2 = new SceneGroup();
		
		group1.add(t1);
		group1.add(group2);
		
		Triangle t2 = new Triangle();
		Rectangle r1 = new Rectangle();
		
		group2.add(t2);
		group2.add(r1);
		
		SceneGroup group3 = new SceneGroup();
		
		Rectangle r2 = new Rectangle();
		Rectangle r3 = new Rectangle();
		group3.add(r2);
		group3.add(r3);
		
		group2.add(group3);
		
		group1.draw();
	}
}
