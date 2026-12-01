--
-- PostgreSQL database dump
--

\restrict kMu3CBbFR8quaElwRSqUWxUTj9zJ6VSgSWQueA38OjkOWo3JkgtekzHgrD228Zi

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: pqr_calcular_alertas(); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_calcular_alertas() RETURNS TABLE(proceso character varying, respuesta character varying, diasfaltantes integer)
    LANGUAGE plpgsql
    AS $$
DECLARE
    n_alerta    CHAR(1);
    fechafinal  DATE;
    fechactual  DATE;
    fechainc    DATE;
    festivo     INTEGER;
    listafechas DATE;
BEGIN
    DELETE FROM pqr_alerta_pqr
    WHERE nivel_alerta <> 'T';

    fechactual := current_date;

    FOR proceso, fechafinal IN
        SELECT idproceso, fecha_finalizacion
        FROM pqr_pqr
        WHERE fecha_finalizacion >= fechactual
          AND (estado = 'ET' OR estado = 'NE')
    LOOP
        fechainc := fechactual;
        diasfaltantes := 0;

        WHILE fechainc <= fechafinal LOOP
            IF EXTRACT(DOW FROM fechainc) <> 0
               AND EXTRACT(DOW FROM fechainc) <> 6 THEN

                SELECT COUNT(fecha_festivo)
                INTO festivo
                FROM pqr_festivos
                WHERE fecha_festivo = fechainc;

                IF festivo = 0 THEN
                    diasfaltantes := diasfaltantes + 1;
                END IF;
            END IF;

            fechainc := fechainc + 1;
            respuesta := 'ENTRO';
        END LOOP;

        IF diasfaltantes <= 6 THEN
            n_alerta := 'G';
        ELSIF diasfaltantes > 6 AND diasfaltantes < 10 THEN
            n_alerta := 'M';
        ELSE
            n_alerta := 'L';
        END IF;

        INSERT INTO pqr_alerta_pqr(idproceso, nivel_alerta, dias_faltantes)
        VALUES (proceso, n_alerta, diasfaltantes);

        RETURN NEXT;
    END LOOP;

END;
$$;


ALTER FUNCTION public.pqr_calcular_alertas() OWNER TO marlong;

--
-- Name: pqr_es_festivo(date); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_es_festivo(fechaverifica date) RETURNS TABLE(es integer)
    LANGUAGE plpgsql
    AS $$
DECLARE
    festivo INTEGER;
BEGIN
    SELECT COUNT(fecha_festivo)
    INTO festivo
    FROM pqr_festivos
    WHERE fecha_festivo = fechaverifica;

    IF (EXTRACT(DOW FROM fechaverifica) <> 0
        AND EXTRACT(DOW FROM fechaverifica) <> 6
        AND festivo = 0) THEN
        
        es := 0;
    ELSE
        es := 1;
    END IF;

    RETURN NEXT;
END; 
$$;


ALTER FUNCTION public.pqr_es_festivo(fechaverifica date) OWNER TO marlong;

--
-- Name: pqr_registra_version_respuesta(character varying, integer, integer); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_registra_version_respuesta(pqr_orig character varying, pqr_version_orig integer, numero_solicitud integer) RETURNS TABLE(respuesta character varying)
    LANGUAGE plpgsql
    AS $$
DECLARE
    estado                CHAR(1);
    estadoversion         CHAR(1);
    proceso_asociado      VARCHAR(10);
    version_pqr_asociado  INTEGER;
    nueva_version         INTEGER;
    observacion           TEXT;      -- D_MEMO → TEXT
    obs_version           TEXT;      -- BLOB SUB_TYPE 1 → TEXT
    documento             BYTEA;     -- BLOB → BYTEA
    fechactual            DATE;
    seq_doc               INTEGER;
BEGIN
    -- Obtener datos de la versión original
    SELECT id_version_pqr,
           idproceso,
           estado,
           id_estado_version_pqr,
           idproceso_asociado,
           id_version_pqr_asociado
    INTO pqr_version_orig,
         pqr_orig,
         estado,
         estadoversion,
         proceso_asociado,
         version_pqr_asociado
    FROM pqr_version_pqr
    WHERE id_version_pqr = pqr_version_orig
      AND idproceso = pqr_orig;

    -- Validación principal
    IF proceso_asociado IS NULL
       AND version_pqr_asociado IS NULL
       AND estado = 'A'
       AND estadoversion = 'A' THEN

        -- Obtener observación y documento
        SELECT obs_generales, imagen
        INTO observacion, documento
        FROM actas_unicas
        WHERE num_acta = numero_solicitud;

        -- Nueva versión
        SELECT COUNT(*) + 1
        INTO nueva_version
        FROM pqr_version_pqr
        WHERE idproceso = pqr_orig;

        fechactual := current_date;

        -- Insertar nueva versión
        INSERT INTO pqr_version_pqr(
            id_version_pqr,
            idproceso,
            tipo_soporte_verpqr,
            fecha_registro_verpqr,
            fecha_final_verpqr,
            estado,
            observaciones_verpqr,
            requiere_pruebas_verpqr,
            id_tipo_notificacion,
            idproceso_asociado,
            id_estado_version_pqr,
            id_version_pqr_asociado,
            id_tipo_respuesta
        )
        VALUES(
            nueva_version,
            pqr_orig,
            0,
            fechactual,
            fechactual,
            'A',
            observacion,
            'N',
            NULL,
            pqr_orig,
            'R',
            pqr_version_orig,
            NULL
        );

        -- Insertar documento si existe
        IF documento IS NOT NULL THEN
            SELECT COUNT(*) + 1
            INTO seq_doc
            FROM pqr_comunicain;

            INSERT INTO pqr_comunicain(
                tipo_comunicadoin,
                sequencial_radicadoin,
                id_version_pqr,
                idproceso,
                nombre_ficheroin,
                archivo
            )
            VALUES(
                'I',
                seq_doc,
                nueva_version,
                pqr_orig,
                numero_solicitud::text || '.jpg',
                documento
            );
        END IF;

        -- Actualizar estado de la versión original
        UPDATE pqr_version_pqr
        SET estado = 'I'
        WHERE idproceso = pqr_orig
          AND id_version_pqr = pqr_version_orig;
    END IF;

    respuesta := 'OK';
    RETURN NEXT;
