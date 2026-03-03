public class Paciente {
    private String nombre;
    private int edad;
    private double peso;
    private double presion;
    private boolean estable;

    // Constructor
    public Paciente(String nombre, int edad, double peso, double presion) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.presion = presion;
        this.estable = true;
    }

    public int cumplirAnios() {
        return edad++;
    }

    public void aumentarPeso(double cantidad) {
        if (cantidad > 0) {
            peso += cantidad;
        } else {
            System.out.println("Cantidad inválida.");
        }
    }

    public void disminuirPeso(double cantidad) {
        if (cantidad > 0 && cantidad <= peso) {
            peso -= cantidad;
        } else {
            System.out.println("Cantidad inválida.");
        }
    }

    public void subirPresion(double valor) {
        if (valor > 0) {
            presion += valor;
        } else {
            System.out.println("Valor inválido.");
        }
    }

    public void bajarPresion(double valor) {
        if (valor > 0 && valor <= presion) {
            presion -= valor;
        } else {
            System.out.println("Valor inválido.");
        }
    }

    public void empeorarEstado() {
        estable = false;
    }

    public void mejorarEstado() {
        estable = true;
    }

    public void mostrarHistoriaClinica() {
        System.out.println(" HISTORIA CLÍNICA ");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Presión : " + presion);
        System.out.println("Estado estable: " + estable);
    }

    public String getNombre() {
        return nombre;
    }
}

