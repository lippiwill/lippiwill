package Animal;

public abstract class Animal {
    private String nome;
    private String som;

    public Animal(String nome, String som) {
        this.nome = nome;
        this.som = som;
    }

    public String getNome() {
        return nome;
    }

    public String getSom() {
        return som;
    }

    public String versoInicial() {
        return "Lá em casa tinha um " + nome;
    }

    public String emitirSom() {
        return "E o " + nome + " " + som;
    }
}

    




