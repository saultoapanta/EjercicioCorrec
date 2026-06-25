
package correccion;

public class Administrativo extends Persona{
    private String jornada;
    private int hijos;
    private int[] edad;
    
    private static double sueldo = 850.0;
    private static double bonoJ = 2.50;
    
    public Administrativo() {
    }

    public Administrativo(String jornada, int hijos, int[]edad, int cedula, String nombre, String direccion, int telefono) {
        super(cedula, nombre, direccion, telefono);
        this.jornada = jornada;
        this.hijos=hijos;
        this.edad=edad;
    }
    
    public double calcuBono() {
        double bono=0;
        for (int e : edad) {
            bono += 20;          
            if (e < 18) {
                bono += 15;       
            }
        }
        return bono;
    }
    
    public double calcSueldo(){
        return sueldo+bonoJ +calcuBono();
    }
    
    public void imprimir(){
        super.imprim();
        System.out.println("su jornada: "+ jornada+ "\nsus hijos: "+hijos+
                "\nedad de sus hijos"+edad
                +"pago total a recibir: "+calcSueldo());
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public int getHijos() {
        return hijos;
    }

    public void setHijos(int hijos) {
        this.hijos = hijos;
    }

    public int[] getEdad() {
        return edad;
    }

    public void setEdad(int[] edad) {
        this.edad = edad;
    }
    
    
    
}
