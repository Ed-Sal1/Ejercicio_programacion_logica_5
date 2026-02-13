package org.generation;

import java.util.*;

public class LogicaDeProgramacion {
    public static void main(String[] args) {
        Map<String,String> diccionario = new HashMap<>();

        diccionario.put("pen", "pluma");
        diccionario.put("pencil", "lapiz");
        diccionario.put("book", "libro");
        diccionario.put("notebook", "cuaderno");
        diccionario.put("phone", "telefono");
        diccionario.put("mouse", "raton");
        diccionario.put("coin", "moneda");
        diccionario.put("keyword", "teclado");
        diccionario.put("cup", "taza");
        diccionario.put("bike", "bici");
        diccionario.put("clock", "reloj");
        diccionario.put("backpack", "mochila");
        diccionario.put("videogame", "videojuego");
        diccionario.put("chiken", "gallina");
        diccionario.put("head", "cabeza");
        diccionario.put("shoulder", "hombro");
        diccionario.put("man", "hombre");
        diccionario.put("woman", "mujer");
        diccionario.put("kid", "nino");
        diccionario.put("medecine", "medicina");
        diccionario.put("jump", "saltar");

        List<String> palabras = new ArrayList<>(diccionario.keySet());

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        System.out.println("Traduce las siguientes palabras: ");

        int contador = 0;

        while(contador < 5){
            int palabraAleatoria = (int) (Math.random() * palabras.size());

            String palabraEsp = palabras.get(palabraAleatoria);
            String palabraIng = diccionario.get(palabraEsp);

            System.out.print("La traduccion de " + palabraEsp + " es: ");

            String respuesta = scanner.nextLine().toLowerCase().trim();

            if(respuesta.equals(palabraIng)){
                correctas ++;
            }else {
                incorrectas ++;
            }

            contador ++;
        }

        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);



    }
}
