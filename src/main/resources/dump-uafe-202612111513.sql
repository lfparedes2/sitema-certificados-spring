--
-- PostgreSQL database dump
--

-- Dumped from database version 10.10
-- Dumped by pg_dump version 10.10

-- Started on 2026-12-11 15:13:27

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 6 (class 2615 OID 16388)
-- Name: solicitudes; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA solicitudes;


SET default_tablespace = '';

SET default_with_oids = false;

--
-- TOC entry 206 (class 1259 OID 16573)
-- Name: anexos; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.anexos (
    id_anexo integer NOT NULL,
    id_solicitud bigint NOT NULL,
    id_requisito bigint NOT NULL,
    nombre_aleatorio character varying(60),
    ruta character varying(60)
);


--
-- TOC entry 207 (class 1259 OID 16576)
-- Name: anexos_id_anexo_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.anexos_id_anexo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3943 (class 0 OID 0)
-- Dependencies: 207
-- Name: anexos_id_anexo_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.anexos_id_anexo_seq OWNED BY solicitudes.anexos.id_anexo;


--
-- TOC entry 208 (class 1259 OID 16578)
-- Name: base_legal; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.base_legal (
    base_legal character varying(500),
    id_base_legal integer NOT NULL
);


--
-- TOC entry 209 (class 1259 OID 16581)
-- Name: base_legal_id_base_legal_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.base_legal_id_base_legal_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3944 (class 0 OID 0)
-- Dependencies: 209
-- Name: base_legal_id_base_legal_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.base_legal_id_base_legal_seq OWNED BY solicitudes.base_legal.id_base_legal;


--
-- TOC entry 239 (class 1259 OID 50290)
-- Name: certificados; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.certificados (
    id_certificado integer NOT NULL,
    identificacion_solicitante character varying(15),
    apellidos character varying(70),
    nombres character varying(70),
    codigo_barras character varying(40),
    fecha_emision timestamp without time zone,
    id_institucion integer,
    id_sector_tramite_base integer,
    numero_certificado character varying(40),
    homonimo character varying(2),
    fecha_creacion timestamp without time zone,
    id_usuario_creacion integer,
    fecha_ultima_modificacion timestamp without time zone,
    id_usuario_ultima_modificacion integer,
    id_tipo_certificado integer,
    id_documento integer,
    tipo_emision character varying(20),
    id_nacionalidad integer,
    id_sentenciado_cabecera integer,
    id_solicitud integer,
    ip character varying(20),
    estado character varying(1)
);


--
-- TOC entry 240 (class 1259 OID 50325)
-- Name: certificados_id_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.certificados_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 9999999999
    CACHE 1;


--
-- TOC entry 210 (class 1259 OID 16583)
-- Name: ciudad; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.ciudad (
    nombre_ciudad character varying(35),
    id_ciudad integer NOT NULL
);


--
-- TOC entry 211 (class 1259 OID 16586)
-- Name: ciudad_id_ciudad_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.ciudad_id_ciudad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3945 (class 0 OID 0)
-- Dependencies: 211
-- Name: ciudad_id_ciudad_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.ciudad_id_ciudad_seq OWNED BY solicitudes.ciudad.id_ciudad;


--
-- TOC entry 212 (class 1259 OID 16588)
-- Name: documento; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.documento (
    nombre_documento character varying(80),
    ruta_documento character varying(50),
    fecha_creacion date,
    id_documento integer NOT NULL,
    texto_inicial character varying(800)
);


--
-- TOC entry 213 (class 1259 OID 16591)
-- Name: documento_id_documento_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.documento_id_documento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3946 (class 0 OID 0)
-- Dependencies: 213
-- Name: documento_id_documento_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.documento_id_documento_seq OWNED BY solicitudes.documento.id_documento;


