public class Tecnicos extends Funcionario {
    private String departamento;
    private String especialidades;

    public Tecnicos(String nome, double salario, int idade, String departamento, String especialidades) {
        super(nome, salario, idade);
        if (departamento == null || departamento.isEmpty()) {
            throw new IllegalArgumentException("Departamento não pode estar vazio");
        }
        if (especialidades == null || especialidades.isEmpty()) {
            throw new IllegalArgumentException("Especilidades não pode estar vazia");
        }
        this.departamento = departamento;
        this.especialidades = especialidades;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getEspecialidades() {
        return especialidades;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Funcionário Técnico");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário: R$ " + getSalario());
        System.out.println("Idade: " + getIdade());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Especialidades: " + getEspecialidades());
        System.out.println();
    }
}
