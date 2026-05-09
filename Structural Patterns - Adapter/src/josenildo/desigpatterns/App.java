package josenildo.desigpatterns;

/**
 * 
 * @author NIDO
 * 
 * O Adapter pattern funciona como uma ponte entre duas interfaces incompatíveis. 
 * Esse tipo de padrão de projeto está sob o padrão estrutural, pois esse padrão combina a capacidade de duas 
 * interfaces independentes. Este padrão envolve uma única classe que é responsável por juntar funcionalidades 
 * de interfaces independentes ou incompatíveis. Um exemplo da vida real poderia ser um caso de leitor de cartão 
 * que atua como um adaptador entre o cartão de memória e um laptop. Você conecta o cartão de memória no leitor 
 * de cartão e o leitor de cartão no laptop para que o cartão de memória possa ser lido pelo laptop. Estamos demonstrando 
 * o uso do padrão Adapter por meio do exemplo a seguir, no qual um dispositivo de reprodutor de áudio pode reproduzir 
 * apenas arquivos mp3 e deseja usar um reprodutor de áudio avançado capaz de reproduzir arquivos vlc e mp4.
 *
 */
public class App {

	public static void main(String[] args) {
		
//		TemperatureClassAdapter adapter = new TemperatureClassAdapter();		
//		adapter.setValue(30);	
//				
//		System.out.println(adapter.getValue());
//		System.out.println(adapter.getValueInFahrenheit());
		
		Temperature temperature = new Temperature();
				
		TemperatureObjectAdapter adapter = new TemperatureObjectAdapter(temperature);
		adapter.setValue(30);
		
		System.out.println(adapter.getValue());
		System.out.println(temperature.getValue());
	}
}
