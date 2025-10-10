import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

import java.io.FileReader;
import java.io.Reader;
import java.util.List;


public class RegistradorDispositivos {

    public static void main(String[] args) {
        // Nombre del archivo JSON que vamos a leer.
        String nombreArchivo = "app.json";
        Gson gson = new Gson();

        System.out.println("Iniciando el registro de dispositivos desde " + nombreArchivo + "...");

        try (Reader reader = new FileReader(nombreArchivo)) {
            
            // Usamos Gson para convertir el JSON del archivo a nuestros objetos Java.
            Registro registro = gson.fromJson(reader, Registro.class);

            if (registro != null && registro.getRegistroDispositivos() != null) {
                // Si la lectura fue exitosa, recorremos la lista de dispositivos.
                for (Dispositivo dispositivo : registro.getRegistroDispositivos()) {
                    // "Registrar" aquí significa procesar o mostrar el dispositivo.
                    System.out.println("-> Dispositivo Registrado: " + dispositivo.toString());
                }
                System.out.println("\n✅ Proceso completado. Se registraron " + registro.getRegistroDispositivos().size() + " dispositivos.");
            } else {
                System.out.println("❌ El archivo JSON está vacío o no tiene el formato esperado.");
            }

        } catch (Exception e) {
            System.err.println("Ha ocurrido un error al leer o procesar el archivo JSON.");
            e.printStackTrace();
        }
    }
}


class Registro {
    // La anotación @SerializedName asegura que se mapee correctamente
    // desde la clave "registroDispositivos" en el JSON.
    @SerializedName("registroDispositivos")
    private List<Dispositivo> registroDispositivos;

    public List<Dispositivo> getRegistroDispositivos() {
        return registroDispositivos;
    }

    public void setRegistroDispositivos(List<Dispositivo> registroDispositivos) {
        this.registroDispositivos = registroDispositivos;
    }
}

Dispositivo {
    private int id;
    private String ip;
    private String mac;
    
    // Usamos @SerializedName porque el nombre de la variable "lvl" en Java 
    // por convención debería empezar con minúscula, pero en el JSON es "Lvl".
    @SerializedName("Lvl")
    private String lvl;

    // Getters y Setters para acceder a los atributos
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }

    public String getMac() { return mac; }
    public void setMac(String mac) { this.mac = mac; }

    public String getLvl() { return lvl; }
    public void setLvl(String lvl) { this.lvl = lvl; }

    
    @Override
    public String toString() {
        return String.format("ID=%d, IP=%s, MAC=%s, Lvl='%s'", id, ip, mac, lvl);
    }
}