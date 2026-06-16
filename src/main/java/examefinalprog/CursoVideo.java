package examefinalprog;

public class CursoVideo extends Curso implements Inscribible {
    private int horas;

    public CursoVideo(String codigo, String titulo, String instructor, double precio, int horas) {
        super(codigo, titulo, instructor, precio);
        this.horas = horas;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    @Override
    public String toString() {
        return super.toString() + ",  horas=" + horas + "}Curso Vídeo\n";
    }
    
    public double calcularPrecioFinal(){
        return this.getPrecio() + horas*2;
    }
    
    public boolean inscribirse(String alumno){
        System.out.println("Alumno " + alumno + " inscrito en curso on-line");
        return true;
    }
    
}
