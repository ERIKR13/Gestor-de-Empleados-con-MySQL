/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.modelo;

/**
 *
 * @author jacki
 */
public class Empleado {

    private int id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private int departamentoId; 
    private double salario;
    private String numeroCuenta;

    public Empleado(String nombre, String apellidoPaterno, String apellidoMaterno,
                    int departamentoId, double salario, String numeroCuenta) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.departamentoId = departamentoId;
        this.salario = salario;
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombre() { return nombre; }
    public String getApellidoPaterno() { return apellidoPaterno; }
    public String getApellidoMaterno() { return apellidoMaterno; }
    public int getDepartamentoId() { return departamentoId; }
    public double getSalario() { return salario; }
    public String getNumeroCuenta() { return numeroCuenta; }
}