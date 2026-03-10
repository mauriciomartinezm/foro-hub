package com.alura.foro_hub.service;

import com.alura.foro_hub.domain.topico.DatosActualizarTopico;
import com.alura.foro_hub.domain.topico.DatosRegistroTopico;
import com.alura.foro_hub.domain.topico.Topico;
import com.alura.foro_hub.domain.usuario.Usuario;
import com.alura.foro_hub.infra.exception.ReglaDeNegocioException;
import com.alura.foro_hub.repository.TopicoRepository;
import com.alura.foro_hub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Topico crear(DatosRegistroTopico datos) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new ReglaDeNegocioException("Ya existe un topico con el mismo titulo y mensaje");
        }

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new ReglaDeNegocioException("Autor no encontrado"));

        Topico topico = new Topico(datos.titulo(), datos.mensaje(), datos.curso(), autor);
        return topicoRepository.save(topico);
    }

    public List<Topico> listar() {
        return topicoRepository.findAll();
    }

    public Topico obtenerPorId(Long id) {
        return topicoRepository.findById(id)
                .orElseThrow(() -> new ReglaDeNegocioException("Topico no encontrado"));
    }

    @Transactional
    public Topico actualizar(Long id, DatosActualizarTopico datos) {
        Topico topico = obtenerPorId(id);

        String titulo = datos.titulo() == null ? topico.getTitulo() : datos.titulo();
        String mensaje = datos.mensaje() == null ? topico.getMensaje() : datos.mensaje();

        if (!titulo.equals(topico.getTitulo()) || !mensaje.equals(topico.getMensaje())) {
            if (topicoRepository.existsByTituloAndMensaje(titulo, mensaje)) {
                throw new ReglaDeNegocioException("Ya existe un topico con el mismo titulo y mensaje");
            }
        }

        topico.actualizarDatos(datos.titulo(), datos.mensaje(), datos.curso(), datos.status());
        return topico;
    }

    @Transactional
    public void eliminar(Long id) {
        Topico topico = obtenerPorId(id);
        topicoRepository.delete(topico);
    }
}
