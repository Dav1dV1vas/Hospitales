package ec.edu.espoch.hospitales.Model.Implementacion;

public class Cuentas {
    
    protected float Saldo;
    protected int Consignaciones = 0;
    protected int Retiro = 0;
    protected float TasaAnual;
    protected float ComisionMensual = 0;
    
    public boolean Consignar(float cantidad) {

        return true;
    }
    public boolean Retirar(float cantidad) {

        return true;
    }
    public void CalcularInteres() {

    }
    public void InteresMensual() {

        
    }
    public void Imprimir() {

    }
}
