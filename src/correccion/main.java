
package correccion;

import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        Administrativo[] listaAdm = new Administrativo[2];
        for (int i = 0; i < 2; i++) {
            Administrativo a = new Administrativo();
            a.setCedula(Integer.parseInt(JOptionPane.showInputDialog("ingrese su cedula: ")));
            a.setNombre(JOptionPane.showInputDialog("ingrese su nombre: "));
            a.setDireccion(JOptionPane.showInputDialog("ingrese su direccion: "));
            a.setTelefono(Integer.parseInt(JOptionPane.showInputDialog("ingrese su telefono")));
            a.setJornada(JOptionPane.showInputDialog("ingrese su jornada"));
            a.setHijos(Integer.parseInt(JOptionPane.showInputDialog("ingrese cuantos hijos tiene")));
            a.imprimir();
            listaAdm[i]= a; 
            
            
            
        
      
        Administrativo a2 = new Administrativo(
            "matutina", 3, new int[]{5, 17, 30},
            1002, "Luis Mora", "Calle Sur 5", 555002
        );
        a2.imprimir();
    
                
            
        }
    }
}
