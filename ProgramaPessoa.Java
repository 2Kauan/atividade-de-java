public class ProgramaPessoa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        PessoaFisica p2 = new PessoaFisica();
        PessoaJuridica p3 = new PessoaJuridica();

        p1.setNome("Carlos");
        p1.setDataNasc("29/05/2008");

        p2.setCpf("123.456.789-00");
        p2.setSexo('M');

        p3.setCnpj("12.345.678/0001-00");

        System.out.println("Pessoa: " + p1.getNome() + ", Data de Nascimento: " + p1.getDataNasc());
        System.out.println("Pessoa Física: CPF: " + p2.getCpf() + ", Sexo: " + p2.getSexo());
        System.out.println("Pessoa Jurídica: CNPJ: " + p3.getCnpj());
    }
}