--
-- TOC entry 234 (class 1259 OID 50222)
-- Name: firma; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.firma (
    id_firma bigint NOT NULL,
    nombre_archivo character varying(250),
    ruta character varying(150),
    contrasenia character varying(150),
    uid character varying(150),
    emisor character varying(250),
    serial_number character varying(30),
    fecha_emision timestamp(6) without time zone,
    fecha_expiracion timestamp(6) without time zone,
    certificadora_acreditada character varying(10),
    estado character varying(15),
    estado_firma character varying(10),
    tipo_firma character varying(20),
    fecha_creacion timestamp(6) without time zone,
    id_usuario_creacion bigint,
    fecha_ultima_modificacion timestamp(6) without time zone,
    id_usuario_ultima_modificacion bigint
);


--
-- TOC entry 231 (class 1259 OID 50216)
-- Name: firma_id_firma_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.firma_id_firma_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3947 (class 0 OID 0)
-- Dependencies: 231
-- Name: firma_id_firma_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.firma_id_firma_seq OWNED BY solicitudes.firma.id_firma;


--
-- TOC entry 232 (class 1259 OID 50218)
-- Name: firma_id_usuario_creacion_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.firma_id_usuario_creacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3948 (class 0 OID 0)
-- Dependencies: 232
-- Name: firma_id_usuario_creacion_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.firma_id_usuario_creacion_seq OWNED BY solicitudes.firma.id_usuario_creacion;


--
-- TOC entry 233 (class 1259 OID 50220)
-- Name: firma_id_usuario_ultima_modificacion_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.firma_id_usuario_ultima_modificacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3949 (class 0 OID 0)
-- Dependencies: 233
-- Name: firma_id_usuario_ultima_modificacion_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.firma_id_usuario_ultima_modificacion_seq OWNED BY solicitudes.firma.id_usuario_ultima_modificacion;


--
-- TOC entry 214 (class 1259 OID 16593)
-- Name: institucion; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.institucion (
    ruc_institucion character varying(15),
    razon_social character varying(300),
    nombre_comercial character varying(300),
    id_institucion integer NOT NULL,
    id_sector integer
);


--
-- TOC entry 215 (class 1259 OID 16596)
-- Name: institucion_id_institucion_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.institucion_id_institucion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3950 (class 0 OID 0)
-- Dependencies: 215
-- Name: institucion_id_institucion_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.institucion_id_institucion_seq OWNED BY solicitudes.institucion.id_institucion;


--
-- TOC entry 216 (class 1259 OID 16598)
-- Name: nacionalidad; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.nacionalidad (
    nombre_nacionalidad character varying(50),
    id_nacionalidad integer NOT NULL
);


--
-- TOC entry 217 (class 1259 OID 16601)
-- Name: nacionalidad_id_nacionalidad_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.nacionalidad_id_nacionalidad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3951 (class 0 OID 0)
-- Dependencies: 217
-- Name: nacionalidad_id_nacionalidad_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.nacionalidad_id_nacionalidad_seq OWNED BY solicitudes.nacionalidad.id_nacionalidad;


--
-- TOC entry 241 (class 1259 OID 50327)
-- Name: numero_certificado_a_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_certificado_a_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 99999999999
    CACHE 1;


--
-- TOC entry 242 (class 1259 OID 50329)
-- Name: numero_certificado_e_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_certificado_e_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 9999999999
    CACHE 1;


--
-- TOC entry 243 (class 1259 OID 50331)
-- Name: numero_certificado_h_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_certificado_h_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 99999999999
    CACHE 1;


--
-- TOC entry 244 (class 1259 OID 50333)
-- Name: numero_certificado_n_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_certificado_n_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 9999999999
    CACHE 1;


--
-- TOC entry 245 (class 1259 OID 50335)
-- Name: numero_certificado_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_certificado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 9999999999
    CACHE 1;


--
-- TOC entry 218 (class 1259 OID 16603)
-- Name: numero_solicitud_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.numero_solicitud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 235 (class 1259 OID 50251)
-- Name: parametros; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.parametros (
    id_parametro integer NOT NULL,
    nombre_parametro character varying(350),
    valor_parametro character varying(7500),
    descripcion character varying(100),
    codigo character varying(5),
    estado character varying(10) DEFAULT 'A'::character varying NOT NULL
);


