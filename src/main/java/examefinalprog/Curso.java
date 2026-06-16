package examefinalprog;

public abstract class Curso {
    private String codigo, titulo, instructor;
    private double precio;

    public Curso(String codigo, String titulo, String instructor, double precio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.instructor = instructor;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public String generarAlias(){
        return this.getTitulo().toUpperCase().substring(0,3) + "-" + this.getInstructor().toUpperCase().substring(0,3);
         
    }

    @Override
    public String toString() {
        return "Curso{codigo=" + codigo + ", titulo=" + titulo + ", instructor=" + instructor + ", precio=" + precio;
    }
    
    public abstract double calcularPrecioFinal();
}
