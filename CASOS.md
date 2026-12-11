# Casos de prueba de la calculadora

Nombre:

El esperado sale de las reglas del README, calculado a mano. No lo copie de lo que devuelve el sistema.

| ID | Sala | Cantidad | Edad | Día | Preferencial | Qué prueba | Esperado | Cálculo |
|---|---|---|---|---|---|---|---|---|
| C1 | DOS_D | 2 | 30 | THURSDAY | false | Caso sin descuentos | 24000 | 12.000 x 2 = 24.000 |
| C2 | VIP | 3 | 70 | TUESDAY | false | Adulto mayor | 45000 | 25.000 x 0,60 = 15.000. Luego 15.000 x 3 = 45.000 |
| C3 | TRES_D | 2 | 11 | FRIDAY | false | Descuento para menor de 12 años | 22400 | 16.000 - 4.800 = 11.200 por boleta. Luego 11.200 x 2 = 22.400 |
| C4 | TRES_D | 2 | 60 | FRIDAY | false | Descuento desde los 60 años | 19200 | 16.000 x 2 = 32.000. Se restan 12.800 de descuento y quedan 19.200 |
| C5 | DOS_D | 4 | 30 | WEDNESDAY | false | Descuento del miércoles | 38400 | 12.000 x 0,80 = 9.600 por boleta. Luego 9.600 x 4 = 38.400 |
| C6 | VIP | 1 | 8 | SATURDAY | true | Descuento por edad y silla preferencial | 21500 | 25.000 x 0,70 = 17.500. Luego 17.500 + 4.000 = 21.500 |
| C7 | DOS_D | 5 | 30 | THURSDAY | false | Borde de R5: menor cantidad con 1 cortesía | 48000 | Se compran 5 y se cobran 4. Total: 12.000 x 4 = 48.000 |
| C8 | DOS_D | 10 | 30 | THURSDAY | false | Borde de R5: menor cantidad con 2 cortesías | 96000 | Se compran 10 y se cobran 8. Total: 12.000 x 8 = 96.000 |
| C9 | DOS_D | 2 | 8 | WEDNESDAY | true | Miércoles, descuento por edad y silla preferencial | 21440 | 12.000 x 0,70 = 8.400. Luego 8.400 x 0,80 = 6.720. Total: 6.720 x 2 + 4.000 x 2 = 21.440 
