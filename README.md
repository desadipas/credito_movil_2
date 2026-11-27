# Crédito Móvil (`and_credito_movil_new`)

App Android nativa (Java) para la operación de campo de una financiera: solicitudes de crédito, verificación, aprobación, desembolso, cobranza, mora, empeño, créditos grupales, bonos y asistencia. Funciona también **sin conexión** (modo offline con sincronización posterior).

- Paquete / applicationId: `com.example.nsilva.miapp1`
- Escala: ~504 archivos Java, ~190 activities, ~246 layouts, un único módulo `:app`
- Documento generado a partir de una lectura del código (no se compiló ni ejecutó). Verificar antes de asumir.

## 1. Stack y build

| Elemento | Valor |
|---|---|
| Android Gradle Plugin / Gradle | 3.2.0 / 4.6 (muy antiguos) |
| compileSdk / targetSdk / minSdk | 30 / 30 / 21 |
| Java | 1.8 |
| Build types | solo `release` (`minifyEnabled false`); sin flavors |
| AndroidX | sí (`useAndroidX`, `enableJetifier`) |

Dependencias clave: appcompat 1.0.0, material 1.0.0, constraintlayout 1.1.3, Retrofit 2.9.0 + Gson, OkHttp 4.7.2 (+logging), Volley 1.2.1, Room 2.0.0, navigation 2.0.0, play-services-maps/location 17.0.0, PhotoView, Picasso 2.3.4 (jar), `ksoap2.jar` (SOAP), SDK ZKTeco de huella (`app/libs`).

Permisos principales: internet/red, ubicación, cámara, almacenamiento externo, `READ_PHONE_STATE` (IMEI), llamadas, SMS, Bluetooth. Launcher: `.Login` (portrait). No hay `<service>` ni `<receiver>`. `FileProvider` con authority `${applicationId}.provider`.

## 2. Estructura de paquetes (`app/src/main/java/com/example/nsilva/miapp1`)

Arquitectura **Activity-céntrica**: UI, red y BD mezcladas en cada Activity. Sin MVVM, repositorios ni DI.

- **Raíz**: ~190 activities, adapters `cls*Adapter*`, y clases núcleo:
  - `ClaseGlobal` – sesión/config serializable (se pasa entre activities como extra `"DatosGloables"`), URLs de backend, cálculos (cuotas, distancia).
  - `Constantes`, `BaseActivity` (diálogos comunes), `Transac`, `Save`, `Pagos`, `Mora`, `SistFormularios`.
  - Contrato API: `iNegocio` (interfaz Retrofit), `inNegocio` (request, 150+ campos), `outNegocio` (response), `inNegocio2`; `RestService` crea el cliente Retrofit.
  - `FirstFragment`/`SecondFragment` + `nav_graph.xml`: plantilla sin uso real.
- `adaptador/` – adapters `clsAdapter*`.
- `entidad/` – prefijo `e*` = entidades Room; `d*` / `cls*` = DTOs Gson; `DateConverter`.
- `database/` – `AppDatabas` (sí, así escrito) y ~45 DAOs (uno por tabla).
- `fragment/` – pantallas por pestañas (cliente, negocio, verificación, precalificación, simulador, SBS, fotos de aprobación).
- `ui/`, `ui/component/` – pantallas nuevas (vacaciones, tasa preferencial, tasación, huella, bonos, documentos) y diálogos base.
- `model/response|request/` – modelos Experian (~30 clases con nombres abreviados: `InfBas`, `DeuSBSMicro`…).
- `service/` – callbacks propios, `BackendExperianEndpoint`, `retrofit/BackendExperianService`.
- `utils/` – `Utilidades`, `PermissionUtils`, `ToastUtils`.
- `ZKUSBManager/` – lector USB de huellas ZKTeco.

## 3. Flujo funcional