END;
$$;


ALTER FUNCTION public.pqr_registra_version_respuesta(pqr_orig character varying, pqr_version_orig integer, numero_solicitud integer) OWNER TO marlong;

--
-- Name: pqr_sin_respuesta(); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_sin_respuesta() RETURNS TABLE(proceso character varying, respuesta character varying, estado character varying)
    LANGUAGE plpgsql
    AS $$
DECLARE
    fechaactual        DATE;
    fechafinalizacion  DATE;
    idversion          INTEGER;
    idprocesoversion   VARCHAR(10);
BEGIN
    -- Fecha actual
    fechaactual := current_date;

    -- Recorrer PQR vencidas con estado ET
    FOR proceso, estado, fechafinalizacion IN
        SELECT idproceso, estado, fecha_finalizacion
        FROM pqr_pqr
        WHERE fecha_finalizacion < fechaactual
          AND estado = 'ET'
    LOOP
        -- Inactivar todas las versiones asociadas
        FOR idprocesoversion, idversion IN
            SELECT idproceso, id_version_pqr
            FROM pqr_version_pqr
            WHERE idproceso = proceso
        LOOP
            UPDATE pqr_version_pqr
            SET estado = 'I'
            WHERE idproceso = idprocesoversion
              AND id_version_pqr = idversion;
        END LOOP;

        -- Cambiar estado de la PQR
        UPDATE pqr_pqr
        SET estado = 'SR'
        WHERE idproceso = proceso;

        -- Cambiar estado de alerta
        UPDATE pqr_alerta_pqr
        SET nivel_alerta = 'T'
        WHERE idproceso = proceso;

        respuesta := 'OK';

        RETURN NEXT;
    END LOOP;

END;
$$;


ALTER FUNCTION public.pqr_sin_respuesta() OWNER TO marlong;

--
-- Name: pqr_validar_pruebas(); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_validar_pruebas() RETURNS TABLE(proceso character varying, respuesta character varying, estado character varying)
    LANGUAGE plpgsql
    AS $$
DECLARE
    fechaactual        DATE;
    fechafinalizacion  DATE;
    idversion          INTEGER;
    idprocesoversion   VARCHAR(10);
BEGIN
    -- Fecha actual
    fechaactual := current_date;

    -- Recorrer PQR con estado PR
    FOR proceso, estado IN
        SELECT idproceso, estado
        FROM pqr_pqr
        WHERE estado = 'PR'
    LOOP
        -- Inactivar versiones vencidas
        FOR idprocesoversion, idversion, fechafinalizacion IN
            SELECT idproceso, id_version_pqr, fecha_final_verpqr
            FROM pqr_version_pqr
            WHERE idproceso = proceso
              AND estado = 'A'
              AND id_estado_version_pqr = 'P'
              AND fecha_final_verpqr < fechaactual
        LOOP
            UPDATE pqr_version_pqr
            SET estado = 'I'
            WHERE idproceso = idprocesoversion
              AND id_version_pqr = idversion;
        END LOOP;

        -- Cambiar estado de la PQR
        UPDATE pqr_pqr
        SET estado = 'ET'
        WHERE idproceso = proceso;

        respuesta := 'OK';

        RETURN NEXT;
    END LOOP;

END;
$$;


ALTER FUNCTION public.pqr_validar_pruebas() OWNER TO marlong;

--
-- Name: pqr_veri_notifica_publica(); Type: FUNCTION; Schema: public; Owner: marlong
--

CREATE FUNCTION public.pqr_veri_notifica_publica() RETURNS TABLE(idproceso character varying, respuesta character varying)
    LANGUAGE plpgsql
    AS $$
DECLARE
    fechafinalizacion DATE;
    fechaactual       DATE;
    es_festivo        INTEGER;
    dias_calendario   INTEGER;
    dias_contados     INTEGER;
    contador          INTEGER;
    fechainc          DATE;
BEGIN
    -- Fecha actual
    fechaactual := current_date;

    -- Procesos en estado RE y vencidos
    FOR idproceso, fechafinalizacion IN
        SELECT idproceso, fecha_finalizacion
        FROM pqr_pqr
        WHERE estado = 'RE'
          AND fecha_finalizacion <= fechaactual
    LOOP
        -- Diferencia en días calendario
        dias_calendario := fechaactual - fechafinalizacion;

        IF dias_calendario > 0 THEN
            dias_contados := 0;
            contador := 1;

            -- Contar días hábiles
            WHILE contador < dias_calendario LOOP
                fechainc := fechafinalizacion + contador;

                -- Llamada a función PostgreSQL equivalente a PQR_ES_FESTIVO
                SELECT es
                INTO es_festivo
                FROM pqr_es_festivo(fechainc);

                IF es_festivo = 0 THEN
                    dias_contados := dias_contados + 1;
                END IF;

                contador := contador + 1;
            END LOOP;

            -- Si ya pasaron 10 días hábiles → publicar
            IF dias_contados >= 10 THEN
                UPDATE pqr_pqr
                SET estado = 'PU'
                WHERE idproceso = idproceso;

                respuesta := 'CAMBIO A PUBLICADO';
            ELSE
                respuesta := 'NO CAMBIA DE ESTADO';
            END IF;
        END IF;

        RETURN NEXT;
    END LOOP;

