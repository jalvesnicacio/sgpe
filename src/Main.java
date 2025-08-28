import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Notebook n1 = new Notebook("NB7653476", 4000.00);
        List<? extends Eletronico> meusEletronicos = Arrays.asList(
                new Notebook("n15698", 2000.00),
                new Smartphone("SP7651", 3000.00)
        );

        for (Eletronico el : meusEletronicos) {
            el.ligar();
        }
    }
}
