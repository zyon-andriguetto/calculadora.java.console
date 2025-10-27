import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OperationRegistry registry = new OperationRegistry();
        registry.register(new Add());
        registry.register(new Sub());
        registry.register(new Mul());
        registry.register(new Div());
        registry.register(new Pow());
        registry.register(new Mod());
        registry.register(new Sqrt());
        registry.register(new Factorial());
        registry.register(new Neg());

        Calculator calculator = new Calculator(registry);
        Scanner sc = new Scanner(System.in);
        System.out.println("Calculadora OOP (digite %help para ajuda)");
        Double last = null;

        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            if (line.equalsIgnoreCase("%exit")) break;
            if (line.equalsIgnoreCase("%help")) {
                System.out.println("""
Comandos:
  - Digite expressões: ex: 2 + 3*4, sqrt(9)+2^3, 5!+3, -(2+3)*4, 10 % 3
  - Operadores: +  -  *  /  ^  %  !  ( )   e função sqrt(x)
  - Unário negativo: -(...) ou -3
  - Use 'ans' para o último resultado (se existir)
  - %history  : mostra histórico
  - %clear    : limpa histórico
  - %exit     : sair
                """);
                continue;
            }
            if (line.equalsIgnoreCase("%history")) {
                calculator.getHistory().print();
                continue;
            }
            if (line.equalsIgnoreCase("%clear")) {
                calculator.getHistory().clear();
                System.out.println("Histórico limpo.");
                continue;
            }

            try {
                String exprText = line;
                if (last != null) {
                    exprText = exprText.replaceAll("\\bans\\b", last.toString());
                }
                double result = calculator.evaluate(exprText);
                last = result;
                System.out.println(result);
            } catch (Exception ex) {
                System.out.println("Erro: " + ex.getMessage());
            }
        }
        System.out.println("Tchau!");
        sc.close();
    }
}