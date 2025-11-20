Guía breve: análisis con OWASP ZAP (Community)

1) Preparación

- Instalar OWASP ZAP desde <https://www.zaproxy.org/>
- Iniciar ZAP y configurar proxy si se desea.

2) Escaneo manual básico

- Con la aplicación en ejecución (backend en <http://localhost:8080> y frontend servido en <http://localhost:3000>), abrir ZAP y usar el navegador interno para interactuar con la app (añadir usuarios, editar).
- En "Sites" seleccionar el host y ejecutar 'Attack -> Active Scan' para probar vulnerabilidades comunes.

3) Comprobaciones a buscar

- XSS reflejado en parámetros (formularios)
- Inyección de comandos/SQL (si hubiera persistencia)
- Configuraciones inseguras (CORS, cabeceras de seguridad)

4) Exportar resultados

- Guardar el report (HTML) y capturas de pantalla de los hallazgos.

Alternativa: Burp Suite Community — similar flujo pero requiere configurar proxy del navegador a Burp.
