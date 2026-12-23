import java.util.Scanner;

public class MasaCorporal {
    // atributo de instancia
    private String nombre;
    private double peso;
    private double estatura;

    // atributo de clase
    private static String nombreHospital = "Santa Barbara";

    private static final double bajaPeso = 18.5;
    private static final double pesoNormal = 25.0;
    private static final double sobrePeso = 30.0;

    public MasaCorporal(String nombre, double peso, double estatura) {
        this.nombre = nombre;
        this.peso = peso;
        this.estatura = estatura;

    }

    public double imc() {
        return peso / Math.pow(estatura, 2);
    }

    public String clasificadorMasaCorporal() {
        double masaCorporal = imc();
        String categoria;

        if (masaCorporal < bajaPeso) {
            categoria = "Bajo peso";
        } else if (masaCorporal < pesoNormal) {
            categoria = "Peso normal";
        } else if (masaCorporal < sobrePeso) {
            categoria = "Sobrepso";
        } else {
            categoria = "Obesidad";
        }
        return "Paciente: " + nombre + " del hospital: " + nombreHospital + " con indice de masa corporal: "
                + String.format("%.2f", masaCorporal) + " se encuentra en la categoria: " + categoria;

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese su nombre: ");
        String n = teclado.nextLine();
        System.out.println("Ingrese su peso: ");
        double p = teclado.nextDouble();
        System.out.println("Ingrese su estatura: ");
        double e = teclado.nextDouble();

        MasaCorporal persona = new MasaCorporal(n, p, e);
        System.out.println(persona.clasificadorMasaCorporal());

    }

}
