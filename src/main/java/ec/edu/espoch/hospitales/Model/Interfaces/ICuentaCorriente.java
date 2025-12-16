package ec.edu.espoch.hospitales.Model.Interfaces;

public interface ICuentaCorriente {
    public boolean Consignar (float cantidad);
    public boolean Retirar (float cantidad);
    public void ExtractoMensual();
    public void imprimir();   
}
