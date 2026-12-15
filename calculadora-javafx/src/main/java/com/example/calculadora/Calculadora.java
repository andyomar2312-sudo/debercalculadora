package com.example.calculadora;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Lógica de la calculadora, independiente de la interfaz gráfica.
 * Usa BigDecimal para evitar errores de precisión (0.1 + 0.2 = 0.3).
 */
public class Calculadora {

    private static final int MAX_DIGITOS = 15;
    private static final MathContext PRECISION = new MathContext(12);

    private String entrada = "0";
    private String expresion = "";
    private BigDecimal acumulado;
    private char operador = 0;
    private boolean nuevaEntrada = false;
    private boolean error = false;

    public String getDisplay()   { return entrada; }
    public String getExpresion() { return expresion; }

    public void digito(char d) {
        if (error) limpiar();
        if (operador == 0 && nuevaEntrada) expresion = "";
        if (nuevaEntrada || entrada.equals("0")) {
            entrada = String.valueOf(d);
        } else if (cantidadDigitos() < MAX_DIGITOS) {
            entrada += d;
        }
        nuevaEntrada = false;
    }

    public void punto() {
        if (error) limpiar();
        if (nuevaEntrada) {
            if (operador == 0) expresion = "";
            entrada = "0.";
            nuevaEntrada = false;
        } else if (!entrada.contains(".")) {
            entrada += ".";
        }
    }

    public void operador(char op) {
        if (error) return;
        if (operador != 0 && nuevaEntrada) {          // cambiar de operador
            operador = op;
            expresion = formato(acumulado) + " " + op;
            return;
        }
        BigDecimal actual = new BigDecimal(entrada);
        if (operador != 0) {                           // encadenar: 2 + 3 + ...
            BigDecimal r = aplicar(acumulado, actual, operador);
            if (r == null) return;
            acumulado = r;
        } else {
            acumulado = actual;
        }
        operador = op;
        entrada = formato(acumulado);
        expresion = entrada + " " + op;
        nuevaEntrada = true;
    }

    public void igual() {
        if (error || operador == 0) return;
        BigDecimal b = new BigDecimal(entrada);
        BigDecimal r = aplicar(acumulado, b, operador);
        if (r == null) return;
        expresion = formato(acumulado) + " " + operador + " " + formato(b) + " =";
        entrada = formato(r);
        acumulado = null;
        operador = 0;
        nuevaEntrada = true;
    }

    public void limpiar() {
        entrada = "0";
        expresion = "";
        acumulado = null;
        operador = 0;
        nuevaEntrada = false;
        error = false;
    }

    public void borrar() {
        if (error) { limpiar(); return; }
        if (nuevaEntrada) return;
        entrada = entrada.substring(0, entrada.length() - 1);
        if (entrada.isEmpty() || entrada.equals("-")) entrada = "0";
    }

    public void negar() {
        if (error || entrada.equals("0")) return;
        entrada = entrada.startsWith("-") ? entrada.substring(1) : "-" + entrada;
        if (operador != 0) nuevaEntrada = false;
    }

    public void porcentaje() {
        if (error) return;
        entrada = formato(new BigDecimal(entrada).movePointLeft(2));
        if (operador != 0) nuevaEntrada = false;
    }


    private BigDecimal aplicar(BigDecimal a, BigDecimal b, char op) {
        switch (op) {
            case '+': return a.add(b);
            case '−': return a.subtract(b);
            case '×': return a.multiply(b);
            case '÷':
                if (b.signum() == 0) {
                    error = true;
                    entrada = "Error";
                    expresion = "No se puede dividir entre 0";
                    acumulado = null;
                    operador = 0;
                    return null;
                }
                return a.divide(b, new MathContext(15));
            default: return b;
        }
    }

    private int cantidadDigitos() {
        return entrada.replace("-", "").replace(".", "").length();
    }

    private static String formato(BigDecimal v) {
        return v.round(PRECISION).stripTrailingZeros().toPlainString();
    }
}
