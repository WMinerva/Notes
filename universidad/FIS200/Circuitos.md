---
id: '"Circuitos"'
aliases:
tags:
date: "Dec 08 2026"
---

# Circuitos de corriente continua

## 11. Fuerza electromotriz (fem) y resistencia interna

**Qué es (en simple):** la fem es el "empujón" que una batería da a las cargas, o sea, el voltaje ideal que tendría sin gastar nada. Pero una batería real tiene una pequeña resistencia dentro de ella (resistencia interna), así que cuando entrega corriente, parte de ese voltaje se pierde adentro y llega menos a los terminales.

**Qué nos permite calcular:**
- El voltaje real que recibe un aparato conectado a una batería.
- Cuánto cae el voltaje cuando la batería entrega mucha corriente.

**Por qué es importante:** explica por qué una batería "se debilita" al exigirle mucha corriente.

**Cómo se aplica a un objeto:** en un auto, al arrancar el motor la batería entrega una corriente muy grande, la pérdida en su resistencia interna aumenta y los faros se atenúan.

**Ecuaciones:**

Voltaje en los terminales de la batería (entregando corriente $I$):

$$\Delta V = \varepsilon - I\,r$$

Corriente en un circuito de un solo lazo con una carga $R$:

$$I = \frac{\varepsilon}{R + r}$$

Potencia entregada por la fem, y su reparto:

$$P_{fem} = \varepsilon\,I = I^2 R + I^2 r$$

**Idea útil:** si hay varias ramas en paralelo conectadas a la batería, la corriente que pasa por $r$ es la **total**, es decir, la suma de las corrientes de todas las ramas.

---

## 12. Resistencias en serie y en paralelo

**Qué es (en simple):**
- **Serie:** las resistencias están una detrás de otra, en un solo camino. La corriente no tiene otra opción y pasa por todas.
- **Paralelo:** las resistencias están en ramas distintas. La corriente se reparte entre los caminos.

**Qué nos permite calcular:** reemplazar un grupo de resistencias por una sola equivalente, para saber cuánta corriente entrega la batería, y luego repartirla.

**Por qué es importante:** casi cualquier circuito sencillo se simplifica así. También explica por qué en una casa los aparatos van en paralelo: cada uno recibe el mismo voltaje y uno apagado no afecta a los demás.

**Cómo se aplica a un objeto:** si una resistencia tiene un atajo (un cable en paralelo con ella), por el atajo pasa casi toda la corriente y la resistencia queda anulada (cortocircuito).

**Ecuaciones:**

**Serie** (misma corriente, los voltajes se suman):

$$R_{eq} = R_1 + R_2 + \cdots$$

**Paralelo** (mismo voltaje, las corrientes se suman):

$$\frac{1}{R_{eq}} = \frac{1}{R_1} + \frac{1}{R_2} + \cdots$$

Casos útiles en paralelo:

$$R_{eq} = \frac{R_1\,R_2}{R_1 + R_2} \quad \text{(dos resistencias)}$$

$$R_{eq} = \frac{R}{N} \quad \text{($N$ resistencias iguales)}$$

| Conexión | Qué es igual | Qué se reparte | $R_{eq}$ |
|---|---|---|---|
| Serie | Corriente $I$ | Voltaje | Mayor que la mayor de todas |
| Paralelo | Voltaje $\Delta V$ | Corriente | Menor que la menor de todas |

> Ojo: es al revés que en los capacitores. En resistencias, la serie suma directo y el paralelo usa inversos.

**Idea útil:** agregar una resistencia en **paralelo** baja la resistencia total y la corriente sube, aunque haya más resistencias. Agregar una en **serie** la sube y la corriente baja.

---

## 13. Reglas de Kirchhoff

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