1. **`Login`**: pide permisos; llama a la API con `nSolicitud = 20` (descarga usuario, roles, variables) y la guarda en Room; valida usuario/clave y **IMEI** contra Room (si el IMEI guardado es `"-1"` registra el del equipo; si no coincide, cierra la app); revisa cierre de operaciones; abre `menumain`. La validación de horario está comentada (`TODO` para producción).
2. **`menumain`** (hub, ~2.2k líneas): GPS (`LocationListener`), TextToSpeech y 7 `Timer` que sincronizan bandejas (pagos, solicitudes pyme/consumo/empeño, verificación, aprobación, desembolsos) **solo mientras la pantalla está viva**.
3. **Menús por rol**: `menu2` (cobranza), `menupromotor`, `menusolicitud`, `menusupervisor`, `menuverificador`, `menuadministrador`, `menugerencia`, `menuoperespeciales`.
   - Cobranza: `ListaPagos`, `PagoCredito`, `PagoGrupal`, `resumencobranza`, `ListaMora`, `MetadelDia`…
   - Promotor: `PreCalificacion`, `Simulador`, `solcredpyme`, `SolCred`, `prospectos`, `solicitudempenio`…
   - Supervisor: `bandejaverificacion`, `VerificDom`, `listacuadrecaja`, `simuladorlibre`…
   - Administrador: `AprobacionCredito`, `cambiotasa`, `cambiolinea`, `aprobarampliacion`, `AnulaDesembolso`, `HabilitarCierreIMEI`…
4. **Sincronización**: `sincronizando` descarga catálogos, cartera, verificaciones, desembolsos, inactivos a Room (AsyncTask + Retrofit).
5. **Offline**: pares `off*` (`offpagocredito`, `offsolicitudcredito`, `offtasacionempenio`…) y bandejas de salida (`offbandejapagossalida`, `offsolicitudessalida`, `offVerificacionesSalida`, `offDesembolsosSalida`) para reenviar lo pendiente.
6. Otros: Experian/SBS (`Consultaexperian*`, `fragment/frasbs*`), mapas/GPS (`Mapa`, `ubicaciongps*`, `actualiza_gps_neg`), chat, SMS, bonos, asistencia, huella (`ui/RegistroHuella`). Impresión: solo existe `DemoPrint` (demo Bluetooth, llamada comentada).

## 4. Backend

Tres mecanismos:

1. **REST/JSON principal (Retrofit)** – `RestService`: base `ClaseGlobal.sURLApi`, fechas `yyyy-MM-dd'T'HH:mm:ss`, timeouts 600 s. **Un único endpoint**: `POST Negocio` con `inNegocio` → `outNegocio`; el campo **`nSolicitud`** (120+ valores) indica la operación (20 = login…). No hay header de autorización; `sToken` va vacío y la seguridad descansa en usuario + IMEI. El contrato no está documentado: se infiere de `inNegocio`/`outNegocio` y del código de cada pantalla.
2. **SOAP `.asmx` (ksoap2)** – legado dentro de `ClaseGlobal` (`ValidaUsuario`, `RecuperaDatosUsuarios`, `ActualizaIMEI`); usa `StrictMode.permitAll()`. Falta confirmar si algún flujo aún lo llama.
3. **Experian Perú (Retrofit)** – `service/BackendExperianEndpoint`: OAuth (`iam/oauth2/v1/basic/token`) y historial (`modular/credit-history/v1/hdc/gethistory`); el resultado se reenvía al backend propio en `inNegocio.oDataExperian`.

**Entornos**: `ClaseGlobal.sURLApi` (≈ líneas 33-45) se elige **comentando/descomentando líneas** (desarrollo, producción, nube, local). Todo HTTP en claro. `res/xml/network_security_config.xml` permite cleartext para IPs fijas.

> ⚠️ Antes de generar cualquier APK, confirmar a qué entorno apunta `sURLApi`.

## 5. Base de datos local (Room)

