public class Administrativo extends Funcionario {
    private String departamento;

    public Administrativo(String nome, double salario, int idade, String departamento) {
        super(nome, salario, idade);
        if (departamento == null || departamento.isEmpty()) {
            throw new IllegalArgumentException("Departamento não pode ser vazio");
        }
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Funcionário Administrativo");
        System.out.println("Nome: " + getNome());
        System.out.println("Salario: R$ " + getSalario());
        System.out.println("Idade: " + getIdade());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println();
    }
}