--
-- TOC entry 219 (class 1259 OID 16605)
-- Name: requisitos; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.requisitos (
    id_requisito integer NOT NULL,
    nombre_requisito character varying(150),
    tipo character varying(10),
    estado character varying(10)
);


--
-- TOC entry 220 (class 1259 OID 16608)
-- Name: requisitos_id_requisito_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.requisitos_id_requisito_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3952 (class 0 OID 0)
-- Dependencies: 220
-- Name: requisitos_id_requisito_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.requisitos_id_requisito_seq OWNED BY solicitudes.requisitos.id_requisito;


--
-- TOC entry 236 (class 1259 OID 50270)
-- Name: reverso; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.reverso (
    id_reverso bigint NOT NULL,
    id_solicitud bigint NOT NULL,
    id_certificado bigint,
    id_usuario_creacion bigint NOT NULL,
    fecha_creacion timestamp(6) without time zone NOT NULL,
    numero_certificado character varying(60),
    observacion character varying(300)
);


--
-- TOC entry 246 (class 1259 OID 50337)
-- Name: reverso_id_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.reverso_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 9999999999
    CACHE 1;


--
-- TOC entry 221 (class 1259 OID 16610)
-- Name: sector; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.sector (
    nombre_sector character varying(200),
    id_sector integer NOT NULL
);


--
-- TOC entry 222 (class 1259 OID 16613)
-- Name: sector_id_sector_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.sector_id_sector_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3953 (class 0 OID 0)
-- Dependencies: 222
-- Name: sector_id_sector_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.sector_id_sector_seq OWNED BY solicitudes.sector.id_sector;


--
-- TOC entry 223 (class 1259 OID 16615)
-- Name: sector_tramite_base; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.sector_tramite_base (
    id_sector integer,
    id_tramite integer,
    id_base_legal integer,
    estado character varying(1),
    id_sector_tramite_base integer NOT NULL
);


--
-- TOC entry 224 (class 1259 OID 16618)
-- Name: sector_tramite_base_id_sector_tramite_base_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.sector_tramite_base_id_sector_tramite_base_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3954 (class 0 OID 0)
-- Dependencies: 224
-- Name: sector_tramite_base_id_sector_tramite_base_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.sector_tramite_base_id_sector_tramite_base_seq OWNED BY solicitudes.sector_tramite_base.id_sector_tramite_base;


--
-- TOC entry 225 (class 1259 OID 16620)
-- Name: solicitud; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.solicitud (
    id_usuario bigint NOT NULL,
    id_nacionalidad bigint NOT NULL,
    id_documento bigint,
    id_tipo_identificacion bigint NOT NULL,
    identificacion character varying(20) NOT NULL,
    nombre character varying(60),
    apellido character varying(60),
    direccion_domicilio character varying(100),
    telefono_celular character varying(15),
    telefono_convencional character varying(15),
    correo_electronico character varying(100),
    fecha_caducidad_pasaporte date,
    tipo_certificado character varying(10),
    fecha_solicitud timestamp without time zone,
    fecha_despacho timestamp without time zone,
    estado character varying(15),
    observaciones character varying(500),
    id_sector_tramite_base bigint NOT NULL,
    parentesco character varying(30),
    id_institucion bigint NOT NULL,
    id_ciudad integer NOT NULL,
    numero_dactilar character varying(12),
    id_solicitud integer NOT NULL,
    id_usuario_ult_modifi bigint,
    fecha_ultima_modifi timestamp without time zone,
    numero_certificado character varying(60),
    numero_solicitud character varying(20),
    responsable character varying(50),
    excluido integer
);


--
-- TOC entry 3955 (class 0 OID 0)
-- Dependencies: 225
-- Name: COLUMN solicitud.id_usuario; Type: COMMENT; Schema: solicitudes; Owner: -
--

