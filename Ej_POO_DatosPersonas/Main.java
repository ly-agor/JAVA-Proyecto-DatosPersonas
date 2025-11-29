import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Pedimos por teclado nombre, edad, sexo, peso y altura
        Scanner sc=new Scanner(System.in);
        System.out.println("Escribe los siguientes datos: ");
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Sexo: H/M ");
        char sexo = sc.nextLine().charAt(0);
        System.out.println("Peso en kg: ");
        double peso = sc.nextDouble();
        System.out.println("Altura en m: ");
        double altura = sc.nextDouble();

        //El primer objeto Persona tendrá todas las variables pedidas por teclado
        Persona p1=new Persona(nombre, edad, sexo, altura, peso);

        //El segundo, tendrá todos los valores menos peso y altura (lo introducimos con set)
        Persona p2=new Persona(nombre, edad, sexo);
        p2.setPeso(80.5);
        p2.setAltura(1.56);

        //El tercero, tendrá todo por defecto y le añadiremos los valores con set
        Persona p3=new Persona();
        p3.setNombre("Inés Bartolomé");
        p3.setEdad(26);
        p3.setSexo('M');
        p3.setPeso(60.5);
        p3.setAltura(1.65);
        p3.generaDNI();

        //Calculamos el IMC de las 3 personas
        System.out.println("IMC p1: " + p1.calcularIMC());
        System.out.println("IMC p2: " + p2.calcularIMC());
        System.out.println("IMC p3: " + p3.calcularIMC());

        //¿Son mayores de edad?
        System.out.println("p1 es mayor de edad? " + p1.esMayorDeEdad());
        System.out.println("p2 es mayor de edad? " + p2.esMayorDeEdad());
        System.out.println("p3 es mayor de edad? " + p3.esMayorDeEdad());

        //Mostramos la info completa
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

    }
}