END;
$$;


ALTER FUNCTION public.pqr_veri_notifica_publica() OWNER TO marlong;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: pqr_alerta_pqr; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_alerta_pqr (
    idproceso character varying(10) NOT NULL,
    nivel_alerta character(1) NOT NULL,
    dias_faltantes integer NOT NULL
);


ALTER TABLE public.pqr_alerta_pqr OWNER TO marlong;

--
-- Name: pqr_auditoria; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_auditoria (
    id_auditoria double precision NOT NULL,
    usuario character varying(2) NOT NULL,
    fecha_hora_evento timestamp without time zone NOT NULL,
    mensaje text,
    direccion character varying(15),
    nombre_pc character varying(256)
);


ALTER TABLE public.pqr_auditoria OWNER TO marlong;

--
-- Name: pqr_canal_atencion; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_canal_atencion (
    id_canal_atencion integer NOT NULL,
    nombre_canal character varying(50) NOT NULL,
    tipo_solicitud character varying(2)
);


ALTER TABLE public.pqr_canal_atencion OWNER TO marlong;

--
-- Name: pqr_canales_menu; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_canales_menu (
    opcion_menu integer NOT NULL,
    canal_atencion integer NOT NULL
);


ALTER TABLE public.pqr_canales_menu OWNER TO marlong;

--
-- Name: pqr_clasificacion; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_clasificacion (
    id_clase character varying(9) NOT NULL,
    nombre_clase character varying(60) NOT NULL,
    descripcion_clase character varying(250) NOT NULL,
    id_tipo_sbgrp character varying(2) NOT NULL,
    accion_operacion character varying(1),
    tipo_servicio character varying(2),
    codigo_sui integer,
    otros_sui character varying(100)
);


ALTER TABLE public.pqr_clasificacion OWNER TO marlong;

--
-- Name: pqr_clasificadocumento; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_clasificadocumento (
    id_soporte character varying(2) NOT NULL,
    id_documento integer,
    nombre_clasedocu character varying(100) NOT NULL,
    descripcion character varying(1024) NOT NULL
);


ALTER TABLE public.pqr_clasificadocumento OWNER TO marlong;

--
-- Name: pqr_comunicain; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_comunicain (
    tipo_comunicadoin character(1) NOT NULL,
    sequencial_radicadoin integer NOT NULL,
    id_version_pqr integer NOT NULL,
    nombre_ficheroin character varying(256) NOT NULL,
    rutain character varying(512),
    idproceso character varying(10) NOT NULL,
    archivo text
);


ALTER TABLE public.pqr_comunicain OWNER TO marlong;

--
-- Name: pqr_comunicaout; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_comunicaout (
    tipo_comunicadoout character(1) NOT NULL,
    sequencial_radicadoout integer NOT NULL,
    id_version_pqr integer,
    rutaout character varying(512),
    nombre_ficheroout character varying(256) NOT NULL,
    idproceso character varying(10) NOT NULL,
    archivo text
);


ALTER TABLE public.pqr_comunicaout OWNER TO marlong;

--
-- Name: pqr_datosadicionales_usuarios; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_datosadicionales_usuarios (
    codigo_detausu character varying(2) NOT NULL,
    rol_detausu integer NOT NULL,
    direccion_detausu character varying(150),
    telefono_detausu character varying(10),
    celular_detausu character varying(10),
    email_detausu character varying(100),
    estado_detausu smallint,
    vacaciones_detausu smallint,
    incapacidad_detausu smallint,
    grupo_tecnico integer,
    es_operador character varying(1) NOT NULL,
    canal_atencion integer
);


ALTER TABLE public.pqr_datosadicionales_usuarios OWNER TO marlong;

--
-- Name: pqr_dependencias; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_dependencias (
    codigo character varying(3) NOT NULL,
    descripcion character varying(40) NOT NULL
);


ALTER TABLE public.pqr_dependencias OWNER TO marlong;

--
-- Name: pqr_documento; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_documento (
    id_documento integer NOT NULL,
    id_solicitud_tecnico integer,
    tipo_comunicadoout character(1),
    sequencial_radicadoout integer,
    tipo_comunicadoin character(1),
    sequencial_radicadoin integer,
    id_soporte character varying(2),
    descripcion_docu character varying(50) NOT NULL,
    ruta_docu character varying(256) NOT NULL
);


ALTER TABLE public.pqr_documento OWNER TO marlong;

--
-- Name: pqr_documentos; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_documentos (
    id_documento integer NOT NULL,
    nombre_doc character varying(256),
    archivo text
);


ALTER TABLE public.pqr_documentos OWNER TO marlong;

--
-- Name: pqr_estado; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_estado (
    id_estado character varying(2) NOT NULL,
    descripcion_estado character varying(100) NOT NULL
);


ALTER TABLE public.pqr_estado OWNER TO marlong;

--
-- Name: pqr_estado_version_pqr; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_estado_version_pqr (
    id_estado_version_pqr character(1) NOT NULL,
    descripcion_estado_version_pqr character varying(20) NOT NULL
);


ALTER TABLE public.pqr_estado_version_pqr OWNER TO marlong;

--
-- Name: pqr_fecha_tmp; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_fecha_tmp (
    fechainc date,
    fechafinal date
);


ALTER TABLE public.pqr_fecha_tmp OWNER TO marlong;

--
-- Name: pqr_festivos; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_festivos (
    id_festivo integer NOT NULL,
    fecha_festivo date NOT NULL
);


ALTER TABLE public.pqr_festivos OWNER TO marlong;

