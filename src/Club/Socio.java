package Club;


import javax.swing.*;
import java.util.ArrayList;

public class Socio {
    public enum Tipo{
        VIP,
        REGULAR
    }


    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;
    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String pCedula, String pNombre, Tipo ptipoSubscripcion) {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = ptipoSubscripcion;
        switch (tipoSubscripcion) {
            case VIP:
                fondos = FONDOS_INICIALES_VIP;
                break;
            case REGULAR:
                fondos = FONDOS_INICIALES_REGULARES;
        }
        facturas = new ArrayList<>();
        autorizados = new ArrayList<>();
    }

    public String darNombre(){
        return nombre;
    }

    public String darCedula(){
        return cedula;
    }

    public double darFondos(){
        return fondos;
    }

    public Tipo darTipo(){
        return tipoSubscripcion;
    }

    public ArrayList<Factura> darFacturas(){
        return facturas;
    }

    public ArrayList<String> darAutorizados(){
        return autorizados;
    }

    private boolean existeAutorizado(String nombreAutorizado){
        boolean encontrado = false;
        for (int i = 0 ; i < autorizados.size() && !encontrado; i++ ){
            String autorizado = autorizados.get(i);
            if (autorizado == nombreAutorizado){
                encontrado = true;
            }
        }
        return encontrado;
    }


    private boolean tieneFacturasAsociadas(String nombreAutorizado){
        boolean tieneFacturas = false;
        for (int i = 0 ; i < autorizados.size() && !tieneFacturas; i++ ){
            Factura factura = facturas.get(i);
            if (factura.darNombre() == nombreAutorizado){
                tieneFacturas = true;
            }
        }
        return tieneFacturas;
    }

    public void aumentarFondos(double monto) throws Exception{
        if (tipoSubscripcion == Tipo.VIP && monto + fondos > MONTO_MAXIMO_VIP) {
            throw new Exception("Con este monto se exederam los fondos maximos de un soscio VIP, Ingrese una cantidada menor");
        } else if (tipoSubscripcion == Tipo.REGULAR && monto + fondos > MONTO_MAXIMO_REGULARES) {
            throw new Exception("Con este monto se exederam los fondos maximos de un soscio REGULAR, Ingrese una cantidada menor");
        } else {
            fondos += monto;
        }
    }

    public void registrarConsumo(String nombre, String Concepto, double valor) throws Exception{
        if (valor > fondos){
            throw new Exception("El socio no posee fondos suficientes para este consumo");
        } else {
            Factura facturaNueva = new Factura(nombre,Concepto,valor);
            facturas.add(facturaNueva);
        }
    }

    public void agregarAutorizado(String nombre) throws Exception{
        if (existeAutorizado(nombre)){
            throw new Exception("No puede agregar a un socio como autorizado");
        }

        if (fondos == 0){
            throw new Exception("El socio no tiene para financiar un nuevo autorizado");
        }

        if (!existeAutorizado(nombre)){
            autorizados.add(nombre);
        } else {
            throw new Exception("El socio ya esta autorizado");
        }
    }

    public void eliminarAutorizado(String nombre) throws Exception{
        boolean encontrado = false;
        int numeroAutorizado = autorizados.size();
        if (tieneFacturasAsociadas(nombre)){
            throw new Exception(nombre + "Tiene una factura sin pagar");
        }
        for (int i = 0 ; i < numeroAutorizado && !encontrado; i++ ){
            String autorizado = autorizados.get(i);
            if (autorizado == nombre){
                encontrado = true;
                autorizados.remove(i);
            }
        }
    }

    public void pagarFactura(int IdFacutura) throws Exception{
        Factura factura = facturas.get(IdFacutura);
        if (factura.darValor() > fondos){
            throw new Exception("No tiene fondos suficientes para pagar esta factura");
        } else {
            fondos -= factura.darValor();
            facturas.remove(IdFacutura);
        }
    }

    public String toString(){
        return cedula + " " + nombre;
    }










}
