---
id: '"Reglas de Kirchhoff"'
aliases:
tags:
date: "Dec 09 2026"
---
## Reglas de Kirchhoff

**Qué es (en simple):** dos reglas de "contabilidad" para circuitos que no se pueden simplificar con serie y paralelo.
- **Regla de los nodos:** la corriente no se acumula en ningún punto. Lo que entra a una unión es lo que sale.
- **Regla de las mallas:** si das una vuelta completa a un lazo y vuelves al punto de partida, el potencial vuelve a ser el mismo. Lo que sube en las baterías es lo que baja en las resistencias.

**Qué nos permite calcular:** las corrientes y voltajes en cualquier circuito con varias baterías y ramas.

**Por qué es importante:** son la herramienta general para analizar circuitos. Se basan en la conservación de la carga y de la energía.

**Cómo se aplica a un objeto:** en un circuito con dos baterías conectadas a una malla de resistencias, se plantea una ecuación por cada nodo y por cada malla, y se resuelve el sistema para las corrientes de cada rama.

**Ecuaciones:**

Regla de los nodos (primera regla):

$$\sum I_{entran} = \sum I_{salen}$$

Regla de las mallas (segunda regla):

$$\sum \Delta V_{lazo} = 0$$

**Convención de signos al recorrer una malla:**

| Elemento | Cómo se recorre | Cambio de potencial |
|---|---|---|
| Batería | del − al + | $+\varepsilon$ |
| Batería | del + al − | $-\varepsilon$ |
| Resistencia | a favor de la corriente | $-I\,R$ |
| Resistencia | contra la corriente | $+I\,R$ |

**Método paso a paso:**
1. Dibuja el circuito y asigna un sentido a la corriente de cada rama (si sale negativa, iba al revés).
2. Plantea la regla de los nodos. Hay $(\text{nodos} - 1)$ ecuaciones independientes.
3. Plantea la regla de las mallas en lazos independientes hasta tener tantas ecuaciones como incógnitas.
4. Resuelve el sistema y **sustituye los valores al final**.
5. Comprueba con el nodo o malla que no usaste.

**Método alternativo (potenciales de nodo):** si el circuito tiene baterías conectadas a un punto de referencia, se toma $V = 0$ en ese punto, se escribe la corriente de cada rama como $I = \dfrac{\Delta V}{R}$ y se aplica la regla de los nodos solo en el nodo desconocido.