COMMENT ON COLUMN solicitudes.solicitud.id_usuario IS 'Clave primaria';


--
-- TOC entry 226 (class 1259 OID 16626)
-- Name: solicitud_id_solicitud_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.solicitud_id_solicitud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3956 (class 0 OID 0)
-- Dependencies: 226
-- Name: solicitud_id_solicitud_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.solicitud_id_solicitud_seq OWNED BY solicitudes.solicitud.id_solicitud;


--
-- TOC entry 238 (class 1259 OID 50285)
-- Name: tipo_certificado; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.tipo_certificado (
    id_tipo_certificado integer NOT NULL,
    tipo character varying(30),
    estado character varying(15),
    fecha_creacion time(6) without time zone,
    id_usuario_creacion integer,
    fecha_ultima_modificacion timestamp(6) with time zone,
    id_usuario_ultima_modificacion integer
);


--
-- TOC entry 247 (class 1259 OID 50339)
-- Name: tipo_certificado_id_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.tipo_certificado_id_seq
    START WITH 3
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 999999999
    CACHE 1;


--
-- TOC entry 227 (class 1259 OID 16628)
-- Name: tipo_identificacion; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.tipo_identificacion (
    nombre_identificacion character varying(15),
    id_tipo_identificacion integer NOT NULL
);


--
-- TOC entry 228 (class 1259 OID 16631)
-- Name: tipo_identificacion_id_tipo_identificacion_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.tipo_identificacion_id_tipo_identificacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3957 (class 0 OID 0)
-- Dependencies: 228
-- Name: tipo_identificacion_id_tipo_identificacion_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.tipo_identificacion_id_tipo_identificacion_seq OWNED BY solicitudes.tipo_identificacion.id_tipo_identificacion;


--
-- TOC entry 229 (class 1259 OID 16633)
-- Name: tramite; Type: TABLE; Schema: solicitudes; Owner: -
--

CREATE TABLE solicitudes.tramite (
    nombre_tramite character varying(200),
    id_tramite integer NOT NULL
);


--
-- TOC entry 230 (class 1259 OID 16636)
-- Name: tramite_id_tramite_seq; Type: SEQUENCE; Schema: solicitudes; Owner: -
--

CREATE SEQUENCE solicitudes.tramite_id_tramite_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 3958 (class 0 OID 0)
-- Dependencies: 230
-- Name: tramite_id_tramite_seq; Type: SEQUENCE OWNED BY; Schema: solicitudes; Owner: -
--

ALTER SEQUENCE solicitudes.tramite_id_tramite_seq OWNED BY solicitudes.tramite.id_tramite;


--
-- TOC entry 3748 (class 2604 OID 16654)
-- Name: anexos id_anexo; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.anexos ALTER COLUMN id_anexo SET DEFAULT nextval('solicitudes.anexos_id_anexo_seq'::regclass);


--
-- TOC entry 3749 (class 2604 OID 16655)
-- Name: base_legal id_base_legal; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.base_legal ALTER COLUMN id_base_legal SET DEFAULT nextval('solicitudes.base_legal_id_base_legal_seq'::regclass);


--
-- TOC entry 3750 (class 2604 OID 16656)
-- Name: ciudad id_ciudad; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.ciudad ALTER COLUMN id_ciudad SET DEFAULT nextval('solicitudes.ciudad_id_ciudad_seq'::regclass);


--
-- TOC entry 3751 (class 2604 OID 16657)
-- Name: documento id_documento; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.documento ALTER COLUMN id_documento SET DEFAULT nextval('solicitudes.documento_id_documento_seq'::regclass);


--
-- TOC entry 3760 (class 2604 OID 50225)
-- Name: firma id_firma; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.firma ALTER COLUMN id_firma SET DEFAULT nextval('solicitudes.firma_id_firma_seq'::regclass);


