package ejercicio;

import javax.swing.JOptionPane;

public class Main {
	   private static boolean esFechaValida(int diaSldPrs, int mesSldPrs, int anioSldPrs, int diaVltPrs, int mesVltPrs, int anioVltPrs) {
	        if (anioVltPrs < anioSldPrs) return false;
	        if (anioVltPrs > anioSldPrs) return true;
	        
	        if (mesVltPrs < mesSldPrs) return false;
	        if (mesVltPrs > mesSldPrs) return true;
	        
	        return diaVltPrs >= diaSldPrs;
	    }
    public static void main(String[] args) {
        boolean continuar = true;
       
        String origen;
        String destino;
        
        String diaSld;
        String mesSld;
        String anioSld;
        
        String diaVlt;
        String mesVlt;
        String anioVlt;
        
        int diaSalidaPrs;
        int mesSalidaPrs;
        int anioSalidaPrs;

        int diaVueltaPrs;
        int mesVueltaPrs;
        int anioVueltaPrs;
        
        while (continuar) {

            origen = JOptionPane.showInputDialog("Ingrese el origen del vuelo:");
            if (origen == null)
            break;
            destino = JOptionPane.showInputDialog("Ingrese el destino del vuelo:");
            if (destino == null)
            break;
            diaSld = JOptionPane.showInputDialog("Día de salida (1-31):");
            if (diaSld == null) break;
            diaSalidaPrs = Integer.parseInt(diaSld);
            mesSld = JOptionPane.showInputDialog("Mes de salida (1-12):");
            if (mesSld == null) break;
            mesSalidaPrs = Integer.parseInt(mesSld);
            anioSld = JOptionPane.showInputDialog("Año de salida:");
            if (anioSld == null) break;
            anioSalidaPrs = Integer.parseInt(anioSld);
            
            
            diaVlt = JOptionPane.showInputDialog("Día de vuelta (1-31):");
            if (diaVlt == null) break;
            diaVueltaPrs = Integer.parseInt(diaVlt);
            mesVlt = JOptionPane.showInputDialog("Mes de vuelta (1-12):");
            if (mesVlt == null) break;
            mesVueltaPrs = Integer.parseInt(mesVlt);
            
            anioVlt = JOptionPane.showInputDialog("Año de vuelta:");
            if (anioVlt == null) break;
            anioVueltaPrs = Integer.parseInt(anioVlt);
            
            if (diaSalidaPrs < 1 || diaSalidaPrs > 31 || mesSalidaPrs < 1 || mesSalidaPrs > 12 ||
                diaVueltaPrs < 1 || diaVueltaPrs > 31 || mesVueltaPrs < 1 || mesVueltaPrs > 12) {
                JOptionPane.showMessageDialog(null, "Error: Fechas inválidas");
                continue;
            }

            if (!esFechaValida(diaSalidaPrs, mesSalidaPrs, anioSalidaPrs, 
                              diaVueltaPrs, mesVueltaPrs, anioVueltaPrs)) {
                JOptionPane.showMessageDialog(null, 
                    "❌ Error: La fecha de vuelta NO puede ser anterior a la fecha de salida\n" +
                    "Salida: " + diaSalidaPrs + "/" + mesSalidaPrs + "/" + anioSalidaPrs + "\n" +
                    "Vuelta: " + diaVueltaPrs + "/" + mesVueltaPrs + "/" + anioVueltaPrs);
                continue;
            }
            
            PasajeAvion pasaje = new PasajeAvion(diaSalidaPrs, mesSalidaPrs, anioSalidaPrs,
            diaVueltaPrs, mesVueltaPrs, anioVueltaPrs,
            origen, destino);
            	
            JOptionPane.showMessageDialog(null, pasaje.getInfo());
            
            int opcion = JOptionPane.showConfirmDialog(null, 
                "¿Desea calcular otro pasaje?", "Continuar", 
                JOptionPane.YES_NO_OPTION);
            
            continuar = (opcion == JOptionPane.YES_OPTION);
        }
        
        JOptionPane.showMessageDialog(null, "¡Gracias por usar nuestro sistema!");
    }
}
