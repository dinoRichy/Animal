package interfaces;

import herencia.herpersona.AlumnoPregrado;
import herencia.herpersona.Persona;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static herencia.explicacion.Main.menu;

public class Main {
    public static void main(String[] args) {
        List<IAnimal> animales = new ArrayList<IAnimal>();
        Scanner sc = new Scanner(System.in);
        String nombre;
        int opc;
        do {
            menu();
            System.out.println("ingrese una opcion: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    System.out.println("Ingrese el nombre de un perro");
                    nombre = sc.nextLine();
                    animales.add(new Perro(nombre));
                }
                break;

                case 2: {
                    System.out.println("Ingrese el nombre de un gato");
                    nombre = sc.nextLine();
                    animales.add(new Gato(nombre));
                }
                break;

                case 3: {
                    for (IAnimal a : animales) {
                        Animal p = (Animal) a;
                        System.out.println("Nombre: " + p.getNombre()+"\nTipo:" + p.tipoAnimal() +"\nSonido"+ p.comunicarse());
                    }
                }
                break;

                case 4: {
                    for (IAnimal a : animales) {
                        if (a instanceof Perro) {
                            Animal p = (Animal) a;
                            System.out.println("Nombre: " + p.getNombre()+"\nTipo:" + p.tipoAnimal() +"\nSonido"+ p.comunicarse());
                        }
                    }
                }
                break;

                case 5: {
                    for (IAnimal a : animales) {
                        if (a instanceof Gato) {
                            Animal p = (Animal) a;
                            System.out.println("Nombre: " + p.getNombre()+"\nTipo:" + p.tipoAnimal() +"\nSonido"+ p.comunicarse());
                        }
                    }
                }
                break;
            }
        } while (opc != 6);
    }
        public static void menu () {
            System.out.println("1. Ingrese perro");
            System.out.println("2. Ingrese gato");
            System.out.println("3. Mostrar lista");
            System.out.println("4. Mostrar perros");
            System.out.println("5. Mostrar gatos");
            System.out.println("6.Salir");
        }
    }

