SISTEMA DE GESTIÓN DE TURNOS MÉDICOS

DESCRIPCIÓN DEL PROYECTO

Este es un sistema desarrollado en Java que permite gestionar turnos médicos entre pacientes y médicos. El sistema tiene tres tipos de usuarios: administradores, médicos y pacientes, cada uno con diferentes permisos y funcionalidades.

OBJETIVO

El objetivo principal del sistema es facilitar la gestión de turnos médicos, permitiendo que los pacientes puedan solicitar turnos con médicos disponibles, y que los administradores y médicos puedan gestionar la agenda de turnos de manera eficiente.

TIPOS DE USUARIOS

Administrador
El administrador tiene acceso completo al sistema y puede:
- Registrar nuevos pacientes en el sistema
- Registrar nuevos médicos en el sistema
- Ver todos los turnos del sistema
- Ver la lista de todos los pacientes
- Ver la lista de todos los médicos
- Cancelar cualquier turno del sistema

Médico
Los médicos pueden:
- Ver sus turnos asignados (los turnos que tienen con pacientes)
- Ver todos los turnos del sistema
- Ver la lista de pacientes

Paciente
Los pacientes pueden:
- Solicitar turnos con médicos disponibles
- Ver sus propios turnos activos
- Cancelar sus propios turnos
- Ver la lista de médicos disponibles

ESTRUCTURA DEL SISTEMA

El sistema está compuesto por las siguientes clases principales:

Clases de Personas:
- Persona: Clase base que contiene datos comunes (nombre, DNI, teléfono, email, contraseña)
- Paciente: Extiende Persona, incluye historia clínica
- Medico: Extiende Persona, incluye especialidad y matrícula

Clases de Gestión:
- Turno: Representa un turno médico con fecha, hora, paciente y médico
- Agenda: Gestiona la lista de todos los turnos
- Sistema: Clase principal que coordina todo el sistema

Clases de Servicio:
- AutenticacionService: Maneja el inicio de sesión y registro
- GestorTurnos: Gestiona las operaciones relacionadas con turnos
- GestorPersonas: Gestiona las operaciones relacionadas con pacientes y médicos
- MenuService: Muestra los menús según el tipo de usuario

FUNCIONALIDADES PRINCIPALES

Registro de Usuarios

El sistema permite registrar nuevos pacientes. Durante el registro se validan todos los datos:
- El nombre no puede estar vacío
- El DNI debe tener entre 6 y 9 dígitos numéricos y no puede estar duplicado
- El teléfono debe tener un formato válido
- El email debe tener un formato válido
- La contraseña debe tener al menos 6 caracteres y debe confirmarse

Solicitud de Turnos

Cuando un paciente solicita un turno:
1. Se muestra la lista de médicos disponibles
2. El paciente selecciona un médico ingresando su DNI
3. El paciente ingresa la fecha (formato DD/MM/AAAA)
4. El paciente ingresa la hora (formato HH:MM)
5. El sistema valida que:
   - La fecha sea válida y no sea pasada
   - La hora sea válida (formato correcto)
   - El médico no tenga otro turno en esa fecha y hora
   - El paciente no tenga otro turno en esa fecha y hora

Validaciones del Sistema

El sistema incluye múltiples validaciones para asegurar la integridad de los datos:

Validaciones de Registro:
- DNI único (no puede estar duplicado)
- Formato correcto de email
- Formato correcto de teléfono
- Contraseña con mínimo de caracteres

Validaciones de Turnos:
- Fecha válida y no pasada
- Hora válida en formato 24 horas
- No permite turnos duplicados para el mismo médico o paciente

Validaciones de Autenticación:
- Máximo 3 intentos para iniciar sesión
- Validación de formato de DNI antes de autenticar

USUARIOS DE PRUEBA

El sistema incluye usuarios de prueba que se cargan automáticamente al iniciar. Las credenciales se muestran al intentar iniciar sesión:

Administrador:
- DNI: 00000000
- Contraseña: admin123

Médicos:
- Médico 1: DNI 12345678, Contraseña: medico123, Especialidad: Cardiología
- Médico 2: DNI 87654321, Contraseña: medico456, Especialidad: Pediatría

Pacientes:
- Paciente 1: DNI 11111111, Contraseña: paciente123
- Paciente 2: DNI 22222222, Contraseña: paciente456

CÓMO USAR EL SISTEMA

Iniciar el Sistema

1. Compilar todos los archivos Java: javac *.java
2. Ejecutar el programa: java Main
3. Se cargarán automáticamente los datos de prueba

Iniciar Sesión

1. Seleccionar la opción "1. Iniciar Sesión"
2. Se mostrarán los datos de prueba para referencia
3. Ingresar DNI y contraseña
4. El sistema mostrará el menú correspondiente según el tipo de usuario

Registrar un Nuevo Paciente

1. Seleccionar "2. Registrarse (Nuevo Paciente)"
2. Completar el formulario con todos los datos requeridos
3. El sistema validará cada campo
4. Se generará automáticamente una historia clínica
5. Una vez registrado, se puede iniciar sesión

Solicitar un Turno (Paciente)

1. Iniciar sesión como paciente
2. Seleccionar "1. Solicitar Turno"
3. Ver la lista de médicos y seleccionar uno ingresando su DNI
4. Ingresar la fecha en formato DD/MM/AAAA
5. Ingresar la hora en formato HH:MM
6. El sistema validará y creará el turno si no hay conflictos



LIMITACIONES ACTUALES

- Los datos no se guardan entre ejecuciones (se pierden al cerrar el programa)
- No hay interfaz gráfica (solo consola)
- Las contraseñas se almacenan en texto plano
- No se pueden editar datos de pacientes o médicos después de registrarlos
- Las historias clínicas son solo números de identificación, no contienen información médica real
- No hay gestión de horarios de disponibilidad de médicos

MEJORAS FUTURAS SUGERIDAS

1. Panel de Administración: Permitir editar datos de pacientes y médicos
2. Historias Clínicas Reales: Sistema completo para registrar diagnósticos, tratamientos y evolución de pacientes
3. Gestión de Horarios: Permitir definir horarios de trabajo de médicos y validar turnos según disponibilidad
4. Persistencia de Datos: Guardar información en archivos o base de datos
5. Interfaz Gráfica: Desarrollar una interfaz visual más amigable
6. Seguridad: Encriptar contraseñas y mejorar la seguridad del sistema
7. Reportes: Generar reportes y estadísticas del sistema
8. Notificaciones: Enviar recordatorios de turnos a pacientes



