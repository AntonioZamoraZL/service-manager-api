import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/system-services")
@CrossOrigin(origins = "http://localhost:4200") 
public class ServiceManagementController {

    private final SystemProcessService systemProcessService;

    public ServiceManagementController(SystemProcessService systemProcessService) {
        this.systemProcessService = systemProcessService;
    }

    @PostMapping("/stop/{serviceName}")
    public ResponseEntity<String> stopService(@PathVariable String serviceName) {
        boolean success = systemProcessService.stopServiceSafe(serviceName);
        
        if (success) {
            return ResponseEntity.ok("Servicio " + serviceName + " detenido correctamente.");
        } else {
            return ResponseEntity.badRequest().body("No se pudo detener el servicio o no está permitido.");
        }
    }
}