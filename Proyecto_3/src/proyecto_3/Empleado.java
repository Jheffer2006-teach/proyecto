/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_3;

/**
 *
 * @author jose
 */
public abstract class Empleado {
    protected String cargo;
    protected double sueldoBase;
    protected double valorHoraExtra;

    public Empleado(String cargo, double sueldoBase, double valorHoraExtra) {
        this.cargo = cargo;
        this.sueldoBase = sueldoBase;
        this.valorHoraExtra = valorHoraExtra;
    }

    public double calcularSueldoBruto(int horasExtras) {
        return sueldoBase + (horasExtras * valorHoraExtra);
    }

    public double calcularSalud(double sueldoBruto) {
        return sueldoBruto * 0.04;
    }

    public double calcularPension(double sueldoBruto) {
        return sueldoBruto * 0.02;
    }

    public double calcularNeto(int horasExtras) {
        double bruto = calcularSueldoBruto(horasExtras);
        return bruto - (calcularSalud(bruto) + calcularPension(bruto));
    }
    
    public String getCargo(){ 
        return cargo; 
    }
    public double getSueldoBase(){ 
        return sueldoBase; 
    }
}