--
-- Name: pqr_grupo; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_grupo (
    id_grupo character varying(9) NOT NULL,
    nombre_grupo character varying(50) NOT NULL,
    descripcion_grupo character varying(250) NOT NULL
);


ALTER TABLE public.pqr_grupo OWNER TO marlong;

--
-- Name: pqr_grupos_tecnicos; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_grupos_tecnicos (
    id_grupo_tecnico integer NOT NULL,
    nombre_grupo_tecnico character varying(100) NOT NULL
);


ALTER TABLE public.pqr_grupos_tecnicos OWNER TO marlong;

--
-- Name: pqr_menus; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_menus (
    opcion_menu integer NOT NULL,
    descripcion_menu character varying(200),
    permitido_menu smallint,
    url_menu character varying(250),
    accion_menu character varying(100),
    mostrar character varying(1)
);


ALTER TABLE public.pqr_menus OWNER TO marlong;

--
-- Name: pqr_minutas; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_minutas (
    id_minuta integer NOT NULL,
    id_tipo_minuta integer NOT NULL,
    cuerpo_minuta text NOT NULL,
    observacion_minuta text,
    id_pqr_clasificacion character varying(9) NOT NULL
);


ALTER TABLE public.pqr_minutas OWNER TO marlong;

--
-- Name: pqr_nivel_alerta; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_nivel_alerta (
    id_alerta character(1) NOT NULL,
    nombre_alerta character varying(15) NOT NULL
);


ALTER TABLE public.pqr_nivel_alerta OWNER TO marlong;

--
-- Name: pqr_pasos; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_pasos (
    id_pasos integer NOT NULL,
    id_tipo integer,
    id_estado character varying(2),
    id_version_pqr integer NOT NULL,
    actual_pasos integer NOT NULL,
    siguiente_pasos integer NOT NULL,
    idproceso character varying(10) NOT NULL
);


ALTER TABLE public.pqr_pasos OWNER TO marlong;

--
-- Name: pqr_pqr; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_pqr (
    idproceso character varying(10) NOT NULL,
    id_tipo integer NOT NULL,
    id_solicitante integer,
    id_grupo character varying(9),
    id_subgrupo character varying(18),
    fecha_solicitud_pqr date NOT NULL,
    fecha_finalizacion date NOT NULL,
    codigo_clase character varying(9) NOT NULL,
    codigo_cuenta character varying(6),
    tipo_canal integer NOT NULL,
    pretension_pqr text NOT NULL,
    id_servicio_prestado integer,
    id_tipo_tramite integer,
    id_tipo_respuesta integer,
    idproceso_original character varying(10),
    estado character varying(2)
);


ALTER TABLE public.pqr_pqr OWNER TO marlong;

--
-- Name: pqr_radicador; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_radicador (
    id_radicador integer NOT NULL,
    anoradicacion integer,
    consecutivo_radicador integer,
    id_dependencia integer
);


ALTER TABLE public.pqr_radicador OWNER TO marlong;

--
-- Name: pqr_roles; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_roles (
    id_rol integer NOT NULL,
    descripcion_rol character varying(512),
    nombre_rol character varying(100)
);


ALTER TABLE public.pqr_roles OWNER TO marlong;

--
-- Name: pqr_rolesmenus; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_rolesmenus (
    opcion_menu integer NOT NULL,
    id_rol integer NOT NULL
);


ALTER TABLE public.pqr_rolesmenus OWNER TO marlong;

--
-- Name: pqr_secuencia_pasos; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_secuencia_pasos (
    id_paso integer NOT NULL,
    paso_siguiente integer,
    paso_anterior integer,
    descripcion character varying(50) NOT NULL,
    duracion integer,
    id_grupo_pqr character varying(9) NOT NULL,
    paso_opcional integer,
    paso_ant_op integer
);


ALTER TABLE public.pqr_secuencia_pasos OWNER TO marlong;

--
-- Name: pqr_servicio_prestado; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_servicio_prestado (
    id_servicio_prestado integer NOT NULL,
    nombre_servicio_prestado character varying(50)
);


ALTER TABLE public.pqr_servicio_prestado OWNER TO marlong;

--
-- Name: pqr_solicitante; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_solicitante (
    id_solicitante integer NOT NULL,
    nombres_solicitante character varying(50) NOT NULL,
    apellidos_solicitante character varying(50) NOT NULL,
    direccion_solicitante character varying(150) NOT NULL,
    telefono_solicitante character varying(10) NOT NULL,
    celular_solictante character varying(10) NOT NULL,
    cedula integer NOT NULL,
    email_solicitante character varying(250)
);


ALTER TABLE public.pqr_solicitante OWNER TO marlong;

--
-- Name: pqr_solicitudes_tecnico; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_solicitudes_tecnico (
    fecha_inicio date NOT NULL,
    fecha_final date NOT NULL,
    detalle character varying(2048) NOT NULL,
    id_solicitud_tecnico integer NOT NULL,
    id_version_pqr integer,
    idproceso character varying(10) NOT NULL,
    tecnico_usuario character varying(2) NOT NULL
);


ALTER TABLE public.pqr_solicitudes_tecnico OWNER TO marlong;

--
-- Name: pqr_subgrupo; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_subgrupo (
    id_subgrupo character varying(18) NOT NULL,
    id_grupo character varying(9),
    nombre_subgrupo character varying(50) NOT NULL,
    descripcion_subgrupo character varying(250) NOT NULL
);


ALTER TABLE public.pqr_subgrupo OWNER TO marlong;

--
-- Name: pqr_tiempos_pqr; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tiempos_pqr (
    id_tiempos_pqr integer NOT NULL,
    id_grupo character varying(9) NOT NULL,
    duracion_dias integer NOT NULL
);


