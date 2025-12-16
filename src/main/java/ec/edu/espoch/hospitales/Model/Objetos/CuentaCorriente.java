package ec.edu.espoch.hospitales.Model.Objetos;

public class CuentaCorriente extends Cuenta {

    protected float Sobregiro = 0;

    public CuentaCorriente(float Saldo, float tasa) {
        super(Saldo, tasa);
    }

    @Override
    public boolean Consignar(float cantidad) {
        if (cantidad <= 0) return false;

        if (Sobregiro > 0) {
            if (cantidad >= Sobregiro) {
                cantidad -= Sobregiro;
                Sobregiro = 0;
            } else {
                Sobregiro -= cantidad;
                return true;
            }
        }

        return super.Consignar(cantidad);
    }

    @Override
    public boolean Retirar(float cantidad) {
        if (cantidad <= 0) return false;

        if (cantidad <= Saldo) {
            return super.Retirar(cantidad);
        }

        float faltante = cantidad - Saldo;

        Saldo = 0;
        Sobregiro += faltante;
        Retiro++;

        return true;
    }

    public void ExtratoMensual() {

        super.InteresMensual();
    }

    @Override
    public void Imprimir() {
        super.Imprimir();
        System.out.println("Sobregiro: " + Sobregiro);
    }

    public float getSobregiro() {
        return Sobregiro;
    }

    public void setSobregiro(float Sobregiro) {
        this.Sobregiro = Sobregiro;
    }
    
    
}