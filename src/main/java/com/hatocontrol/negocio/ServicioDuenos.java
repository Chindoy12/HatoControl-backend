package com.hatocontrol.negocio;

import com.hatocontrol.accesodatos.IRepositorioDuenos;
import com.hatocontrol.accesodatos.IRepositorioFincas;
import com.hatocontrol.modelo.Dueno;
import com.hatocontrol.negocio.excepciones.ReglaNegocioException;
import com.hatocontrol.presentacion.dto.DuenoRequest;
import com.hatocontrol.presentacion.dto.DuenoResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServicioDuenos {

    static final int LARGO_MAXIMO = 100;

    private final IRepositorioDuenos duenos;
    private final IRepositorioFincas fincas;

    public ServicioDuenos(IRepositorioDuenos duenos, IRepositorioFincas fincas) {
        this.duenos = duenos;
        this.fincas = fincas;
    }

    @Transactional(readOnly = true)
    public List<DuenoResponse> listarDuenos(Long fincaId) {
        return duenos.listar(fincaId).stream()
                .map(d -> new DuenoResponse(d.getNombre(), duenos.contarAnimales(d.getId())))
                .toList();
    }

    public DuenoResponse registrarDueno(Long fincaId, DuenoRequest solicitud) {
        String nombre = normalizarNombre(solicitud.nombre());
        duenos.buscarPorNombre(fincaId, nombre).ifPresent(existente -> {
            throw new ReglaNegocioException(existente.getNombre() + " ya está registrado como dueño en la finca.");
        });
        return new DuenoResponse(crear(fincaId, nombre).getNombre(), 0);
    }

    // Un nombre vacío significa que el animal es del ganadero; un nombre nuevo crea el dueño.
    Dueno obtenerOCrear(Long fincaId, String nombre) {
        String limpio = normalizarNombre(nombre);
        if (limpio.isEmpty()) {
            return null;
        }
        return duenos.buscarPorNombre(fincaId, limpio).orElseGet(() -> crear(fincaId, limpio));
    }

    private Dueno crear(Long fincaId, String nombre) {
        if (nombre.isEmpty()) {
            throw new ReglaNegocioException("Escribe el nombre del dueño.");
        }
        if (nombre.length() > LARGO_MAXIMO) {
            throw new ReglaNegocioException("El nombre del dueño puede tener hasta " + LARGO_MAXIMO + " caracteres.");
        }
        Dueno dueno = new Dueno();
        dueno.setFinca(fincas.buscarPorId(fincaId).orElseThrow());
        dueno.setNombre(nombre);
        duenos.guardar(dueno);
        return dueno;
    }

    static String normalizarNombre(String nombre) {
        return nombre == null ? "" : nombre.trim().replaceAll("\\s+", " ");
    }
}
