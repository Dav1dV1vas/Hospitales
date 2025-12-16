package ec.edu.espoch.hospitales.Model.Implementacion;

import ec.edu.espoch.hospitales.Model.Interfaces.ICuentaCorriente;

public class CuentasCorrientes implements ICuentaCorriente {
    
    @Override
    public boolean Consignar(float cantidad) {

        return false;
    }

    @Override
    public boolean Retirar(float cantidad) {
        
        return false;
    }

    public void ExtratoMensual() {

    }
    public void Imprimir() {

    }

       
}
