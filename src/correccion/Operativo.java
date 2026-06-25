
package correccion;

public class Operativo extends Persona{
    private String especialid;
    private int hijos;
     private int[]  edadHijo; 
    
    
    private static double sueldo = 920.0;
    private static final double bonoCampo   = 10.0;
    private static final double bonoPapeleo =  5.0;
    
    public Operativo() {
    }

    public Operativo(String especialid, int hijos, int[] edadHijo, int cedula, String nombre, String direccion, int telefono) {
        super(cedula, nombre, direccion, telefono);
        this.especialid = especialid;
        this.hijos=hijos;
        this.edadHijo=edadHijo;
    }
    
    public double calcBonoModal() {
        if (especialid.equalsIgnoreCase("campo")) {
            return bonoCampo;
        } else {
            return bonoPapeleo;
        }
    }
    
     public double calcBonoHijos() {
        double bono = 0;
        for (int edad : edadHijo) {
            bono += 20;        // $20 por cada hijo
            if (edad < 18) {
                bono += 15;    // $15 extra si es menor de edad
            }
        }
        return bono;
    }
     
     
    public double calcularSueldo() {
        return sueldo + calcBonoModal() + calcBonoHijos();
    }
    
     public void imprimir() {
        super.imprim();
        System.out.println("-----OPERATIVO-------");
        System.out.printf("  Modalidad            : %s%n", especialid);
        System.out.printf("  Sueldo base          : $ %.2f%n", sueldo);
        System.out.printf("  Bono modalidad       : $ %.2f%n", calcBonoModal());
        System.out.printf("  Bono hijos (%d)       : $ %.2f%n",
                          edadHijo.length, calcBonoHijos());
     
    
        for (int i = 0; i < edadHijo.length; i++) {
            String extra = edadHijo[i] < 18 ? " + $15 menor de edad" : "";
            System.out.printf("    Hijo %d — %d años → $20%s%n",
                              i + 1, edadHijo[i], extra);
        }
        System.out.printf("total pago: $ %.2f%n", calcularSueldo());
        System.out.println("---------------------");
    
     }
 
     
    public String getEspecialid() {
        return especialid;
    }

    public void setEspecialid(String especialid) {
        this.especialid = especialid;
    }

    public int getHijos() {
        return hijos;
    }

    public void setHijos(int hijos) {
        this.hijos = hijos;
    }

    public int[] getEdadHijo() {
        return edadHijo;
    }

    public void setEdadHijo(int[] edadHijo) {
        this.edadHijo = edadHijo;
    }
    
}
