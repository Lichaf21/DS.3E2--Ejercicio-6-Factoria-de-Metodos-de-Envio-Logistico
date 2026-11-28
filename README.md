# DS.3E2--Ejercicio-6-Factoria-de-Metodos-de-Env-o-Logistico

Explicación y Razonamiento de la Solución

En este ejercicio, una plataforma de comercio electrónico necesita calcular los costos y tiempos de entrega utilizando distintos transportistas (Correo Postal Tradicional, Envío Expreso Privado y Retiro en Sucursal). Para desacoplar el cálculo logístico de la gestión de la orden y permitir validar los datos de destino antes de instanciar el servicio, apliqué el patrón Factory Method.

El razonamiento de la solución fue el siguiente:

* La interfaz (ServicioEnvio): Define los métodos calcularCosto, obtenerTiempoEntregaDias y mostrarDetalles. Gracias a esto, el sistema trata cualquier método de transporte de forma unificada.
* Los productos concretos (CorreoPostalTradicional, EnvioExpresoPrivado y RetiroSucursal): Implementan la interfaz aplicando sus propias fórmulas de cálculo en función del peso en kilogramos, la distancia en kilómetros y los recargos fijos o tiempos de entrega estimados.
* El Creador Abstracto (CreadorEnvio): Declara el método abstracto crearServicioEnvio y el método abstracto validarDestino. Además, incluye el método procesarEnvio que primero valida que los datos geográficos del destino sean acordes a las exigencias del transportista antes de crear e invocar el servicio logístico.
* Las factorías concretas (CreadorCorreoPostal, CreadorEnvioExpreso y CreadorRetiroSucursal): Sobrescriben el método de fábrica para retornar el conector logístico correspondiente y definen las reglas particulares de validación geográfica (por ejemplo, el retiro en sucursal valida que la distancia no supere un radio máximo local).

De este modo, se garantiza un punto de creación dinámico y polimórfico que valida el destino antes de procesar el cálculo del envío.

<img width="811" height="737" alt="image" src="https://github.com/user-attachments/assets/4c911b1e-3e1f-4015-879d-b9c14a667af2" />

<img width="911" height="165" alt="image" src="https://github.com/user-attachments/assets/0f3ca4fa-f1eb-4976-842d-d5a382e194cd" />
