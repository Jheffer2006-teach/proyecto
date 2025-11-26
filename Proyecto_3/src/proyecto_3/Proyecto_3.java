/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_3;

import java.util.*;
import javax.swing.*;

/**
 *
 * @author jose
 */
public class Proyecto_3 {

    /**
     * @param args the command line arguments
     */
    
    static ArrayList<Usuario>usuarios = new ArrayList<>();
     
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean continuar = true;
        do { // Menú principal
            try {
                int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "--- GESTOR DE PAGOS --- \n 1. INGRESAR \n 2. REGISTRARME \n 3. SALIR DEL PROGRAMA \n Seleccione una opcion:"));
               
                switch (opcion) {
                    case 1:
                        Ingreso(entrada);
                        break;
                    case 2: 
                        Registro(entrada);
                        break;
                    case 3: 
                        JOptionPane.showMessageDialog(null, "SALIENDO DEL PROGRAMA...");
                        continuar = false;
                        break;                
                    default:
                        JOptionPane.showMessageDialog(null, "OPCIÓN INVÁLIDA. INTENTE DE NUEVO.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Intente de nuevo.");
                
            }
        } while (continuar);
    }

    static void Registro(Scanner entrada) {
        try {
            String Nombre = JOptionPane.showInputDialog(null, "--- REGISTRO --- \n Ingresa el nombre");
         
            while (!esNombreValido(Nombre)) {
                JOptionPane.showMessageDialog(null, "El nombre solo puede contener letras. Intente nuevamente.");
                Nombre = JOptionPane.showInputDialog(null, "Ingresa el nombre (solo letras)");       
            }

            int ID = Integer.parseInt(JOptionPane.showInputDialog(null, "--- REGISTRO --- \n Ingresa la cedula"));
            
            
            if (cedulaExiste(ID)) {
                JOptionPane.showMessageDialog(null, "YA EXISTE UN USUARIO CON ESA CÉDULA. REGISTRO CANCELADO.");           
                return;
            }

            int Contraseña = Integer.parseInt(JOptionPane.showInputDialog(null, "--- REGISTRO --- \n Cree una contraseña (Solo numeros)"));
            
            usuarios.add(new Usuario(Nombre, ID, Contraseña));

            JOptionPane.showMessageDialog(null, "USUARIO REGISTRADO CORRECTAMENTE");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en el registro. Asegúrese de ingresar los datos correctamente.");
        }
    }

    static void Ingreso(Scanner entrada) {
        try {
            String NombreIngreso = JOptionPane.showInputDialog(null, "--- INGRESO --- \n Nombre");

            int IDingreso = Integer.parseInt(JOptionPane.showInputDialog(null, "--- INGRESO --- \n Cedula"));

            int ContraseñaIngreso = Integer.parseInt(JOptionPane.showInputDialog(null, "--- INGRESO --- \n Contraseña"));

            Usuario u = buscarUsuario(NombreIngreso, IDingreso, ContraseñaIngreso);

            if (u != null) {
                JOptionPane.showMessageDialog(null, "INGRESO CORRECTO. BIENVENIDO " + u.getNombre());
                Nomina(entrada);
            } else {
                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en el ingreso. Asegúrese de ingresar los datos correctamente.");
        }
    }

    static void Nomina(Scanner entrada) {
        do {
            try {
                int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "--- NOMINA --- \n 1. INFORMACIÓN DE NOMINA \n 2. MI PAGO \n 3. SALIR DEL SISTEMA \n Seleccione una opción"));
                
                switch (opcion) {
                    case 1:
                        mostrarInformacionNomina();
                        break;
                    case 2: 
                        calcularPago(entrada);
                        break;
                    case 3: 
                        JOptionPane.showMessageDialog(null, "SALIENDO DEL SISTEMA...");
                        return;                 
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida. Intente de nuevo.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Intente de nuevo.");
            }
        } while (true);
    }

    static void mostrarInformacionNomina() {
        JOptionPane.showMessageDialog(null, "--- INFORMACIÓN DE NOMINA --- \n 1. Gerente: $5,000,000 base + $25,000 por hora extra. \n 2. Supervisor: $3,000,000 base + $15,000 por hora extra. \n 3. Asistente: $1,500,000 base + $8,000 por hora extra.");
    }

    static void calcularPago(Scanner entrada) {
        int cargo = Integer.parseInt(JOptionPane.showInputDialog(null, "--- MI PAGO --- \n 1. Gerente \n 2. Supervisor \n 3. Asistente \n Seleccione su cargo:"));

        try {
            Empleado emp = null;
            switch (cargo) {
                case 1:
                    emp = new Gerente();
                    break;
                case 2:
                    emp = new Supervisor();
                    break;
                case 3:
                    emp = new Asistente();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Cargo inválido. Volviendo al menú principal...");
                    return;
            }
            calcularPagoEmpleado(entrada, emp);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Entrada inválida. Intente de nuevo.");
        }
    }

    static void calcularPagoEmpleado(Scanner entrada, Empleado emp) {
        try {
            String respuesta = JOptionPane.showInputDialog(null, "¿Trabajó horas extras este mes? (si/no)");
            int horasExtras = 0;

            if (respuesta.equalsIgnoreCase("si")) {
                horasExtras = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el número de horas extras trabajadas:"));
            }else if(respuesta.equals("no")){
                horasExtras = 0;
            }else{
                JOptionPane.showMessageDialog(null, "Opción inválida. Por favor ingrese 'si' o 'no'");
                return;
            }

            double bruto = emp.calcularSueldoBruto(horasExtras);
            double salud = emp.calcularSalud(bruto);
            double pension = emp.calcularPension(bruto);
            double neto = emp.calcularNeto(horasExtras);

            JOptionPane.showMessageDialog(null, "--- Resumen de pago para " + emp.getCargo() + " --- \n Sueldo base: $" + emp.getSueldoBase() + "\n Horas extras: " + horasExtras + "\n Sueldo bruto: $" + bruto + "\n Descuento por salud: $" + salud + "\n Descuento por pensión: $" + pension + "\n Sueldo neto: $" + neto);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, intente de nuevo.");
        }
    }

    static boolean esNombreValido(String nombre) {
        return nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+");
    }  

    static boolean cedulaExiste(int ID) {
    for (Usuario u : usuarios) {
        if (u.getID() == ID) {   
            return true;
        }
    }
    return false;
}
    static Usuario buscarUsuario(String Nombre, int ID, int Contraseña) {
    for (Usuario u : usuarios) {
        if (u.getNombre().equalsIgnoreCase(Nombre) && u.getID() == ID && u.getContraseña() == Contraseña) {
            return u;
        }
    }
    return null;
    }
    
}
