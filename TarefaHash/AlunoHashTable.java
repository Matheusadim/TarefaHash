public class AlunoHashTable {
    
    private class Node {
        String chave;
        Aluno aluno;
        Node proximo;

        public Node(String chave, Aluno aluno) {
            this.chave = chave;
            this.aluno = aluno;
            this.proximo = null;
        }
    }

    private Node[] tabela;
    private int quantidade;
    private static final int CAPACIDADE_INICIAL = 16;
    private static final double FATOR_DE_CARGA = 0.75;

    public AlunoHashTable() {
        tabela = new Node[CAPACIDADE_INICIAL];
        quantidade = 0;
    }

    private String gerarChave(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    private int hashFunction(String key, int tableSize) {
        long hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = hash + key.charAt(i);
        }
        return (int) (Math.abs(hash) % tableSize);
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        if (quantidade >= tabela.length * FATOR_DE_CARGA) {
            redimensionar();
        }

        String chave = gerarChave(nome, curso, idade);
        int indice = hashFunction(chave, tabela.length);

        Node atual = tabela[indice];
        
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                atual.aluno = aluno;
                return;
            }
            atual = atual.proximo;
        }

        Node novoNo = new Node(chave, aluno);
        novoNo.proximo = tabela[indice];
        tabela[indice] = novoNo;
        quantidade++;
    }

    public Aluno get(String nome, String curso, int idade) {
        String chave = gerarChave(nome, curso, idade);
        int indice = hashFunction(chave, tabela.length);

        Node atual = tabela[indice];
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                return atual.aluno;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public void remove(String nome, String curso, int idade) {
        String chave = gerarChave(nome, curso, idade);
        int indice = hashFunction(chave, tabela.length);

        Node atual = tabela[indice];
        Node anterior = null;

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                if (anterior == null) {
                    tabela[indice] = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                quantidade--;
                return;
            }
            anterior = atual;
            atual = atual.proximo;
        }
    }

    public boolean containsKey(String nome, String curso, int idade) {
        return get(nome, curso, idade) != null;
    }

    public int size() {
        return quantidade;
    }

    public boolean isEmpty() {
        return quantidade == 0;
    }

    public void clear() {
        tabela = new Node[CAPACIDADE_INICIAL];
        quantidade = 0;
    }

    private void redimensionar() {
        int novaCapacidade = tabela.length * 2;
        Node[] novaTabela = new Node[novaCapacidade];

        for (int i = 0; i < tabela.length; i++) {
            Node atual = tabela[i];
            while (atual != null) {
                Node proximoNo = atual.proximo;
                
                int novoIndice = hashFunction(atual.chave, novaCapacidade);
                
                atual.proximo = novaTabela[novoIndice];
                novaTabela[novoIndice] = atual;
                
                atual = proximoNo;
            }
        }
        tabela = novaTabela;
    }
}