ALTER TABLE public.pqr_tiempos_pqr OWNER TO marlong;

--
-- Name: pqr_tipo; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo (
    id_tipo integer NOT NULL,
    nombre_tipo character varying(20) NOT NULL,
    descripcion_tipo character varying(250) NOT NULL
);


ALTER TABLE public.pqr_tipo OWNER TO marlong;

--
-- Name: pqr_tipo_minutas; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo_minutas (
    id_tipo_minuta integer NOT NULL,
    nombre_tipo_minuta character varying(250) NOT NULL
);


ALTER TABLE public.pqr_tipo_minutas OWNER TO marlong;

--
-- Name: pqr_tipo_notificacion; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo_notificacion (
    id_tipo_notificacion integer NOT NULL,
    nombre_tipo_notificacion character varying(50) NOT NULL
);


ALTER TABLE public.pqr_tipo_notificacion OWNER TO marlong;

--
-- Name: pqr_tipo_respuesta; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo_respuesta (
    id_tipo_respuesta integer NOT NULL,
    nombre_tipo_respue character varying(50) NOT NULL
);


ALTER TABLE public.pqr_tipo_respuesta OWNER TO marlong;

--
-- Name: pqr_tipo_subgrupo; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo_subgrupo (
    id_tipo_subgrupo character varying(2) NOT NULL,
    nombre_tipo_sbgrp character varying(50) NOT NULL,
    id_subgrupo character varying(18) NOT NULL
);


ALTER TABLE public.pqr_tipo_subgrupo OWNER TO marlong;

--
-- Name: pqr_tipo_tramite; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_tipo_tramite (
    id_tipo_tramite integer NOT NULL,
    nombre_tipo_tramite character varying(50)
);


ALTER TABLE public.pqr_tipo_tramite OWNER TO marlong;

--
-- Name: pqr_usuariosroles; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_usuariosroles (
    id_rol integer NOT NULL,
    codigo_detausu character varying(2) NOT NULL
);


ALTER TABLE public.pqr_usuariosroles OWNER TO marlong;

--
-- Name: pqr_version_pqr; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_version_pqr (
    id_version_pqr integer NOT NULL,
    idproceso character varying(10) NOT NULL,
    tipo_soporte_verpqr integer NOT NULL,
    fecha_registro_verpqr date NOT NULL,
    fecha_final_verpqr date NOT NULL,
    id_pasos integer,
    estado character(1) NOT NULL,
    observaciones_verpqr text NOT NULL,
    requiere_pruebas_verpqr character varying(1) DEFAULT 'N'::character varying NOT NULL,
    id_tipo_notificacion integer,
    idproceso_asociado character varying(10),
    id_estado_version_pqr character(1) NOT NULL,
    id_version_pqr_asociado integer,
    id_tipo_respuesta integer
);


ALTER TABLE public.pqr_version_pqr OWNER TO marlong;

--
-- Name: pqr_versionpqr_estado; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqr_versionpqr_estado (
    id_estado character varying(2) NOT NULL,
    id_version_pqr integer NOT NULL,
    activo integer NOT NULL,
    idproceso character varying(10) NOT NULL
);


ALTER TABLE public.pqr_versionpqr_estado OWNER TO marlong;

--
-- Name: pqrs; Type: TABLE; Schema: public; Owner: marlong
--

CREATE TABLE public.pqrs (
    numero integer NOT NULL,
    servicio smallint DEFAULT 1 NOT NULL,
    fecha_radicado timestamp without time zone NOT NULL,
    tipo_tramite smallint DEFAULT 1 NOT NULL,
    causal integer,
    detalle_causal character varying(100),
    codigo character varying(6) NOT NULL,
    factura character varying(20) DEFAULT 'N'::character varying,
    tipo_respuesta smallint DEFAULT 1,
    fecha_resp timestamp without time zone,
    rad_respuesta character varying(20) DEFAULT 'N'::character varying,
    tipo_noti smallint,
    fecha_noti timestamp without time zone,
    fecha_sspd timestamp without time zone,
    estado character varying(1),
    reg_fecha timestamp without time zone NOT NULL,
    reg_usuario character varying(10) NOT NULL,
    cedula character varying(15),
    nombre character varying(50),
    dir character varying(40),
    tel character varying(20),
    email character varying(25),
    coduser character varying(2),
    equipo character varying(40),
    dependencia character varying(2),
    tipo_req character(1) DEFAULT 'P'::bpchar NOT NULL,
    respuesta character varying(250)
);


ALTER TABLE public.pqrs OWNER TO marlong;

--
-- Data for Name: pqr_alerta_pqr; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_alerta_pqr (idproceso, nivel_alerta, dias_faltantes) FROM stdin;
\.


--
-- Data for Name: pqr_auditoria; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_auditoria (id_auditoria, usuario, fecha_hora_evento, mensaje, direccion, nombre_pc) FROM stdin;
\.


--
-- Data for Name: pqr_canal_atencion; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_canal_atencion (id_canal_atencion, nombre_canal, tipo_solicitud) FROM stdin;
\.


--
-- Data for Name: pqr_canales_menu; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_canales_menu (opcion_menu, canal_atencion) FROM stdin;
\.


--
-- Data for Name: pqr_clasificacion; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_clasificacion (id_clase, nombre_clase, descripcion_clase, id_tipo_sbgrp, accion_operacion, tipo_servicio, codigo_sui, otros_sui) FROM stdin;
\.


--
-- Data for Name: pqr_clasificadocumento; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_clasificadocumento (id_soporte, id_documento, nombre_clasedocu, descripcion) FROM stdin;
\.


