import java.util.*;

public class Main {

        public static void main(String[] args) {

            Scanner teclado = new Scanner(System.in);
            ArrayList<Paciente> lstPacientes = new ArrayList<>();

            int opcion;
            do {
                System.out.println("MENU CLINICA");
                System.out.println("1. Crear paciente");
                System.out.println("2. Buscar paciente");
                System.out.println("3. Modificar edad");
                System.out.println("4. Modificar peso");
                System.out.println("5. Modificar presión");
                System.out.println("6. Cambiar estado");
                System.out.println("7. Mostrar información");
                System.out.println("8. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {

                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = teclado.nextLine();

                        System.out.print("Edad: ");
                        int edad = teclado.nextInt();

                        System.out.print("Peso: ");
                        double peso = teclado.nextDouble();

                        System.out.print("Presión: ");
                        double presion = teclado.nextDouble();

                        Paciente p = new Paciente(nombre, edad, peso, presion);
                        lstPacientes.add(p);

                        System.out.println("Paciente creado.");
                        p.mostrarHistoriaClinica();
                    }

                    case 2 -> {
                        System.out.print("Ingrese nombre del paciente: ");
                        String nombreBuscar = teclado.nextLine();

                        for (Paciente p : lstPacientes) {
                            if (p.getNombre().equalsIgnoreCase(nombreBuscar)) {
                                p.mostrarHistoriaClinica();
                            }
                        }
                    }

                    case 3 -> {
                        System.out.print("Nombre del paciente: ");
                        String nombre = teclado.nextLine();

                        for (Paciente p : lstPacientes) {
                            if (p.getNombre().equalsIgnoreCase(nombre)) {
                                System.out.println("ANTES:");
                                p.mostrarHistoriaClinica();

                                p.cumplirAnios();

                                System.out.println("DESPUÉS:");
                                p.mostrarHistoriaClinica();
                            }
                        }
                    }

                    case 4 -> {
                        System.out.print("Nombre del paciente: ");
                        String nombre = teclado.nextLine();

                        for (Paciente p : lstPacientes) {
                            if (p.getNombre().equalsIgnoreCase(nombre)) {

                                System.out.println("ANTES:");
                                p.mostrarHistoriaClinica();

                                System.out.println("1. Aumentar peso");
                                System.out.println("2. Disminuir peso");
                                int op = teclado.nextInt();
                                System.out.print("Cantidad: ");
                                double cant = teclado.nextDouble();

                                if (op == 1) p.aumentarPeso(cant);
                                else if (op == 2) p.disminuirPeso(cant);

                                System.out.println("DESPUÉS:");
                                p.mostrarHistoriaClinica();
                            }
                        }
                    }

                    case 5 -> {
                        System.out.print("Nombre del paciente: ");
                        String nombre = teclado.nextLine();

                        for (Paciente p : lstPacientes) {

                            if (p.getNombre().equalsIgnoreCase(nombre)) {

                                System.out.println("HistoriaClinica:");
                                p.mostrarHistoriaClinica();

                                System.out.println("1. Subir presión");
                                System.out.println("2. Bajar presión");
                                int op = teclado.nextInt();
                                System.out.print("Valor: ");
                                double valor = teclado.nextDouble();

                                if (op == 1) p.subirPresion(valor);
                                else if (op == 2) p.bajarPresion(valor);

                                System.out.println("DESPUÉS:");
                                p.mostrarHistoriaClinica();
                            }
                        }
                    }

                    case 6 -> {
                        System.out.print("Nombre del paciente: ");
                        String nombre = teclado.nextLine();

                        for (Paciente p : lstPacientes) {

                            if (p.getNombre().equalsIgnoreCase(nombre)) {

                                System.out.println("ANTES:");
                                p.mostrarHistoriaClinica();

                                System.out.println("1. Mejorar estado");
                                System.out.println("2. Empeorar estado");
                                int op = teclado.nextInt();

                                if (op == 1) p.mejorarEstado();
                                else if (op == 2) p.empeorarEstado();

                                System.out.println("DESPUÉS:");
                                p.mostrarHistoriaClinica();
                            }
                        }
                    }

                    case 7 -> {
                        for (Paciente p : lstPacientes) {
                            p.mostrarHistoriaClinica();
                        }
                    }

                    case 8 -> System.out.println("Saliendo del sistema...");

                    default -> System.out.println("Opción inválida.");
                }

            } while (opcion != 8);
        }
    }

