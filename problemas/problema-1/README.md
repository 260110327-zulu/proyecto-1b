\# Problema 1: Módulo financiero-lógico



\## Enunciado



Se requiere desarrollar un programa que determine el porcentaje de impuesto que debe aplicarse al precio de un producto utilizando dos condiciones:



\- Si el usuario es estudiante acreditado.

\- Si el producto pertenece al catálogo educativo.



El impuesto se determina de la siguiente manera:



\- Si ambas condiciones son verdaderas, se aplica un 0 % de impuesto.

\- Si solamente una condición es verdadera, se aplica un 8 % de impuesto.

\- Si ambas condiciones son falsas, se aplica un 16 % de impuesto.



\## Propósito



El propósito del programa es utilizar operaciones lógicas y estructuras condicionales para determinar automáticamente el impuesto correspondiente y calcular el precio total del producto.



\## Entradas



El programa solicita los siguientes datos:



| Dato | Tipo | Valores |

|---|---|---|

| Estudiante acreditado | boolean | true / false |

| Producto del catálogo educativo | boolean | true / false |

| Precio del producto | double | Valor numérico |



\## Salidas



El programa muestra:



\- El porcentaje de impuesto aplicado.

\- El precio total después de aplicar el impuesto correspondiente.



\## Procedimiento de solución



1\. Solicitar si el usuario es estudiante acreditado.

2\. Solicitar si el producto pertenece al catálogo educativo.

3\. Solicitar el precio del producto.

4\. Evaluar las dos condiciones.

5\. Si ambas son verdaderas, mantener el precio original.

6\. Si solamente una es verdadera, multiplicar el precio por 1.08.

7\. Si ambas son falsas, multiplicar el precio por 1.16.

8\. Mostrar el impuesto aplicado y el total calculado.



\## Lógica utilizada



Las condiciones principales son:



\- estudiante \&\& productoEducativo: impuesto del 0 %.

\- estudiante || productoEducativo: impuesto del 8 %.

\- Si ninguna condición es verdadera: impuesto del 16 %.



\## Compilación



Desde la carpeta:



problemas/problema-1/src



compilar con:



javac Problema1.java



\## Ejecución



Después de compilar, ejecutar:



java Problema1



El programa solicitará los datos desde la terminal.



\## Ejemplo



Entradas:



\- Estudiante acreditado: true

\- Producto del catálogo educativo: false

\- Precio: 8000



Cálculo:



8000 × 1.08 = 8640



Resultado esperado:



\- Impuesto aplicado: 8 %

\- Total: 8640.0



\## Casos de prueba



Los diez casos de prueba manuales y sus resultados se encuentran en:



\[pruebas/casos-prueba.md](pruebas/casos-prueba.md)

