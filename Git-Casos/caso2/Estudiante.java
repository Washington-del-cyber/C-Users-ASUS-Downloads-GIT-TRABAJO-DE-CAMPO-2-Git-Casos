public class Estudiante {
    private String nombre;
    private String codigo;
    private int edad;
    private double promedio;
    public Estudiante(String nombre, String codigo, int edad, double promedio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.edad = edad;
        this.promedio = promedio;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }
    @Override
    public String toString() { 
        return "Estudiante" + 
                ", nombre='" + nombre + '\\' +
                ", codigo='" + codigo + '\\' +
                ", edad=" + edad + 
                ", promedio=" + promedio + '}';
    }
    public Estudiante() {
    }
}
