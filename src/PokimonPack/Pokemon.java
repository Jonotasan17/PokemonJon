package PokimonPack;
import java.io.*;
import java.util.*;


public class Pokemon {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		
		int cont = 0;
		int opcion=0;
		String[] arrayNombre = new String[20];
		String [] arrayTipo = new String[20];
		int[] arrayNivel = new int[20];
		int[] arrayAtaque = new int[20];
		int[] arrayDefensa = new int[20];
		int[] arrayVelocidad = new int[20];
		

		Scanner sc = new Scanner(System.in);
		File file = new File("C:\\Users\\1AWA-15\\eclipse-workspace\\UD3_Actividad2.Pokemon\\src\\PokimonPack\\pokemons.csv");
		
		
		try {
			
			FileReader reader = new FileReader(file);
			BufferedReader br = new BufferedReader(reader);
			
			
			
			String linea = br.readLine();
			
			while(linea != null) {
				System.out.println(linea);
				linea = br.readLine();
			}
			
			reader.close();
			br.close();
			
			
			
			Scanner scFile = new Scanner(file);
			scFile.nextLine();
				
			
			
			int i = 0;
			while(scFile.hasNext()) {
				linea=scFile.nextLine();
				String[] campos = linea.split(",");
				arrayNombre[i] = campos[0];
				arrayTipo[i] = campos[1];
				arrayNivel[i] = Integer.parseInt(campos[2]);
				arrayAtaque[i]= Integer.parseInt(campos[3]);
				arrayDefensa[i] = Integer.parseInt(campos[4]);
				arrayVelocidad[i] = Integer.parseInt(campos[5]);
				i++;
				
			}
			
			scFile.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		do {
			System.out.println("=============================");
			
			System.out.println("||<-----MENU----->||");
			System.out.println("0.Salir");
			System.out.println("1.Listar");
			System.out.println("2.Guardar");
			System.out.println("3.Consultar");
			System.out.println("4.Modificar");
			System.out.println("5.Buscar por nombre");
			System.out.println("6.Rapidos");
			System.out.println("7.Por Tipo");
			System.out.println("8.Lucha1");
			System.out.println("9.Lucha2");
			
			System.out.println("==============================");
			
			System.out.println("Elige una opcion: ");
			opcion = sc.nextInt();
			
			switch(opcion) {
			
			case 0:
				System.out.println("SALIR....");
				break;
			
			case 1:
				listar(arrayNombre);
				break;
				
			case 2:
				guardar(arrayNombre,arrayTipo,arrayNivel,arrayAtaque, arrayDefensa, arrayVelocidad,file);
				break;
				
			case 3:
				consultar(arrayNombre,arrayTipo,arrayNivel,arrayAtaque, arrayDefensa, arrayVelocidad,sc);
				break;
				
			case 4:
				modificar(arrayNombre,arrayTipo,arrayNivel,arrayAtaque, arrayDefensa, arrayVelocidad,sc);
				break;
			
			case 5:
				cadenaNombre(arrayNombre,sc);
				break;
				
			case 6:
				rapidoP(arrayNombre,arrayVelocidad);
				break;
				
			case 7:
				buscarTipo(arrayTipo,arrayTipo,arrayNombre,sc);
				break;
				
			case 8:
				luchar1(arrayNombre,arrayNivel,arrayAtaque,arrayDefensa,arrayVelocidad,sc);
				break;
				
			case 9:
				break;
				
			default:
				System.out.println("Opcion no valida, elige entre las opciones 0 y 9 incluida ");
			
			}
			
		}while(opcion!=0);
		
	}

	private static void listar(String[] arrayNombre) {
		// TODO Auto-generated method stub
		for(int i = 0; i< arrayNombre.length; i++) {
			System.out.println("Los nombres de los pokemon son: " +arrayNombre[i]);		
		}
	
	}
	
	private static void guardar(String[] arrayNombre, String[] arrayTipo, int[] arrayNivel, int[] arrayAtaque,
			int[] arrayDefensa, int[] arrayVelocidad, File file)throws FileNotFoundException {
		// TODO Auto-generated method stub
		
			PrintWriter pw = new PrintWriter(file);
			
			String titulo= "Nombre,Tipo,Nivel,Ataque,Defensa,Velocidad";
			
			pw.println(titulo);
			
			for(int i = 0; i< arrayNombre.length;i++) {
				
				pw.println(arrayNombre[i]+ "," +arrayTipo[i]+ "," +arrayNivel[i]+ "," +arrayAtaque[i]+
						"," +arrayVelocidad[i]);
			}
			
			pw.close();
			
			System.out.println("Los cambios se han guardado");
	}
	
	private static void consultar(String[] arrayNombre, String[] arrayTipo, int[] arrayNivel, int[] arrayAtaque,
			int[] arrayDefensa, int[] arrayVelocidad, Scanner sc) {
		// TODO Auto-generated method stub
		String nombre="";
		boolean exist=false;
		
		System.out.println("Dime el nombre de un pokemon: ");
		nombre= sc.next();
		
		for(int i = 0; i< arrayNombre.length; i++) {
			if(nombre.equalsIgnoreCase(arrayNombre[i])) {
				System.out.println("Los atributos del pokemon " +nombre+ ":");
				System.out.println("Tipo: " +arrayTipo[i]);
				System.out.println("Nivel: " +arrayNivel[i]);
				System.out.println("Ataque: " +arrayAtaque[i]);
				System.out.println("Defensa: " +arrayDefensa[i]);
				System.out.println("Velocidad: " +arrayVelocidad[i]);
				exist=true;
				
				break;
			}
		}
		if(exist == false) {
			System.out.println("El pokemon introducido no existe");
		}
		
		
	}
	

