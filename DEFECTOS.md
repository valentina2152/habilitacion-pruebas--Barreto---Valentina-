# Defectos encontrados

Nombre:

## D1

- Datos: Sala DOS_D, 10 boletas, edad 30, THURSDAY, sin silla preferencial.
- Esperado: $96.000. Con 10 boletas hay 2 cortesías y se cobran 8 boletas de $12.000.
- Obtenido: $108.000. Ese total corresponde al cobro de 9 boletas.
- Prueba que lo detecta: Caso C8 de `CalculadoraBoletasTest.calculaElTotalDeLaCompra`.
- Causa probable: El cálculo de cortesías parece contar solo una cortesía cuando se compran 10 boletas.

## D2

- Datos: Sala TRES_D, 2 boletas, edad 60 años, viernes y sin silla preferencial.
- Esperado: $19.200. El descuento del 40 % aplica desde los 60 años.
- Obtenido: $32.000. Se cobraron las dos boletas a precio completo.
- Prueba que lo detecta: Caso C4 de `CalculadoraBoletasTest.calculaElTotalDeLaCompra`.
- Causa probable: La condición del descuento parece pedir una edad mayor que 60 y deja por fuera a quien tiene exactamente 60 años.