--
-- Data for Name: pqr_comunicain; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_comunicain (tipo_comunicadoin, sequencial_radicadoin, id_version_pqr, nombre_ficheroin, rutain, idproceso, archivo) FROM stdin;
\.


--
-- Data for Name: pqr_comunicaout; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_comunicaout (tipo_comunicadoout, sequencial_radicadoout, id_version_pqr, rutaout, nombre_ficheroout, idproceso, archivo) FROM stdin;
\.


--
-- Data for Name: pqr_datosadicionales_usuarios; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_datosadicionales_usuarios (codigo_detausu, rol_detausu, direccion_detausu, telefono_detausu, celular_detausu, email_detausu, estado_detausu, vacaciones_detausu, incapacidad_detausu, grupo_tecnico, es_operador, canal_atencion) FROM stdin;
\.


--
-- Data for Name: pqr_dependencias; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_dependencias (codigo, descripcion) FROM stdin;
\.


--
-- Data for Name: pqr_documento; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_documento (id_documento, id_solicitud_tecnico, tipo_comunicadoout, sequencial_radicadoout, tipo_comunicadoin, sequencial_radicadoin, id_soporte, descripcion_docu, ruta_docu) FROM stdin;
\.


--
-- Data for Name: pqr_documentos; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_documentos (id_documento, nombre_doc, archivo) FROM stdin;
\.


--
-- Data for Name: pqr_estado; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_estado (id_estado, descripcion_estado) FROM stdin;
\.


--
-- Data for Name: pqr_estado_version_pqr; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_estado_version_pqr (id_estado_version_pqr, descripcion_estado_version_pqr) FROM stdin;
\.


--
-- Data for Name: pqr_fecha_tmp; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_fecha_tmp (fechainc, fechafinal) FROM stdin;
\.


--
-- Data for Name: pqr_festivos; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_festivos (id_festivo, fecha_festivo) FROM stdin;
\.


--
-- Data for Name: pqr_grupo; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_grupo (id_grupo, nombre_grupo, descripcion_grupo) FROM stdin;
1	Atenciones	Atenciones
2	Reclamaciones	Reclamaciones
3	Quejas	Quejas
4	Peticiones	Peticiones
\.


--
-- Data for Name: pqr_grupos_tecnicos; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_grupos_tecnicos (id_grupo_tecnico, nombre_grupo_tecnico) FROM stdin;
\.


--
-- Data for Name: pqr_menus; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_menus (opcion_menu, descripcion_menu, permitido_menu, url_menu, accion_menu, mostrar) FROM stdin;
\.


--
-- Data for Name: pqr_minutas; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_minutas (id_minuta, id_tipo_minuta, cuerpo_minuta, observacion_minuta, id_pqr_clasificacion) FROM stdin;
\.


--
-- Data for Name: pqr_nivel_alerta; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_nivel_alerta (id_alerta, nombre_alerta) FROM stdin;
\.


--
-- Data for Name: pqr_pasos; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_pasos (id_pasos, id_tipo, id_estado, id_version_pqr, actual_pasos, siguiente_pasos, idproceso) FROM stdin;
\.


--
-- Data for Name: pqr_pqr; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_pqr (idproceso, id_tipo, id_solicitante, id_grupo, id_subgrupo, fecha_solicitud_pqr, fecha_finalizacion, codigo_clase, codigo_cuenta, tipo_canal, pretension_pqr, id_servicio_prestado, id_tipo_tramite, id_tipo_respuesta, idproceso_original, estado) FROM stdin;
\.


--
-- Data for Name: pqr_radicador; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_radicador (id_radicador, anoradicacion, consecutivo_radicador, id_dependencia) FROM stdin;
\.


--
-- Data for Name: pqr_roles; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_roles (id_rol, descripcion_rol, nombre_rol) FROM stdin;
\.


--
-- Data for Name: pqr_rolesmenus; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_rolesmenus (opcion_menu, id_rol) FROM stdin;
\.


--
-- Data for Name: pqr_secuencia_pasos; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_secuencia_pasos (id_paso, paso_siguiente, paso_anterior, descripcion, duracion, id_grupo_pqr, paso_opcional, paso_ant_op) FROM stdin;
\.


--
-- Data for Name: pqr_servicio_prestado; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_servicio_prestado (id_servicio_prestado, nombre_servicio_prestado) FROM stdin;
\.


--
-- Data for Name: pqr_solicitante; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_solicitante (id_solicitante, nombres_solicitante, apellidos_solicitante, direccion_solicitante, telefono_solicitante, celular_solictante, cedula, email_solicitante) FROM stdin;
\.


--
-- Data for Name: pqr_solicitudes_tecnico; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_solicitudes_tecnico (fecha_inicio, fecha_final, detalle, id_solicitud_tecnico, id_version_pqr, idproceso, tecnico_usuario) FROM stdin;
\.


--
-- Data for Name: pqr_subgrupo; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_subgrupo (id_subgrupo, id_grupo, nombre_subgrupo, descripcion_subgrupo) FROM stdin;
1	1	Información del usuario	Información del usuario
2	1	Información para usuario	Información para usuario
3	2	Valor en la factura	Valor en la factura
4	2	Valor incorreecto	Valor incorreecto
5	2	Obligación legal	Obligación legal
6	3	Incumplimiento de compromisos	Incumplimiento de compromisos
7	3	Comportamiento de personal	Comportamiento de personal
8	3	Calidad ejecución de compromisos	Calidad ejecución de compromisos
9	3	Prestación de servicios	Prestación de servicios
10	4	Técnicas	Técnicas
11	4	Facturación	Facturación
12	4	Terminación de contrato	Terminación de contrato
13	4	Suspensión contrato	Suspensión contrato
14	4	Suspensión contrato	Suspensión contrato
15	4	Sistema de medida	Sistema de medida
16	4	Servicio de acueducto/alcantarillado	Servicio de acueducto/alcantarillado
17	4	Portafolio	Portafolio
18	4	Factura	Factura
19	4	Contrato	Contrato
\.


