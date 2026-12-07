
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 3 
- Integrantes:
  - Santiago Conlago 
  - Pablo Montalvo

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | OrderService, además de procesar el pedido, generaba el texto de la factura y armaba y enviaba la notificación de confirmación (con un método público `sendNotification`). | La facturación se trasladó a InvoiceGenerator y la notificación de confirmación a OrderNotifier; OrderService solo coordina el procesamiento. | El formato de las facturas y el contenido o canal de la notificación pueden cambiar sin modificar OrderService. |
| OCP       | DiscountCalculator decidía el porcentaje con un if/else por tipo de cliente: para agregar una nueva política de descuento había que modificar su lógica de cálculo. | Se creó la interfaz DiscountRule (`appliesTo`, `percentage`) con una clase por política (RegularDiscount 5 %, PremiumDiscount 10 %). El descuento VIP 20 % se agregó creando solo VipDiscount y registrándolo en OrderService, sin tocar DiscountCalculator. DiscountCalculator recibe las reglas en su constructor y aplica la primera que corresponda; sin regla aplicable no hay descuento. | Una nueva política se agrega creando una clase y registrándola donde se arma el calculador, sin modificar ni volver a probar la lógica de cálculo de DiscountCalculator. |
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
