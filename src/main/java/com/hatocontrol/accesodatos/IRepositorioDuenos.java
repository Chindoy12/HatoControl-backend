package com.hatocontrol.accesodatos;

import com.hatocontrol.modelo.Dueno;
import java.util.List;
import java.util.Optional;

public interface IRepositorioDuenos {

    void guardar(Dueno dueno);

    Optional<Dueno> buscarPorNombre(Long fincaId, String nombre);

    List<Dueno> listar(Long fincaId);

    long contarAnimales(Long duenoId);
}