--
-- Data for Name: pqr_tiempos_pqr; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tiempos_pqr (id_tiempos_pqr, id_grupo, duracion_dias) FROM stdin;
\.


--
-- Data for Name: pqr_tipo; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo (id_tipo, nombre_tipo, descripcion_tipo) FROM stdin;
\.


--
-- Data for Name: pqr_tipo_minutas; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo_minutas (id_tipo_minuta, nombre_tipo_minuta) FROM stdin;
\.


--
-- Data for Name: pqr_tipo_notificacion; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo_notificacion (id_tipo_notificacion, nombre_tipo_notificacion) FROM stdin;
\.


--
-- Data for Name: pqr_tipo_respuesta; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo_respuesta (id_tipo_respuesta, nombre_tipo_respue) FROM stdin;
\.


--
-- Data for Name: pqr_tipo_subgrupo; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo_subgrupo (id_tipo_subgrupo, nombre_tipo_sbgrp, id_subgrupo) FROM stdin;
\.


--
-- Data for Name: pqr_tipo_tramite; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_tipo_tramite (id_tipo_tramite, nombre_tipo_tramite) FROM stdin;
\.


--
-- Data for Name: pqr_usuariosroles; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_usuariosroles (id_rol, codigo_detausu) FROM stdin;
\.


--
-- Data for Name: pqr_version_pqr; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_version_pqr (id_version_pqr, idproceso, tipo_soporte_verpqr, fecha_registro_verpqr, fecha_final_verpqr, id_pasos, estado, observaciones_verpqr, requiere_pruebas_verpqr, id_tipo_notificacion, idproceso_asociado, id_estado_version_pqr, id_version_pqr_asociado, id_tipo_respuesta) FROM stdin;
\.


--
-- Data for Name: pqr_versionpqr_estado; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqr_versionpqr_estado (id_estado, id_version_pqr, activo, idproceso) FROM stdin;
\.


--
-- Data for Name: pqrs; Type: TABLE DATA; Schema: public; Owner: marlong
--

COPY public.pqrs (numero, servicio, fecha_radicado, tipo_tramite, causal, detalle_causal, codigo, factura, tipo_respuesta, fecha_resp, rad_respuesta, tipo_noti, fecha_noti, fecha_sspd, estado, reg_fecha, reg_usuario, cedula, nombre, dir, tel, email, coduser, equipo, dependencia, tipo_req, respuesta) FROM stdin;
\.


--
-- Name: pqr_alerta_pqr pk_pqr_alerta_pqr; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_alerta_pqr
    ADD CONSTRAINT pk_pqr_alerta_pqr PRIMARY KEY (idproceso);


--
-- Name: pqr_auditoria pk_pqr_auditoria; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_auditoria
    ADD CONSTRAINT pk_pqr_auditoria PRIMARY KEY (id_auditoria);


--
-- Name: pqr_canal_atencion pk_pqr_canal_atencion; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_canal_atencion
    ADD CONSTRAINT pk_pqr_canal_atencion PRIMARY KEY (id_canal_atencion);


--
-- Name: pqr_canales_menu pk_pqr_canales_menu; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_canales_menu
    ADD CONSTRAINT pk_pqr_canales_menu PRIMARY KEY (opcion_menu, canal_atencion);


--
-- Name: pqr_clasificacion pk_pqr_clasificacion; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_clasificacion
    ADD CONSTRAINT pk_pqr_clasificacion PRIMARY KEY (id_clase);


--
-- Name: pqr_clasificadocumento pk_pqr_clasificadocumento; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_clasificadocumento
    ADD CONSTRAINT pk_pqr_clasificadocumento PRIMARY KEY (id_soporte);


--
-- Name: pqr_comunicain pk_pqr_comunicain; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_comunicain
    ADD CONSTRAINT pk_pqr_comunicain PRIMARY KEY (tipo_comunicadoin, sequencial_radicadoin);


--
-- Name: pqr_comunicaout pk_pqr_comunicaout; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_comunicaout
    ADD CONSTRAINT pk_pqr_comunicaout PRIMARY KEY (tipo_comunicadoout, sequencial_radicadoout);


--
-- Name: pqr_datosadicionales_usuarios pk_pqr_datosadicionales_usuari; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_datosadicionales_usuarios
    ADD CONSTRAINT pk_pqr_datosadicionales_usuari PRIMARY KEY (codigo_detausu);


--
-- Name: pqr_dependencias pk_pqr_dependencias; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_dependencias
    ADD CONSTRAINT pk_pqr_dependencias PRIMARY KEY (codigo);


--
-- Name: pqr_documento pk_pqr_documento; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_documento
    ADD CONSTRAINT pk_pqr_documento PRIMARY KEY (id_documento);


--
-- Name: pqr_documentos pk_pqr_documentos; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_documentos
    ADD CONSTRAINT pk_pqr_documentos PRIMARY KEY (id_documento);


--
-- Name: pqr_estado pk_pqr_estado; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_estado
    ADD CONSTRAINT pk_pqr_estado PRIMARY KEY (id_estado);


--
-- Name: pqr_estado_version_pqr pk_pqr_estado_version_pqr; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_estado_version_pqr
    ADD CONSTRAINT pk_pqr_estado_version_pqr PRIMARY KEY (id_estado_version_pqr);


--
-- Name: pqr_festivos pk_pqr_festivos; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_festivos
    ADD CONSTRAINT pk_pqr_festivos PRIMARY KEY (id_festivo);


