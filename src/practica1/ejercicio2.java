package practica1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio2 {
    static catalogo catalogo;
    static int tam;

    public static String mostrarmenu(String[] opciones) { 
        String cadena ="";
        for (String info:opciones)
            cadena = cadena + info + "\n";
        cadena = cadena + "Que opcion deseas";
        return cadena;
    }

    public static String dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        return lectura.readLine();
    }

    public static String desplegarMenu(String Titulo1, String[] menu) throws IOException {
        System.out.println(Titulo1 + "\n");
        return dialogo(mostrarmenu(menu));
    }

    public static void main(String[] args) throws IOException {
        CrearCatalogo();
        String opcion = "";
        String membrete = "Sistema de Catalogo de Insumo";
     
        String[] datosmenu = {"1.-Altas", "2.-Bajas (Eliminar)", "3.-Listado", "4.-Modificar", "6.-Salida"};
        
        do {
            opcion = desplegarMenu(membrete + "\n Menu Principal", datosmenu).trim();
            switch (opcion) {
                case "1": Altas(); break;
         
                case "2": BajasConceptos(); break; 
                case "3": Listado(); break;
                case "4": Modificar(); break;
                case "6": System.out.println("Elegiste salida"); break;
                default: System.out.println("Esta opcion no existe"); break;
            }
        } while ((opcion.compareTo("6") != 0) && (!opcion.isEmpty()));
        System.out.println("Hasta Pronto");
        System.exit(0);
    }

    public static boolean existe(String codigo) {
        boolean enc = false;
        if (BuscarConcepto(codigo) != null) {
            enc = true;
        }
        return enc;
    }

    public static concepto BuscarConcepto(String codigo) {
        concepto nodo = null;

        for (int pos = 0; pos <= catalogo.posmateriales; pos++) {
            if (catalogo.materiales[pos].codigo.compareTo(codigo) == 0)
                nodo = catalogo.materiales[pos];
        }

        for (int pos = 0; pos <= catalogo.posmanodeobra; pos++) {
            if (catalogo.manodeobra[pos].codigo.compareTo(codigo) == 0)
                nodo = catalogo.manodeobra[pos];
        }

        for (int pos = 0; pos <= catalogo.posmaquinariayequipo; pos++) {
            if (catalogo.maquinariayequipo[pos].codigo.compareTo(codigo) == 0)
                nodo = catalogo.maquinariayequipo[pos];
        }

        for (int pos = 0; pos <= catalogo.posservicios; pos++) {
            if (catalogo.servicios[pos].codigo.compareTo(codigo) == 0)
                nodo = catalogo.servicios[pos];
        }
        return nodo;
    }

    public static void BajasConceptos() throws IOException {
        concepto nodo;
        String codigo, opcion;
        codigo = dialogo("Introduce el codigo del Concepto ");
        
        if (existe(codigo)) {
            nodo = BuscarConcepto(codigo);
            opcion = dialogo("Deseas eliminar a " + nodo.insumo + " [Y/N]").toUpperCase().trim();
            if (opcion.compareTo("Y") == 0) {
                RemoverConceptos(nodo);
            }
        } else {
            System.out.println("el codigo no existe no se puede eliminar");
        }
    }


    public static void RemoverConceptos(concepto nodo) {
        if (nodo == null) return;
        

        if (buscarYBorrar(catalogo.materiales, nodo, 1)) return;
        if (buscarYBorrar(catalogo.manodeobra, nodo, 2)) return;
        if (buscarYBorrar(catalogo.maquinariayequipo, nodo, 3)) return;
        buscarYBorrar(catalogo.servicios, nodo, 4);
    }

    private static boolean buscarYBorrar(concepto[] arreglo, concepto nodo, int tipo) {
        int limite = (tipo == 1) ? catalogo.posmateriales : (tipo == 2) ? catalogo.posmanodeobra : (tipo == 3) ? catalogo.posmaquinariayequipo : catalogo.posservicios;
        
        for (int i = 0; i <= limite; i++) {
            if (arreglo[i] == nodo) {
                for (int j = i; j < limite; j++) {
                    arreglo[j] = arreglo[j + 1];
                }
                if (tipo == 1) catalogo.posmateriales--;
                else if (tipo == 2) catalogo.posmanodeobra--;
                else if (tipo == 3) catalogo.posmaquinariayequipo--;
                else catalogo.posservicios--;
                System.out.println("Registro eliminado correctamente.");
                return true;
            }
        }
        return false;
    }


    public static void Modificar() throws IOException {
        String codigo = dialogo("Introduce el codigo del Concepto a modificar");
        if (existe(codigo)) {
            concepto nodo = BuscarConcepto(codigo);
            System.out.println("Concepto: " + nodo.insumo + " | Descripcion: " + nodo.descripcion);
            String confirm = dialogo("¿Desea modificarlo? [S/N]").toUpperCase().trim();
            if (confirm.equals("S")) {
                nodo.descripcion = dialogo("Pregunta la descripción y lo actualiza (Introduce nueva descripcion)");
                System.out.println("Actualización realizada.");
            }
        } else {
            System.out.println("El codigo no existe.");
        }
    }


    public static void Altas() throws IOException {
        String opcion="";
        String[] datosmenu={"1.-Materiales ","2.-Mano de Obra ","3.-Maquinaria y Equipo ","4.-Servicios ","6.-Salida"};
        do {
            opcion=desplegarMenu("\n Menu de Altas ",datosmenu).trim();
            switch (opcion) {
                case "1": AltasConceptos(1," Materiales"); break;
                case "2": AltasConceptos(2," Mano de Obra"); break;
                case "3": AltasConceptos(3," Maquinaria y Equipo"); break;
                case "4": AltasConceptos(4," Servicios"); break;
            }
        } while (!opcion.equals("6") && !opcion.isEmpty());
    }

    public static void AltasConceptos(int segmento, String ssegmento) throws IOException {
        concepto nodo = new concepto();
        System.out.println(" Segmento " + ssegmento);
        nodo.codigo = dialogo("Introduce el codigo ");
        if (!existe(nodo.codigo)) {
            nodo.insumo = dialogo("Nombre ");
            nodo.descripcion = dialogo("Descripcion ");
            nodo.unidadmedida = dialogo("Unidad ");
            insertarinsumo(segmento, nodo);
        } else System.out.println("Este codigo ya existe!");
    }

    public static void Listado() throws IOException {
        String[] menuL = {"1.-Materiales", "2.-Mano de Obra", "3.-Maquinaria", "4.-Servicios", "5.-Todos", "6.-Salir"};
        String opcion = desplegarMenu("\n Menu de Listado", menuL).trim();
        if (!opcion.equals("6")) {
            System.out.println(MostrarCatalogo(Integer.parseInt(opcion)));
        }
    }

    public static void CrearCatalogo() {
        tam = 5;
        catalogo = new catalogo();
        catalogo.manodeobra = new concepto[tam];
        catalogo.maquinariayequipo = new concepto[tam];
        catalogo.materiales = new concepto[tam];
        catalogo.servicios = new concepto[tam];
        catalogo.posmanodeobra = catalogo.posmaquinariayequipo = catalogo.posmateriales = catalogo.posservicios = -1;
    }

    public static void insertarinsumo(int segmento, concepto nodo) {
        if (segmento == 1 && catalogo.posmateriales < tam - 1) catalogo.materiales[++catalogo.posmateriales] = nodo;
        else if (segmento == 2 && catalogo.posmanodeobra < tam - 1) catalogo.manodeobra[++catalogo.posmanodeobra] = nodo;
        else if (segmento == 3 && catalogo.posmaquinariayequipo < tam - 1) catalogo.maquinariayequipo[++catalogo.posmaquinariayequipo] = nodo;
        else if (segmento == 4 && catalogo.posservicios < tam - 1) catalogo.servicios[++catalogo.posservicios] = nodo;
        else System.out.println("Catalogo lleno!");
    }

    public static String MostrarCatalogo(int segmento) {
        String res = "\n--- REPORTE DE CATALOGO ---\n";
        if (segmento == 1 || segmento == 5) {
            res += "MATERIALES:\n";
            for (int i = 0; i <= catalogo.posmateriales; i++) res += " - " + catalogo.materiales[i].codigo + ": " + catalogo.materiales[i].insumo + " (" + catalogo.materiales[i].descripcion + ")\n";
        }
        if (segmento == 2 || segmento == 5) {
            res += "MANO DE OBRA:\n";
            for (int i = 0; i <= catalogo.posmanodeobra; i++) res += " - " + catalogo.manodeobra[i].codigo + ": " + catalogo.manodeobra[i].insumo + "\n";
        }
        if (segmento == 3 || segmento == 5) {
            res += "MAQUINARIA:\n";
            for (int i = 0; i <= catalogo.posmaquinariayequipo; i++) res += " - " + catalogo.maquinariayequipo[i].codigo + ": " + catalogo.maquinariayequipo[i].insumo + "\n";
        }
        if (segmento == 4 || segmento == 5) {
            res += "SERVICIOS:\n";
            for (int i = 0; i <= catalogo.posservicios; i++) res += " - " + catalogo.servicios[i].codigo + ": " + catalogo.servicios[i].insumo + "\n";
        }
        return res;
    }
}