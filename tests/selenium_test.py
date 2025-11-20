from selenium import webdriver
from selenium.webdriver.common.by import By
import time

# Script básico: abrir frontend, llenar formulario, agregar usuario y validar


def main():
    print("=" * 60)
    print("INICIANDO PRUEBA AUTOMATIZADA CON SELENIUM")
    print("=" * 60)

    options = webdriver.ChromeOptions()
    options.add_argument("--headless=new")
    options.add_argument("--no-sandbox")
    options.add_argument("--disable-dev-shm-usage")
    # Selenium 4+ maneja automáticamente el driver
    driver = webdriver.Chrome(options=options)

    try:
        # Paso 1: Abrir página
        print("\n[1] Abriendo página: http://localhost:3000")
        driver.get("http://localhost:3000")
        time.sleep(1)
        print("    ✓ Página cargada correctamente")

        # Paso 2: Verificar usuarios iniciales
        print("\n[2] Verificando usuarios iniciales en la tabla...")
        rows_inicial = driver.find_elements(By.CSS_SELECTOR, "#usersTable tbody tr")
        print(f"    ✓ Usuarios encontrados: {len(rows_inicial)}")
        for i, row in enumerate(rows_inicial, 1):
            cols = row.find_elements(By.TAG_NAME, "td")
            print(
                f"      {i}. {cols[1].text} {cols[2].text} - {cols[3].text} ({cols[4].text}/{cols[5].text})"
            )

        # Paso 3: Llenar formulario
        print("\n[3] Llenando formulario con nuevo usuario...")
        driver.find_element(By.ID, "firstName").send_keys("TestSelenium")
        driver.find_element(By.ID, "lastName").send_keys("AutoUser")
        driver.find_element(By.ID, "email").send_keys("selenium.test@example.com")
        driver.find_element(By.ID, "role").send_keys("ADMIN")
        driver.find_element(By.ID, "status").send_keys("A")
        print("    ✓ Formulario completado")

        # Paso 4: Enviar formulario
        print("\n[4] Enviando formulario (click en botón Agregar)...")
        driver.find_element(By.CSS_SELECTOR, "#userForm button[type=submit]").click()
        time.sleep(1.5)
        print("    ✓ Formulario enviado")

        # Paso 5: Validar que el usuario fue agregado
        print("\n[5] Validando que el usuario fue agregado a la tabla...")
        rows_final = driver.find_elements(By.CSS_SELECTOR, "#usersTable tbody tr")
        emails = [r.find_elements(By.TAG_NAME, "td")[3].text for r in rows_final]

        assert (
            "selenium.test@example.com" in emails
        ), "❌ Usuario no encontrado en la tabla"
        print(f"    ✓ Usuario agregado correctamente!")
        print(f"    ✓ Total de usuarios ahora: {len(rows_final)}")

        # Mostrar usuario agregado
        for row in rows_final:
            cols = row.find_elements(By.TAG_NAME, "td")
            if cols[3].text == "selenium.test@example.com":
                print(
                    f"    ✓ Nuevo usuario: {cols[1].text} {cols[2].text} - {cols[3].text} ({cols[4].text}/{cols[5].text})"
                )

        print("\n" + "=" * 60)
        print("✓ PRUEBA COMPLETADA EXITOSAMENTE")
        print("=" * 60)

    except Exception as e:
        print(f"\n❌ ERROR: {e}")
        raise
    finally:
        driver.quit()


if __name__ == "__main__":
    main()
