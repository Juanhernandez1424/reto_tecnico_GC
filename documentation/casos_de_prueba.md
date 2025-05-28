# Definición de casos de prueba

### Caso 1: Validar registro exitoso en formulario
- **Nombre del caso**: Completar el formulario con todos los campos
- **Pasos**:
    1. Abrir el formulario de registro.
    2. Ingresar nombre válido.
    3. Ingresar email válido.
    4. Seleccionar un género.
    5. ingresar un número de teléfono válido.
    6. Selección fecha de nacimiento. 
    7. Seleccionar uno o más subjects. 
    8. Seleccionar uno o más hobbies. 
    9. Subir imagen `seguros_bolivar_logo.png`. 
    10. Ingresar una dirección. 
    11. Seleccionar un estado y una ciudad.
    12. Hacer clic en enviar. 
    13. Validar información enviada en formulario.
- **Datos**:
    - Nombre: Juan Pérez
    - Email: juan@demoqa.com
    - Gender: Male
    - Mobile: 3213213211
    - Date of Birth: 19 September 1999
    - Subjects: English
    - Hobbies: Music
    - Imagen: seguros_bolivar_logo.png
    - Dirección: Cl 1 1 1
    - Estado y Ciudad: Rajasthan - Jaipur
- **Resultado esperado**: Se muestra una ventana modal con la información previamente diligenciada.
- **Resultado real**: El sistema permite diligenciar cada uno de los respectivos campos y muestra la ventana modal con la información previamente dada en el formulario

### Caso 2: Validar registro exitoso en formulario con campos obligatorios
- **Nombre del caso**: Validar que no permita enviar el formulario con campos obligatorios vacíos
- **Pasos**:
    1. Abrir el formulario de registro.
    2. Dar click en Submit y verificar los campos obligatorios.
    3. Ingresar nombre válido.
    4. Seleccionar un género.
    5. Ingresar un número de teléfono válido. 
    6. Hacer clic en enviar. 
    7. Validar información enviada en formulario
- **Datos**:
    - Nombre: Juan Pérez
    - Gender: Male
    - Mobile: 3213213211
- **Resultado esperado**: Se muestra una ventana modal con la información previamente diligenciada.
- **Resultado real**: El sistema permite diligenciar los campos obligatorios y hacer envío del formulario sin la necesidad de completar el resto de campos

### Caso 3: Validar límite del campo mobile
- **Nombre del caso**: Validar que no permita enviar el formulario con campos obligatorios vacíos
- **Pasos**:
    1. Abrir el formulario de registro. 
    2. Ingresar un número de teléfono con cantidad de caracteres menor a 10.
    3. Ingresar un número de teléfono con cantidad de caracteres mayor a 10.
    4. Ingresar un número de teléfono con cantidad de caracteres exacta a 10.
- **Datos**:
    - Mobile menor: 321
    - Mobile mayor: 321321321321321
    - Mobile: 3213213211
- **Resultado esperado**: Se muestra una ventana modal con la información previamente diligenciada.
- **Resultado real**: El sistema valida correctamente el campo de Mobile

### Caso 4: Validar formato de correo campo Email
- **Nombre del caso**: Validar correo incorrecto en el campo   de email
- **Pasos**:
    1. Abrir el formulario de registro.
    2. Ingresar un correo con formato incorrecto.
    3. Hacer click Submit y verificar error en el campo.
    4. Ingresar un correo válido y verificar que el campo se vea aceptado.
- **Datos**:
    - Correo incorrecto: asd@asd
    - Correo correcto: juan@demoqa.com
- **Resultado esperado**: No permite realizar envío del formulario con el formato incorrecto en el campo Email.
- **Resultado real**: El sistema valida correctamente el campo Email.

### Caso 5: Validar combinación de opciones
- **Nombre del caso**: Realizar combinación de selección de opciones
- **Pasos**:
    1. Abrir el formulario de registro.
    2. Seleccionar un género y dos hobbies.
    3. Seleccionar un género y tres hobbies.
    4. Intentar hacer selección de dos o más géneros.
- **Datos**:
    - Géneros: Male, Female, Other
    - Hobbies: Sports, Reading, Music
- **Resultado esperado**: Permite realizar la combinación de opciones.
- **Resultado real**: El sistema permite realizar la combinación de opciones y sólo permite seleccionar un género a la vez.

### Caso 6: Validar selección múltiple de Subjects
- **Nombre del caso**: Seleccionar varias opciones en el campo Subjects
- **Pasos**:
    1. Abrir el formulario de registro.
    2. Seleccionar dos o más opciones en el campo Subjects.
    3. Eliminar una o más opciones seleccionadas 
- **Datos**:
    - Subjects: English, Maths, Arts
- **Resultado esperado**: Permite realizar la selección de múltiples subjects.
- **Resultado real**: El sistema permite realizar la selección de múltiples subjects y luego eliminar alguno ya registrado.