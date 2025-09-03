public abstract class Funcionario {
    private String nome;
    private double salario;
    private int idade;
    public static final double SALARIO_MAXIMO = 10000.0;

    public Funcionario(String nome, double salario, int idade) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (salario > SALARIO_MAXIMO) {
            throw new IllegalArgumentException("Salário não pode ultrapassar dos R$10.000");
        }
        if (idade <= 0) {
            throw new IllegalArgumentException("Idade inválida");
        }

        this.nome = nome;
        this.salario = salario;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public int getIdade() {
        return idade;
    }

    public abstract void exibirInformacoes();
}
