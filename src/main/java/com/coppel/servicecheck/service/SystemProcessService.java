import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SystemProcessService {

    private static final Logger logger = LoggerFactory.getLogger(SystemProcessService.class);
    
    // LISTA BLANCA: Solo estos servicios pueden ser afectados
    private final List<String> ALLOWED_SERVICES = List.of("mi-servicio-app", "cola-procesamiento", "reportes-batch");

    public boolean stopServiceSafe(String serviceName) {
        // 1. Validar contra la lista blanca
        if (!ALLOWED_SERVICES.contains(serviceName)) {
            logger.warn("Intento no autorizado de detener el servicio: {}", serviceName);
            return false;
        }

        try {
            // 2. Definir el comando según el sistema operativo
            // EJEMPLO LINUX (usando systemctl)
            ProcessBuilder processBuilder = new ProcessBuilder("sudo", "systemctl", "stop", serviceName);
            
            // EJEMPLO WINDOWS (usando net stop o taskkill, descomenta si aplica)
            // ProcessBuilder processBuilder = new ProcessBuilder("net", "stop", serviceName);
            
            // 3. Ejecutar comando
            Process process = processBuilder.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                logger.info("Servicio {} detenido exitosamente.", serviceName);
                return true;
            } else {
                logger.error("Error al detener el servicio {}. Código de salida: {}", serviceName, exitCode);
                return false;
            }
        } catch (Exception e) {
            logger.error("Excepción al intentar detener el servicio {}: {}", serviceName, e.getMessage());
            return false;
        }
    }
}