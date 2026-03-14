def calcular_total(precio, cantidad):
    """
    Función que calcula el total de la compra.
    Equivalente al método en Java.
    """
    total = precio * cantidad
    return total

# 1. Declaración de variables de prueba
precio_producto = 5.20
cantidad_comprada = 6

# 2. Llamada a la función y almacenamiento del resultado
resultado = calcular_total(precio_producto, cantidad_comprada)

# 3. Mostrar el resultado en consola con formato
print("--- Recibo de Venta ---")
print(f"Precio unitario: ${precio_producto}")
print(f"Cantidad: {cantidad_comprada}")

# Usamos una f-string con :.4f para limitar a 4 decimales
print(f"Total a pagar: ${resultado:.4f}")