--
-- Name: pqr_grupo pk_pqr_grupo; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_grupo
    ADD CONSTRAINT pk_pqr_grupo PRIMARY KEY (id_grupo);


--
-- Name: pqr_grupos_tecnicos pk_pqr_grupos_tecnicos; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_grupos_tecnicos
    ADD CONSTRAINT pk_pqr_grupos_tecnicos PRIMARY KEY (id_grupo_tecnico);


--
-- Name: pqr_menus pk_pqr_menus; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_menus
    ADD CONSTRAINT pk_pqr_menus PRIMARY KEY (opcion_menu);


--
-- Name: pqr_minutas pk_pqr_minutas; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_minutas
    ADD CONSTRAINT pk_pqr_minutas PRIMARY KEY (id_minuta);


--
-- Name: pqr_nivel_alerta pk_pqr_nivel_alerta; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_nivel_alerta
    ADD CONSTRAINT pk_pqr_nivel_alerta PRIMARY KEY (id_alerta);


--
-- Name: pqr_pasos pk_pqr_pasos; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_pasos
    ADD CONSTRAINT pk_pqr_pasos PRIMARY KEY (id_pasos);


--
-- Name: pqr_pqr pk_pqr_pqr; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_pqr
    ADD CONSTRAINT pk_pqr_pqr PRIMARY KEY (idproceso);


--
-- Name: pqr_roles pk_pqr_roles; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_roles
    ADD CONSTRAINT pk_pqr_roles PRIMARY KEY (id_rol);


--
-- Name: pqr_rolesmenus pk_pqr_rolesmenus; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_rolesmenus
    ADD CONSTRAINT pk_pqr_rolesmenus PRIMARY KEY (opcion_menu, id_rol);


--
-- Name: pqr_secuencia_pasos pk_pqr_secuencia_pasos; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_secuencia_pasos
    ADD CONSTRAINT pk_pqr_secuencia_pasos PRIMARY KEY (id_paso);


--
-- Name: pqr_solicitante pk_pqr_solicitante; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_solicitante
    ADD CONSTRAINT pk_pqr_solicitante PRIMARY KEY (id_solicitante);


--
-- Name: pqr_solicitudes_tecnico pk_pqr_solicitudes_tecnico; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_solicitudes_tecnico
    ADD CONSTRAINT pk_pqr_solicitudes_tecnico PRIMARY KEY (id_solicitud_tecnico);


--
-- Name: pqr_subgrupo pk_pqr_subgrupo; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_subgrupo
    ADD CONSTRAINT pk_pqr_subgrupo PRIMARY KEY (id_subgrupo);


--
-- Name: pqr_tiempos_pqr pk_pqr_tiempos_pqr; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tiempos_pqr
    ADD CONSTRAINT pk_pqr_tiempos_pqr PRIMARY KEY (id_tiempos_pqr);


--
-- Name: pqr_tipo pk_pqr_tipo; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo
    ADD CONSTRAINT pk_pqr_tipo PRIMARY KEY (id_tipo);


--
-- Name: pqr_tipo_minutas pk_pqr_tipo_minutas; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo_minutas
    ADD CONSTRAINT pk_pqr_tipo_minutas PRIMARY KEY (id_tipo_minuta);


--
-- Name: pqr_tipo_subgrupo pk_pqr_tipo_subgrupo; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo_subgrupo
    ADD CONSTRAINT pk_pqr_tipo_subgrupo PRIMARY KEY (id_tipo_subgrupo);


--
-- Name: pqr_usuariosroles pk_pqr_usuariosroles; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_usuariosroles
    ADD CONSTRAINT pk_pqr_usuariosroles PRIMARY KEY (id_rol, codigo_detausu);


--
-- Name: pqr_version_pqr pk_pqr_version_pqr; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_version_pqr
    ADD CONSTRAINT pk_pqr_version_pqr PRIMARY KEY (id_version_pqr, idproceso);


--
-- Name: pqr_versionpqr_estado pk_pqr_versionpqr_estado; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_versionpqr_estado
    ADD CONSTRAINT pk_pqr_versionpqr_estado PRIMARY KEY (id_estado, id_version_pqr, idproceso);


--
-- Name: pqrs pk_pqrs; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqrs
    ADD CONSTRAINT pk_pqrs PRIMARY KEY (numero);


--
-- Name: pqr_radicador pqr_radicador_pkey; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_radicador
    ADD CONSTRAINT pqr_radicador_pkey PRIMARY KEY (id_radicador);


--
-- Name: pqr_servicio_prestado pqr_servicio_prestado_pkey; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_servicio_prestado
    ADD CONSTRAINT pqr_servicio_prestado_pkey PRIMARY KEY (id_servicio_prestado);


--
-- Name: pqr_tipo_notificacion pqr_tipo_notificacion_pkey; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo_notificacion
    ADD CONSTRAINT pqr_tipo_notificacion_pkey PRIMARY KEY (id_tipo_notificacion);


--
-- Name: pqr_tipo_respuesta pqr_tipo_respuesta_pkey; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo_respuesta
    ADD CONSTRAINT pqr_tipo_respuesta_pkey PRIMARY KEY (id_tipo_respuesta);


--
-- Name: pqr_tipo_tramite pqr_tipo_tramite_pkey; Type: CONSTRAINT; Schema: public; Owner: marlong
--

ALTER TABLE ONLY public.pqr_tipo_tramite
    ADD CONSTRAINT pqr_tipo_tramite_pkey PRIMARY KEY (id_tipo_tramite);


--
-- PostgreSQL database dump complete
--

\unrestrict kMu3CBbFR8quaElwRSqUWxUTj9zJ6VSgSWQueA38OjkOWo3JkgtekzHgrD228Zi