	private static void modificar(String[] arrayNombre, String[] arrayTipo, int[] arrayNivel, int[] arrayAtaque,
			int[] arrayDefensa, int[] arrayVelocidad, Scanner sc) {
		// TODO Auto-generated method stub
		String pokemon;
		String type="";
		int level=0;
		int attack=0;
		int defense=0;
		int speed=0;
		boolean exist=false;
		
		System.out.println("Que pokemon desea modificar:");
		pokemon= sc.next();
		
		for(int i =0; i < arrayNombre.length;i++) {
			if(pokemon.equalsIgnoreCase(arrayNombre[i])) {
				exist=true;
				System.out.println("Los datos de pokemon " +arrayNombre[i]+ " son: "
						+arrayNombre[i]+ "," +arrayTipo[i]+ "," +arrayNivel[i]+ "," +arrayAtaque[i]
								+ "," +arrayDefensa[i]+ "," +arrayVelocidad[i]);
				
				System.out.println("Cambia los datos de " +arrayNombre[i]+ ":");
				
				System.out.println("Nuevo Tipo: ");
				type=sc.next();
				arrayTipo[i]= type;
				
				System.out.println("Nuevo Nivel: ");
				level=sc.nextInt();
				arrayNivel[i]=level;
				
				System.out.println("Nuevo ataque: ");
				attack=sc.nextInt();
				arrayAtaque[i]= attack;
				
				System.out.println("Nueva defensa: ");
				defense= sc.nextInt();
				arrayDefensa[i]=defense;
				
				System.out.println("Nueva velocidad: ");
				speed=sc.nextInt();
				arrayVelocidad[i]=speed;
				
			}	
		}
		
		if(exist != true) {
			System.out.println("Ese pokemon no se encuentra en la lista");
		}
				
	}
	
	private static void cadenaNombre(String[] arrayNombre, Scanner sc) {
		// TODO Auto-generated method stub
		String caracter="";
		boolean exists=false;
		
		System.out.println("Dame una cadena de caracteres: ");
		caracter= sc.next();
		
		for(int i = 0; i<arrayNombre[i].length(); i++) {
			if(arrayNombre[i].equalsIgnoreCase(caracter)) {
				System.out.println("Los pokemon de esa cadena de caracteres son: "
						+arrayNombre[i]);
				exists=true;
			}
		}
		
		if(exists != true) {
			System.out.println("Esa cadena de caracteres no coincide con ningun nombre");
		}
		
		
	}


	private static void rapidoP(String[] arrayNombre, int[] arrayVelocidad) {
		// TODO Auto-generated method stub
		int suma= 0;
		double media;
		
		for(int i=0; i<arrayVelocidad.length;i++) {
			suma+=arrayVelocidad[i];
		}
		
		media=(double)suma/arrayVelocidad.length;
		for(int i=0; i<arrayVelocidad.length;i++) {
			if(arrayVelocidad[i]>media) {
				System.out.println("Los pokemon que superan la velocidad media("
						+arrayVelocidad[i]+")son: "+arrayNombre[i]);
				
			}
		}
		
		System.out.println("La media de velocidad es: " +media);
	}
	

	private static void buscarTipo(String[] arrayTipo, String[] arrayTipo2, String[] arrayNombre, Scanner sc) {
		// TODO Auto-generated method stub
		String tipo;
		boolean exist = false;
		
		System.out.println("Introduce el tipo de pokemon: ");
		tipo=sc.next();
		
		
		for(int i=0; i<arrayTipo.length;i++) {
			if(tipo.contains(arrayTipo[i])) {
				String pokemon="";
				exist=true;
				pokemon=arrayNombre[i];
				System.out.println("Los pokemon de tipo " +tipo+ " son:" +pokemon);
			}
		}
		
		if(exist != true) {
			System.out.println("ADVERTENCIA");
			System.out.println("No hay pokemon de este tipo en el registro de la pokedex");
		}
		
		
	}
	
	private static void luchar1(String[] arrayNombre, int[] arrayNivel, int[] arrayAtaque, int[] arrayDefensa,
			int[] arrayVelocidad, Scanner sc) {
		// TODO Auto-generated method stub
		String poke1="";
		String poke2="";
		double partes=4;
		double media1=0;
		double media2=0;
		
		System.out.println("Introduzca el primer pokemon: ");
		poke1=sc.next();
		
		System.out.println("Introduzca el segundo pokemon: ");
		poke2=sc.next();
		
		for(int i=0; i<arrayNombre.length;i++) {
			if(arrayNombre[i].equalsIgnoreCase(poke1)) {
				media1 = (double)arrayNivel[i] + arrayAtaque[i] + arrayDefensa[i] + arrayVelocidad[i] / partes; 
			}
			if(arrayNombre[i].equalsIgnoreCase(poke2)) {
				media2 = (double)arrayNivel[i] + arrayAtaque[i] +arrayDefensa[i] + arrayVelocidad[i] / partes;	
			}
		}
		
		if(media1 > media2) {
			System.out.println("El vencedor es: " +poke1);
		}else if(media1 < media2) {
			System.out.println("El vencedor es: " +poke2);
		}else if(media1 == media2) {
			System.out.println("Los pokemon quedan en empate");
		}else if(poke1 == poke2) {
			System.out.println("Los pokemon son los mismos");
		}
		
		
	}


	
	

}
