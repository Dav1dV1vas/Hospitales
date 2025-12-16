package ec.edu.espoch.hospitales.Model.Objetos;

public class CuentaAhorros extends Cuenta {

    protected boolean Activa;

    public CuentaAhorros(float Saldo, float Tasa) {
        super(Saldo, Tasa);
        this.Activa = (Saldo >= 10000);
    }

    private void ActualizarEstado() {
        Activa = (Saldo >= 10000);
    }

    @Override
    public boolean Consignar(float cantidad) {
        if (!Activa) return false;

        boolean resp = super.Consignar(cantidad);
        ActualizarEstado();
        return resp;
    }

    @Override
    public boolean Retirar(float cantidad) {
        if (!Activa) return false;

        boolean resp = super.Retirar(cantidad);
        ActualizarEstado();
        return resp;
    }

    public void ExtratoMensual() {
        if (Retiro > 4) {
            int retirosAdicionales = Retiro - 4;
            ComisionMensual += 1000 * retirosAdicionales;
        }

        super.InteresMensual();

        ActualizarEstado();
    }

    @Override
    public void Imprimir() {
        super.Imprimir();
        System.out.println("Cuenta activa: " + Activa);
    }
    
}