--
-- TOC entry 3761 (class 2604 OID 50226)
-- Name: firma id_usuario_creacion; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.firma ALTER COLUMN id_usuario_creacion SET DEFAULT nextval('solicitudes.firma_id_usuario_creacion_seq'::regclass);


--
-- TOC entry 3762 (class 2604 OID 50227)
-- Name: firma id_usuario_ultima_modificacion; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.firma ALTER COLUMN id_usuario_ultima_modificacion SET DEFAULT nextval('solicitudes.firma_id_usuario_ultima_modificacion_seq'::regclass);


--
-- TOC entry 3752 (class 2604 OID 16658)
-- Name: institucion id_institucion; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.institucion ALTER COLUMN id_institucion SET DEFAULT nextval('solicitudes.institucion_id_institucion_seq'::regclass);


--
-- TOC entry 3753 (class 2604 OID 16659)
-- Name: nacionalidad id_nacionalidad; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.nacionalidad ALTER COLUMN id_nacionalidad SET DEFAULT nextval('solicitudes.nacionalidad_id_nacionalidad_seq'::regclass);


--
-- TOC entry 3754 (class 2604 OID 16660)
-- Name: requisitos id_requisito; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.requisitos ALTER COLUMN id_requisito SET DEFAULT nextval('solicitudes.requisitos_id_requisito_seq'::regclass);


--
-- TOC entry 3755 (class 2604 OID 16661)
-- Name: sector id_sector; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector ALTER COLUMN id_sector SET DEFAULT nextval('solicitudes.sector_id_sector_seq'::regclass);


--
-- TOC entry 3756 (class 2604 OID 16662)
-- Name: sector_tramite_base id_sector_tramite_base; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector_tramite_base ALTER COLUMN id_sector_tramite_base SET DEFAULT nextval('solicitudes.sector_tramite_base_id_sector_tramite_base_seq'::regclass);


--
-- TOC entry 3757 (class 2604 OID 16663)
-- Name: solicitud id_solicitud; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud ALTER COLUMN id_solicitud SET DEFAULT nextval('solicitudes.solicitud_id_solicitud_seq'::regclass);


--
-- TOC entry 3758 (class 2604 OID 16664)
-- Name: tipo_identificacion id_tipo_identificacion; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.tipo_identificacion ALTER COLUMN id_tipo_identificacion SET DEFAULT nextval('solicitudes.tipo_identificacion_id_tipo_identificacion_seq'::regclass);


--
-- TOC entry 3759 (class 2604 OID 16665)
-- Name: tramite id_tramite; Type: DEFAULT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.tramite ALTER COLUMN id_tramite SET DEFAULT nextval('solicitudes.tramite_id_tramite_seq'::regclass);


--
-- TOC entry 3797 (class 2606 OID 50294)
-- Name: certificados certificados_pkey; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT certificados_pkey PRIMARY KEY (id_certificado);


--
-- TOC entry 3795 (class 2606 OID 50289)
-- Name: tipo_certificado id_tipo_certificado; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.tipo_certificado
    ADD CONSTRAINT id_tipo_certificado PRIMARY KEY (id_tipo_certificado);


--
-- TOC entry 3789 (class 2606 OID 50232)
-- Name: firma pk_firma; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.firma
    ADD CONSTRAINT pk_firma PRIMARY KEY (id_firma);


--
-- TOC entry 3765 (class 2606 OID 16740)
-- Name: anexos pk_id_anexo; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.anexos
    ADD CONSTRAINT pk_id_anexo PRIMARY KEY (id_anexo);


--
-- TOC entry 3767 (class 2606 OID 16742)
-- Name: base_legal pk_id_base_legal; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.base_legal
    ADD CONSTRAINT pk_id_base_legal PRIMARY KEY (id_base_legal);


--
-- TOC entry 3769 (class 2606 OID 16744)
-- Name: ciudad pk_id_ciudad; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.ciudad
    ADD CONSTRAINT pk_id_ciudad PRIMARY KEY (id_ciudad);


