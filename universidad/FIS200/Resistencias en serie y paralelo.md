---
id: '"Resistencias en serie y paralelo"'
aliases:
tags:
date: "Dec 09 2026"
---
## Resistencias en serie y en paralelo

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
