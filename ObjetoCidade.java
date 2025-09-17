package Aula7;

public class ObjetoCidade {

	public static void main(String[] args) {
		        
		        
		        Estado estado = new Estado("São Paulo", "SP");
		        Cidade cidade = new Cidade("Campinas", estado);
		        
		        System.out.println("Cidade: " + cidade.getNome());
		        System.out.println("Estado: " + cidade.getEstado().getNome());
		        System.out.println("Sigla: " + cidade.getEstado().getSigla());
		    }
		}