--
-- TOC entry 3771 (class 2606 OID 16746)
-- Name: documento pk_id_documento; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.documento
    ADD CONSTRAINT pk_id_documento PRIMARY KEY (id_documento);


--
-- TOC entry 3773 (class 2606 OID 16748)
-- Name: institucion pk_id_institucion; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.institucion
    ADD CONSTRAINT pk_id_institucion PRIMARY KEY (id_institucion);


--
-- TOC entry 3775 (class 2606 OID 16750)
-- Name: nacionalidad pk_id_nacionalidad; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.nacionalidad
    ADD CONSTRAINT pk_id_nacionalidad PRIMARY KEY (id_nacionalidad);


--
-- TOC entry 3791 (class 2606 OID 50259)
-- Name: parametros pk_id_parametro; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.parametros
    ADD CONSTRAINT pk_id_parametro PRIMARY KEY (id_parametro);


--
-- TOC entry 3777 (class 2606 OID 16752)
-- Name: requisitos pk_id_requisito; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.requisitos
    ADD CONSTRAINT pk_id_requisito PRIMARY KEY (id_requisito);


--
-- TOC entry 3793 (class 2606 OID 50274)
-- Name: reverso pk_id_reverso; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.reverso
    ADD CONSTRAINT pk_id_reverso PRIMARY KEY (id_reverso);


--
-- TOC entry 3779 (class 2606 OID 16754)
-- Name: sector pk_id_sector; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector
    ADD CONSTRAINT pk_id_sector PRIMARY KEY (id_sector);


--
-- TOC entry 3781 (class 2606 OID 16756)
-- Name: sector_tramite_base pk_id_sector_tramite_base; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector_tramite_base
    ADD CONSTRAINT pk_id_sector_tramite_base PRIMARY KEY (id_sector_tramite_base);


--
-- TOC entry 3783 (class 2606 OID 16758)
-- Name: solicitud pk_id_solicitud; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT pk_id_solicitud PRIMARY KEY (id_solicitud);


--
-- TOC entry 3785 (class 2606 OID 16760)
-- Name: tipo_identificacion pk_id_tipo_identificacion; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.tipo_identificacion
    ADD CONSTRAINT pk_id_tipo_identificacion PRIMARY KEY (id_tipo_identificacion);


--
-- TOC entry 3787 (class 2606 OID 16762)
-- Name: tramite pk_id_tramite; Type: CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.tramite
    ADD CONSTRAINT pk_id_tramite PRIMARY KEY (id_tramite);


--
-- TOC entry 3800 (class 2606 OID 24758)
-- Name: institucion FK_ID_SECTOR; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.institucion
    ADD CONSTRAINT "FK_ID_SECTOR" FOREIGN KEY (id_sector) REFERENCES solicitudes.sector(id_sector);


--
-- TOC entry 3801 (class 2606 OID 17168)
-- Name: sector_tramite_base fk_base_legal; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector_tramite_base
    ADD CONSTRAINT fk_base_legal FOREIGN KEY (id_base_legal) REFERENCES solicitudes.base_legal(id_base_legal);


--
-- TOC entry 3804 (class 2606 OID 17173)
-- Name: solicitud fk_id_ciudad; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_ciudad FOREIGN KEY (id_ciudad) REFERENCES solicitudes.ciudad(id_ciudad);


--
-- TOC entry 3805 (class 2606 OID 17178)
-- Name: solicitud fk_id_documento; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_documento FOREIGN KEY (id_documento) REFERENCES solicitudes.documento(id_documento);


--
-- TOC entry 3806 (class 2606 OID 17183)
-- Name: solicitud fk_id_institucion; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_institucion FOREIGN KEY (id_institucion) REFERENCES solicitudes.institucion(id_institucion);


