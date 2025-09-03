import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        try {
            Funcionario adm1 = new Administrativo("Maria", 4500.0, 30, "Recursos Humanos");
            Funcionario tec1 = new Tecnicos("João", 5500.0, 28, "TI", "Redes");

            funcionarios.add(adm1);
            funcionarios.add(tec1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar funcionário: " + e.getMessage());
        }

        for (Funcionario f : funcionarios) {
            f.exibirInformacoes();
        }
    }
}
