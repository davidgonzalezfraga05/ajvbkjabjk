package examefinalprog;

public class CursoPractico extends Curso {
    
    private int numEjercicios;

    public CursoPractico(String codigo, String titulo, String instructor, double precio, int numEjercicios) {
        super(codigo, titulo, instructor, precio);
        this.numEjercicios = numEjercicios;
    }

    public int getNumEjercicios() {
        return numEjercicios;
    }

    public void setNumEjercicios(int numEjercicios) {
        this.numEjercicios = numEjercicios;
    }

    @Override
    public String toString() {
        return super.toString() + ", numEjercicios=" + numEjercicios + "}Curso Práctico \n";
    }

    @Override
    public double calcularPrecioFinal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
