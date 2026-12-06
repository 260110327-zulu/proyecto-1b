\# Problema 2: Módulo geométrico-vectorial



\## Enunciado



Se requiere desarrollar un programa que calcule la distancia entre dos puntos de un plano cartesiano utilizando sus coordenadas.



Los puntos se representan como:



\- Punto 1: (x1, y1)

\- Punto 2: (x2, y2)



\## Propósito



El propósito del programa es aplicar una fórmula matemática para determinar la distancia entre dos puntos a partir de las coordenadas introducidas por el usuario.



\## Entradas



| Dato | Tipo | Descripción |

|---|---|---|

| X1 | double | Coordenada X del primer punto |

| Y1 | double | Coordenada Y del primer punto |

| X2 | double | Coordenada X del segundo punto |

| Y2 | double | Coordenada Y del segundo punto |



\## Salida



El programa muestra la distancia calculada entre los dos puntos.



\## Procedimiento de solución



1\. Solicitar las coordenadas X1 y Y1 del primer punto.

2\. Solicitar las coordenadas X2 y Y2 del segundo punto.

3\. Calcular la diferencia entre las coordenadas X.

4\. Calcular la diferencia entre las coordenadas Y.

5\. Elevar ambas diferencias al cuadrado.

6\. Sumar ambos resultados.

7\. Obtener la raíz cuadrada de la suma.

8\. Mostrar la distancia calculada.



\## Fórmula utilizada



La distancia entre dos puntos se calcula mediante:



d = √((x2 - x1)² + (y2 - y1)²)



En Java se utiliza:



Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2))



\## Compilación



Desde la carpeta:



problemas/problema-2/src



compilar con:



javac Problema2.java



\## Ejecución



Después de compilar, ejecutar:



java Problema2



El programa solicitará las cuatro coordenadas desde la terminal.



\## Ejemplo



Entradas:



\- X1 = 0

\- Y1 = 0

\- X2 = 3

\- Y2 = 4



Cálculo manual:



d = √((3 - 0)² + (4 - 0)²)



d = √(9 + 16)



d = √25



d = 5



Resultado obtenido al ejecutar el programa:



5.0



\## Casos de prueba



Los diez casos de prueba manuales y sus resultados se encuentran en:



\[pruebas/casos-prueba.md](pruebas/casos-prueba.md)

