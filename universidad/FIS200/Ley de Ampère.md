---
id: '"Ley de Ampère"'
aliases:
tags:
date: "Dec 09 2026"
---
## Ley de Ampère

**Qué es (en simple):** es el "atajo" para calcular el campo magnético cuando hay mucha simetría, igual que la ley de Gauss lo es para el campo eléctrico. Se imagina un lazo cerrado alrededor de las corrientes: lo que "circula" el campo magnético a lo largo del lazo depende solo de la corriente total que atraviesa ese lazo.

**Qué nos permite calcular:** el campo de cables rectos gruesos o delgados, solenoides y toroides, sin hacer integrales complicadas.

**Por qué es importante:** es una de las ecuaciones fundamentales del electromagnetismo (ecuaciones de Maxwell) y explica cómo funcionan los electroimanes y los transformadores.

**Cómo se aplica a un objeto:** para un solenoide (un alambre enrollado como resorte), se obtiene que el campo dentro es uniforme y proporcional a la corriente y al número de vueltas por metro. Por eso se usa para fabricar electroimanes.

**Ecuaciones:**

Ley de Ampère:

$$\oint \vec{B}\cdot d\vec{l} = \mu_0\,I_{enc}$$

### Resultados típicos

Cable recto largo (fuera del cable, $r$ = distancia al eje):

$$B = \frac{\mu_0\,I}{2\pi\,r}$$

Cable recto grueso de radio $R$ con corriente uniforme (dentro del cable, $r < R$):

$$B = \frac{\mu_0\,I\,r}{2\pi\,R^2}$$

Solenoide largo ($n = N/L$ vueltas por metro, campo dentro; afuera es casi cero):

$$B = \mu_0\,n\,I = \mu_0\,\frac{N}{L}\,I$$

Toroide ($N$ vueltas, $r$ = distancia al centro del toroide, dentro del anillo):

$$B = \frac{\mu_0\,N\,I}{2\pi\,r}$$

**Idea útil:** para aumentar el campo de un solenoide, se aumenta la corriente o el número de vueltas por metro. Si se coloca un núcleo de hierro dentro, el campo aumenta muchas veces.
