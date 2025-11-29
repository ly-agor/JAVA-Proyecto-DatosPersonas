import java.util.Random;

public class Persona {

    //Atributos
    private String nombre;
    private int edad;
    private String dni;
    private final static char SEXO_DEF ='H'; // H -> Hombre     M -> Mujer
    private char sexo;
    private double altura;
    private double peso;

    //Constructores
    public Persona(){
        nombre="";
        edad=0;
        sexo= SEXO_DEF;
        altura=0;
        peso=0;
        generaDNI();
    }

    public Persona(String nombre, int edad, char sexo){
        this.nombre=nombre;
        this.edad=edad;
        this.sexo=sexo;
        altura=0;
        peso=0;
        generaDNI();
    }

    public Persona(String nombre, int edad, char sexo, double altura, double peso){
        this.nombre=nombre;
        this.edad=edad;
        this.sexo=sexo;
        this.peso=peso;
        this.altura=altura;
        generaDNI();
    }

    //Métodos
    public int calcularIMC(){
       double IMC=(peso/(altura*altura));

       if (IMC < 20){
           return -1; //Devuelve -1 si está en infrapeso
       }
       else if ((IMC >= 20) && (IMC <= 25)){
           return 0; //Devuelve 0 si está en el peso ideal
       }
       else{
           return 1; //Devuelve 1 si está en sobrepeso
       }
    }

    public boolean esMayorDeEdad(){
        boolean mayor=false;
        if (edad>=18){
            mayor=true;
        }
        return mayor;
    }

    public String toString(){ //Método para obtener toda la información de la Persona
        return "Información de la persona: \n"
                + "Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "DNI: " + dni + "\n"
                + "Sexo: " + sexo + "\n"
                + "Altura: " + altura + "\n"
                + "Peso: " + peso;
    }

    public void generaDNI(){
        Random r= new Random();
        int numDNI = 10000000 + r.nextInt(90000000); //Generamos un nº aleatorio de 8 cifras

        //Generamos la letra
        char[] letras = {'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','C','K','E'};
        char letraDNI = letras[numDNI%23];

        //Como el DNI lo hemos declarado como String, pasamos el número a String
        String numDNI2 = String.valueOf(numDNI);
        dni = numDNI2 + letraDNI;
    }

    //Getters y setters
    public String getNombre(){
        return nombre;
    }

    public String getDNI(){
        return dni;
    }

    public int getEdad(){
        return edad;
    }

    public char getSexo(){
        return sexo;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}
