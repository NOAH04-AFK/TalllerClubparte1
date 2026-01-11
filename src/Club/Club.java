package Club;

import java.util.ArrayList;
import Club.Socio.Tipo;


public class Club {

    public final static int MAXIMO_VIP = 3;

    private ArrayList<Socio> socio;

    public Club(){
        socio = new ArrayList<>();
    }

    public ArrayList<Socio> darSocios(){
        return socio;
    }

    public void afiliarSocio(String cedula, String nombre, Tipo tipoSubscripcion) throws Exception{
        Socio s = buscarSicio (cedula);
        if (tipoSubscripcion == Tipo.VIP && contarSociosVip() >= MAXIMO_VIP){
            throw new Exception("No puede afiliar mas de 3 socio VIP");
        }

        if (s == null){
            Socio nuevoSocio = new Socio(cedula, nombre, tipoSubscripcion);
            socio.add(nuevoSocio);
        } else {
            throw new Exception("Ya existe un socio con esta cedula");
        }
    }


    public Socio buscarSicio(String cedula){
        Socio elSocio = null;

        boolean asomo = false;
        int numeroSocios = socio.size();
        for (int i = 0 ; i < numeroSocios && !asomo; i++ ){
            Socio s = socio.get(i);
            if (s.darCedula() == cedula){
                elSocio = s;
                asomo = true;
            }
        }
        return elSocio;
    }


    public int contarSociosVip(){
        int contador = 0;
        for (Socio s : socio){
            if (s.darTipo() == Tipo.VIP){
                contador++;
            }
        }
        return contador;
    }

    public ArrayList<String> darAutorizadosSocio(String cedula){
        Socio s = buscarSicio(cedula);
        ArrayList<String> autorizados = new ArrayList<>();
        autorizados.add(s.darNombre());
        autorizados.addAll(s.darAutorizados());
        return autorizados;
    }


    public void agregarAutorizadoSocio(String cedula, String nombre) throws Exception {
        Socio s = buscarSicio(cedula);
        s.agregarAutorizado(nombre);
    }

    public void eliminarAutorizadoSocio(String cedula, String nombre) throws Exception {
        Socio s = buscarSicio(cedula);
        s.eliminarAutorizado(nombre);
    }

    public void registrarConsumo(String cedula, String nombre, String concepto, double valor) throws Exception{
        Socio s = buscarSicio(cedula);
        s.registrarConsumo(nombre, concepto, valor);
    }

    public ArrayList<Factura> darFacturasSocio(String cedula){
        return buscarSicio(cedula).darFacturas();
    }

    public void pagarFacturaSocio(String cedula, int IdFactura) throws Exception{
        buscarSicio(cedula).pagarFactura(IdFactura);
    }

    public void aumentarFondosSocio(String cedula, double monto) throws Exception{
        buscarSicio(cedula).aumentarFondos(monto);
    }


}
