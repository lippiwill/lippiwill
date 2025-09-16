package Animal; 

import java.util.ArrayList;
import java.util.Collections;

    public class Musica  {
    public static void main(String[] args) {
        ArrayList<Animal> animais = new ArrayList<>();
        
        animais.add(new Pintinho());
        animais.add(new Galo());
        animais.add(new Galinha());
        animais.add(new Cachorro());
        animais.add(new Gato());

        ArrayList<Animal> jaCitados = new ArrayList<>();

        for (Animal animal : animais) {
            System.out.println(animal.versoInicial());
            System.out.println(animal.versoInicial());
            System.out.println(animal.emitirSom());

            // Sons dos já citados, em ordem inversa
            Collections.reverse(jaCitados);
            for (Animal citado : jaCitados) {
                System.out.println(citado.emitirSom());
            }
            Collections.reverse(jaCitados); // volta à ordem original

            System.out.println(); // linha em branco entre estrofes
            jaCitados.add(animal);
        }
    }
}



