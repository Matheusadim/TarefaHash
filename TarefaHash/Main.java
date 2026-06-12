public class Main {
    public static void main(String[] args) {
        AlunoHashTable tabela = new AlunoHashTable();

        Aluno a1 = new Aluno("João", "Engenharia", 20);
        Aluno a2 = new Aluno("Maria", "Ciência da Computação", 22);
        Aluno a3 = new Aluno("Carlos", "Sistemas de Informação", 25);

        tabela.put(a1.getNome(), a1.getCurso(), a1.getIdade(), a1);
        tabela.put(a2.getNome(), a2.getCurso(), a2.getIdade(), a2);
        tabela.put(a3.getNome(), a3.getCurso(), a3.getIdade(), a3);

        System.out.println("Tamanho atual: " + tabela.size());

        Aluno buscado = tabela.get("João", "Engenharia", 20);
        System.out.println("Aluno encontrado: " + buscado);

        System.out.println("Contém Maria? " + tabela.containsKey("Maria", "Ciência da Computação", 22));

        tabela.remove("Carlos", "Sistemas de Informação", 25);
        System.out.println("Tamanho após remoção: " + tabela.size());
        
        tabela.clear();
        System.out.println("Está vazia após clear? " + tabela.isEmpty());
    }
}