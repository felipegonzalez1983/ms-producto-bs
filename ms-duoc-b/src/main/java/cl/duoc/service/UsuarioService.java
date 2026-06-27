package cl.duoc.ms_duoc_b.service;
import cl.duoc.ms_duoc_b.client.UsuarioClient;
import cl.duoc.ms_duoc_b.dto.UsuarioDTO;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UsuarioService {
    private final UsuarioClient usuarioClient;
    public UsuarioService(UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }
    public List<UsuarioDTO> obtenerUsuarios() {
        return usuarioClient.obtenerUsuarios();
    }
    public UsuarioDTO crearUsuario(UsuarioDTO usuarioDTO) {
        // Aqui podria agregarse logica de negocio antes de llamar a ms-duoc-c
        return usuarioClient.crearUsuario(usuarioDTO);
    }
}