--
-- TOC entry 3807 (class 2606 OID 17188)
-- Name: solicitud fk_id_nacionalidad; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_nacionalidad FOREIGN KEY (id_nacionalidad) REFERENCES solicitudes.nacionalidad(id_nacionalidad);


--
-- TOC entry 3798 (class 2606 OID 17193)
-- Name: anexos fk_id_requisito; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.anexos
    ADD CONSTRAINT fk_id_requisito FOREIGN KEY (id_requisito) REFERENCES solicitudes.requisitos(id_requisito);


--
-- TOC entry 3802 (class 2606 OID 17198)
-- Name: sector_tramite_base fk_id_sector; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector_tramite_base
    ADD CONSTRAINT fk_id_sector FOREIGN KEY (id_sector) REFERENCES solicitudes.sector(id_sector);


--
-- TOC entry 3808 (class 2606 OID 17203)
-- Name: solicitud fk_id_sector_tramite_base; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_sector_tramite_base FOREIGN KEY (id_sector_tramite_base) REFERENCES solicitudes.sector_tramite_base(id_sector_tramite_base);


--
-- TOC entry 3799 (class 2606 OID 17208)
-- Name: anexos fk_id_solicitud; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.anexos
    ADD CONSTRAINT fk_id_solicitud FOREIGN KEY (id_solicitud) REFERENCES solicitudes.solicitud(id_solicitud);


--
-- TOC entry 3809 (class 2606 OID 17213)
-- Name: solicitud fk_id_tipo_identificacion; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.solicitud
    ADD CONSTRAINT fk_id_tipo_identificacion FOREIGN KEY (id_tipo_identificacion) REFERENCES solicitudes.tipo_identificacion(id_tipo_identificacion);


--
-- TOC entry 3803 (class 2606 OID 17218)
-- Name: sector_tramite_base fk_id_tramite; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.sector_tramite_base
    ADD CONSTRAINT fk_id_tramite FOREIGN KEY (id_tramite) REFERENCES solicitudes.tramite(id_tramite);


--
-- TOC entry 3810 (class 2606 OID 50275)
-- Name: reverso fk_solicitud; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.reverso
    ADD CONSTRAINT fk_solicitud FOREIGN KEY (id_solicitud) REFERENCES solicitudes.solicitud(id_solicitud) NOT VALID;


--
-- TOC entry 3811 (class 2606 OID 50295)
-- Name: certificados id_documento_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_documento_fk FOREIGN KEY (id_documento) REFERENCES solicitudes.documento(id_documento);


--
-- TOC entry 3812 (class 2606 OID 50300)
-- Name: certificados id_institucion_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_institucion_fk FOREIGN KEY (id_institucion) REFERENCES solicitudes.institucion(id_institucion);


--
-- TOC entry 3813 (class 2606 OID 50305)
-- Name: certificados id_nacionalidad_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_nacionalidad_fk FOREIGN KEY (id_nacionalidad) REFERENCES solicitudes.nacionalidad(id_nacionalidad);


--
-- TOC entry 3814 (class 2606 OID 50310)
-- Name: certificados id_sector_tramite_base_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_sector_tramite_base_fk FOREIGN KEY (id_sector_tramite_base) REFERENCES solicitudes.sector_tramite_base(id_sector_tramite_base);


--
-- TOC entry 3815 (class 2606 OID 50315)
-- Name: certificados id_solicitud_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_solicitud_fk FOREIGN KEY (id_solicitud) REFERENCES solicitudes.solicitud(id_solicitud);


--
-- TOC entry 3816 (class 2606 OID 50320)
-- Name: certificados id_tipo_certificado_fk; Type: FK CONSTRAINT; Schema: solicitudes; Owner: -
--

ALTER TABLE ONLY solicitudes.certificados
    ADD CONSTRAINT id_tipo_certificado_fk FOREIGN KEY (id_tipo_certificado) REFERENCES solicitudes.tipo_certificado(id_tipo_certificado);


-- Completed on 2026-12-11 15:13:27

--
-- PostgreSQL database dump complete
--

