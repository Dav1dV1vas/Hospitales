package ec.edu.espoch.hospitales.Model.Objetos;

public class Cuenta {
    protected float Saldo;
    protected int Consignaciones = 0;
    protected int Retiro = 0;
    protected float TasaAnual;
    protected float ComisionMensual = 0;

    public Cuenta(float Saldo, float TasaAnual) {
        this.Saldo = Saldo;
        this.TasaAnual = TasaAnual;
    }

    public boolean Consignar(float cantidad) {
        if (cantidad <= 0) return false;

        Saldo += cantidad;
        Consignaciones++;
        return true;
    }
    public boolean Retirar(float cantidad) {
        if (cantidad <= 0 || cantidad > Saldo) {
            return false;
        }
        Saldo -= cantidad;
        Retiro++;
        return true;
    }

    public void CalcularInteres() {
        float tasaMensual = (TasaAnual / 12f) / 100f;
        float interes = Saldo * tasaMensual;
        Saldo += interes;
    }

    public void InteresMensual() {
        Saldo -= ComisionMensual;
        if (Saldo < 0) Saldo = 0;
        CalcularInteres();
    }

    public void Imprimir() {
        System.out.println("Saldo: " + Saldo);
        System.out.println("Numero de consignaciones: " + Consignaciones);
        System.out.println("Numero de retiros: " + Retiro);
        System.out.println("Tasa anual: " + TasaAnual);
        System.out.println("Comision mensual: " + ComisionMensual);
    }
}
