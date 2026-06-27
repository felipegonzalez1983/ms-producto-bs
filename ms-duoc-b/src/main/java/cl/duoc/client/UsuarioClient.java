package cl.duoc.ms_duoc_b.client;
import cl.duoc.ms_duoc_b.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@FeignClient(name = "ms-duoc-c", url = "${ms-duoc-c.url}")
public interface UsuarioClient {
    @GetMapping("/usuarios")
    List<UsuarioDTO> obtenerUsuarios();
    @PostMapping("/usuarios")
    UsuarioDTO crearUsuario(@RequestBody UsuarioDTO usuarioDTO);
}