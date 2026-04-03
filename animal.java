// CLASSE BASE
abstract class Animal {
    protected String nome;

    public Animal(String nome) {
        this.nome = nome;
    }

    public abstract void mover();
    public abstract void emitirSom();
}

// CLASSES ABSTRATAS
abstract class Mamifero extends Animal {
    public Mamifero(String nome) {
        super(nome);
    }
}

abstract class Ave extends Animal {
    public Ave(String nome) {
        super(nome);
    }

    @Override
    public void mover() {
        System.out.println(nome + " está voando.");
    }
}

abstract class Reptil extends Animal {
    public Reptil(String nome) {
        super(nome);
    }
}

// CLASSES CONCRETAS

// Mamíferos
class Cachorro extends Mamifero {
    public Cachorro(String nome) { super(nome); }
    @Override
    public void mover() { System.out.println(nome + " está correndo."); }
    @Override
    public void emitirSom() { System.out.println("Au Au!"); }
}

class Gato extends Mamifero {
    public Gato(String nome) { super(nome); }
    @Override
    public void mover() { System.out.println(nome + " está saltando."); }
    @Override
    public void emitirSom() { System.out.println("Miau!"); }
}

// Répteis
class Tartaruga extends Reptil {
    public Tartaruga(String nome) { super(nome); }
    @Override
    public void mover() { System.out.println(nome + " está andando devagar."); }
    @Override
    public void emitirSom() { System.out.println("..."); }
}

class Iguana extends Reptil {
    public Iguana(String nome) { super(nome); }
    @Override
    public void mover() { System.out.println(nome + " está rastejando."); }
    @Override
    public void emitirSom() { System.out.println("Hiss!"); }
}

// Aves
class Galinha extends Ave {
    public Galinha(String nome) { super(nome); }
    @Override
    public void mover() { System.out.println(nome + " está ciscando no chão."); }
    @Override
    public void emitirSom() { System.out.println("Cócó!"); }
}

class Calopsita extends Ave {
    public Calopsita(String nome) { super(nome); }
    @Override
    public void emitirSom() { System.out.println("Fiu Fiu!"); }
}

class Pardal extends Ave {
    public Pardal(String nome) { super(nome); }
    @Override
    public void emitirSom() { System.out.println("Piu Piu!"); }
}

class Arara extends Ave {
    public Arara(String nome) { super(nome); }
    @Override
    public void emitirSom() { System.out.println("Arara!"); }
}

// CLASSE MAIN
public class AtividadeAnimais {
    public static void main(String[] args) {
        // Objetos com nomes de variáveis em inglês e valores em português
        Cachorro myDog = new Cachorro("Juninho");
        Gato myCat = new Gato("Neyzinho");
        Tartaruga myTurtle = new Tartaruga("Luizinho");
        Iguana myIguana = new Iguana("Estevinho");
        Galinha myChicken = new Galinha("Ancellotinha");
        Calopsita myCockatiel = new Calopsita("Raphinha");
        Pardal mySparrow = new Pardal("Endrick Bob jr");
        Arara myMacaw = new Arara("Thiaguinho");

        // Agrupando para exibição limpa
        Animal[] animais = {
            myDog, myCat, myTurtle, myIguana, 
            myChicken, myCockatiel, mySparrow, myMacaw
        };

        System.out.println("=== Teste de Classes de Animais ===");
        System.out.println();

        for (Animal a : animais) {
            System.out.println("Tipo: " + a.getClass().getSimpleName());
            a.mover();
            a.emitirSom();
            System.out.println("--------------------------------");
        }
    }
}