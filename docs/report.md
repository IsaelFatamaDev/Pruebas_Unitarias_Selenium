Informe - Pruebas funcionales y de seguridad

**Objetivo:** Describir paso a paso las pruebas funcionales automatizadas y las comprobaciones de seguridad realizadas sobre la aplicación de usuarios.

**Entorno:**

- Backend: Spring Boot WebFlux (<http://localhost:8080>)
- Frontend: `frontend/index.html` servido en <http://localhost:3000> (por ejemplo con `python3 -m http.server 3000`)

**Pruebas funcionales (Selenium)**

- Script: `tests/selenium_test.py`
- Pasos:
  - Iniciar backend con `mvn spring-boot:run` en `backend`.
  - Servir frontend: `cd frontend && python3 -m http.server 3000`.
  - Ejecutar: `python3 -m venv .venv && . .venv/bin/activate && pip install -r tests/requirements.txt && python3 tests/selenium_test.py`.
- Hallazgos: (incluir capturas aquí)

**Análisis de seguridad**

- Herramienta: OWASP ZAP (o Burp Suite Community)
- Resumen de hallazgos: (incluir capturas y descripción de vulnerabilidades encontradas, si las hubiera)

**Medidas preventivas propuestas**

- Validación y escapado de entradas en servidor y cliente para prevenir XSS.
- Cabeceras de seguridad (CSP, HSTS, X-Content-Type-Options).
- Revisión de CORS y autenticación para endpoints sensibles.

**Conclusiones**

1. Las pruebas automatizadas detectan rápidamente regresiones en funcionalidades críticas.
2. El análisis con ZAP/Burp ayuda a identificar vectores de XSS y configuraciones inseguras.
3. Integrar pruebas de seguridad en el CI mejora la calidad del software.
4. (Añadir la cuarta conclusión del video final)