- `AppDatabas`: BD `bd_Negocio`, `version = 51`, ~44 entidades (usuario, roles, catálogos, personas, negocios, solicitudes, verificaciones, aprobaciones, pagos, calendario, kardex, desembolsos, tarifarios, tasación, SBS, Experian…).
- `allowMainThreadQueries()` y `fallbackToDestructiveMigration()`: **un cambio de versión borra los datos locales, incluidos pagos/solicitudes pendientes de envío**. Hay que escribir migraciones reales antes de tocar entidades.
- `exportSchema = true` pero sin `room.schemaLocation` (no se exporta nada).
- Sin SharedPreferences relevantes; la sesión viaja en `ClaseGlobal`. La contraseña se guarda en `eUsuario.sContrasenia` para login offline.

## 6. Convenciones

- Todo en español (identificadores, mensajes, comentarios).
- Notación húngara: `s` string, `n` número, `b` booleano, `c` char/string, `o` objeto, `p` parámetro, `d` fecha (`psCodUsu`, `nCodAge`, `oNegResp`).
- Métodos PascalCase (`LlamaMenuMain`, `ValidaCierre`). Clases mezcladas: activities en minúsculas (`menumain`) y PascalCase (`Login`).
- Prefijos: `e` entidad Room, `d`/`cls` DTO/adapter, `in`/`out`/`i` contrato API, `fra` fragment, `off` modo offline.
- Layouts: `activity_<nombre>.xml`, `fragment_fra*.xml`, `item_*.xml`, `lyt*.xml`. `findViewById` manual (sin ViewBinding).
- Textos de UI casi todos hardcodeados; `strings.xml` solo ~37 entradas.
- Los cambios recientes se marcan con `mdipas` / `TODO`.

## 7. Puntos delicados (leer antes de cambiar)

1. **Secretos en el repo**: credenciales de Experian y datos asociados como constantes al final de `ClaseGlobal.java` (≈ líneas 364-371) y API key de Google Maps en `AndroidManifest.xml` (≈ línea 273). Mover a `local.properties`/`buildConfigField` y **rotarlas**.
2. **Seguridad**: HTTP sin cifrar, cleartext habilitado, `FileProvider` expone todo el almacenamiento externo, contraseña local sin cifrar, `System.exit(0)` como control de acceso.
3. **`abiFilters 'x86','x86_64'`** en `app/build.gradle` mientras las `.so` de ZKTeco en `app/libs` son ARM: un APK en teléfono real podría quedar sin librerías nativas de huella. Confirmar.
4. **IMEI**: en Android 10+ no es accesible; `READ_PRIVILEGED_PHONE_STATE` no se concede a apps normales; hay fallback a ANDROID_ID. El control por dispositivo es frágil.
5. **Archivos enormes**: `EvaluacionNueva` (~3.5k líneas), `solcredpyme` (~2.5k), `menumain` (~2.2k), `solcredpymeexcepcion` (~1.8k), `PagoCredito`, `negocio2`. Duplicados casi idénticos (`Negocio`/`negocio2`, `Consultaexperian`/`Consultaexperian2`) y mucho código comentado.
6. **Hilos**: ~24 `AsyncTask`, 7 `Timer` sin `Service`/WorkManager (la sincronización se detiene en segundo plano), timeouts de 600 s. En `Login.onFailure` hay un bloque inalcanzable tras `if (t instanceof IOException) return;`.
7. **Toolchain obsoleta**: AGP 3.2.0/Gradle 4.6, `compile` obsoleto, **JCenter por HTTP (ya no existe)**: una instalación limpia puede fallar al resolver dependencias.
8. **Higiene del repo**: `.iml` y `app/release/app-release.apk` siguen versionados pese al `.gitignore`; hay 3 `.iml` con nombres distintos.
9. **Sin pruebas** (solo `ExampleInstrumentedTest` de plantilla). Preferir cambios pequeños y verificados en dispositivo; no refactorizar de golpe.

## 8. Pendientes por verificar

- Integración de impresión de recibos (¿existe fuera de `DemoPrint`?).
- Si el SOAP legado sigue en uso.
- Mapa completo `nSolicitud` → pantalla/funcionalidad (conviene documentarlo y empezar por ahí cualquier cambio de API).
- Contenido real de `app-release.apk` respecto a `abiFilters`.
"# credito_movil2" 
