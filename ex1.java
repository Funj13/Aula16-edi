import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class ex1 {
    

    public static boolean isPalindromo(String entrada) {
     
        String limpo = entrada.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
      
        if (limpo.isEmpty()) {
            return false;
        }
        
        
        Deque<Character> deque = new LinkedList<>();
        for (char c : limpo.toCharArray()) {
            deque.addLast(c);
        }
        
       
        while (deque.size() > 1) {
            char inicio = deque.removeFirst();
            char fim = deque.removeLast();
            
            if (inicio != fim) {
                return false;
            }
        }
        
        return true;
    }
    
 
    public static String identificarTipo(String entrada) {
        String limpo = entrada.replaceAll("[^a-zA-Z0-9]", "");
        
        if (limpo.isEmpty()) {
            return "Entrada vazia";
        }
        
        if (limpo.matches("\\d+")) {

            if (entrada.matches("\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}|\\d{2,4}[/-]\\d{1,2}[/-]\\d{1,2}")) {
                return "Data";
            }
            return "Número";
        }
        
        if (entrada.contains(" ")) {
            return "Frase";
        }
        
       
        if (limpo.matches("[a-zA-Z]+")) {
            return "Palavra";
        }
        
        return "Entrada mista";
    }
    

    public static void exibirDeque(String entrada) {
        String limpo = entrada.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Deque<Character> deque = new LinkedList<>();
        
        for (char c : limpo.toCharArray()) {
            deque.addLast(c);
        }
        
        System.out.println("Conteúdo da DEQUE: " + deque);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        
        System.out.println("=====================================");
        System.out.println("  VERIFICADOR DE PALÍNDROMO COM DEQUE");
        System.out.println("=====================================\n");
        
        while (continuar) {
            System.out.print("Digite uma palavra, número, data ou frase (ou 'sair' para encerrar): ");
            String entrada = scanner.nextLine();
            
            if (entrada.equalsIgnoreCase("sair")) {
                System.out.println("\nPrograma encerrado!");
                continuar = false;
                break;
            }
            
            if (entrada.trim().isEmpty()) {
                System.out.println("❌ Entrada inválida! Digite algo.\n");
                continue;
            }
            
            String tipo = identificarTipo(entrada);
            
            boolean result = isPalindromo(entrada);
            
            System.out.println("\n--- Resultado ---");
            System.out.println("Tipo de entrada: " + tipo);
            exibirDeque(entrada);
            System.out.println("Entrada original: " + entrada);
            String limpo = entrada.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            System.out.println("Entrada processada: " + limpo);
            
            if (result) {
                System.out.println("✓ É um PALÍNDROMO!");
            } else {
                System.out.println("✗ NÃO é um palíndromo.");
            }
            System.out.println();
        }
        
        scanner.close();
    }
}
