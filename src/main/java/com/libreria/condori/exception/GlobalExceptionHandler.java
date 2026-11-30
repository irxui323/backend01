package com.libreria.condori.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import com.libreria.condori.dto.ApiError;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ParametroInvalidoException.class)
    public ResponseEntity<Object> parametro(ParametroInvalidoException ex, WebRequest request) {
        return respuesta(400, ex.getMessage(), null, HttpHeaders.EMPTY, request);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Object> noEncontrado(RecursoNoEncontradoException ex, WebRequest request) {
        return respuesta(404, ex.getMessage(), null, HttpHeaders.EMPTY, request);
    }
    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<Object> conflicto(ReglaNegocioException ex, WebRequest request) {
        return respuesta(409, ex.getMessage(), null, HttpHeaders.EMPTY, request);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> integridad(DataIntegrityViolationException ex, WebRequest request) {
        // También cubre carreras contra la restricción UNIQUE de Oracle.
        return respuesta(409, "Los datos incumplen una restricción de la base de datos", null, HttpHeaders.EMPTY, request);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> inesperado(Exception ex, WebRequest request) {
        LOG.error("Error no controlado en {}", ruta(request), ex);
        return respuesta(500, "Ocurrió un error interno. Inténtalo más tarde", null, HttpHeaders.EMPTY, request);
    }
    // Unifica también errores que produce Spring: JSON, tipos, rutas, verbos, etc.
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
                                                             HttpStatusCode status, WebRequest request) {
        String mensaje = "La petición no es válida";
        Map<String, String> campos = null;
        if (ex instanceof MethodArgumentNotValidException validacion) {
            mensaje = "Revisa los campos del formulario";
            campos = new LinkedHashMap<>();
            for (var error : validacion.getBindingResult().getFieldErrors())
                campos.putIfAbsent(error.getField(), error.getDefaultMessage());
        } else if (ex instanceof HttpMessageNotReadableException) {
            mensaje = "JSON inválido: revisa los campos y sus tipos de datos";
        } else if (ex instanceof MethodArgumentTypeMismatchException) {
            mensaje = "El parámetro debe tener un valor numérico válido";
        } else if (status.value() == 404) {
            mensaje = "Recurso no encontrado";
        } else if (status.value() >= 500) {
            mensaje = "Ocurrió un error interno. Inténtalo más tarde";
            LOG.error("Error interno en {}", ruta(request), ex);
        }
        return respuesta(status.value(), mensaje, campos, headers, request);
    }
    private ResponseEntity<Object> respuesta(int status, String mensaje, Map<String, String> campos,
                                             HttpHeaders headers, WebRequest request) {
        if (status >= 400 && status < 500) LOG.warn("HTTP {} {}: {}", status, ruta(request), mensaje);
        return ResponseEntity.status(status).headers(headers)
                .body(new ApiError(LocalDateTime.now(), status, mensaje, ruta(request), campos));
    }
    private String ruta(WebRequest request) {
        return ((ServletWebRequest) request).getRequest().getRequestURI();
    }

}
