package com.hatocontrol.presentacion;

import com.hatocontrol.negocio.ServicioDuenos;
import com.hatocontrol.presentacion.dto.DuenoRequest;
import com.hatocontrol.presentacion.dto.DuenoResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/duenos")
public class ControladorDuenos {

    private final ServicioDuenos servicioDuenos;
    private final FiltroAutenticacion filtro;

    public ControladorDuenos(ServicioDuenos servicioDuenos, FiltroAutenticacion filtro) {
        this.servicioDuenos = servicioDuenos;
        this.filtro = filtro;
    }

    @GetMapping
    public List<DuenoResponse> listarDuenos(HttpServletRequest peticion) {
        return servicioDuenos.listarDuenos(filtro.obtenerFinca(peticion));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DuenoResponse registrarDueno(@Valid @RequestBody DuenoRequest solicitud, HttpServletRequest peticion) {
        return servicioDuenos.registrarDueno(filtro.obtenerFinca(peticion), solicitud);
    }
}
