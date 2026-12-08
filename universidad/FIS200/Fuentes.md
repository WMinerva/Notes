---
id: '"Fuentes"'
aliases:
tags:
date: "Dec 08 2026"
---

## 18. Ley de Biot-Savart

**Qué es (en simple):** dice cómo una corriente crea campo magnético a su alrededor. Se imagina el cable dividido en pedacitos diminutos; cada pedacito aporta un poquito de campo, y el campo total es la suma de todos los aportes. El campo es más fuerte cerca del cable y se debilita con la distancia.

**Qué nos permite calcular:** el campo magnético que produce una corriente de cualquier forma: un cable recto, una espira circular, un arco.

**Por qué es importante:** es el equivalente magnético de la ley de Coulomb. Permite diseñar electroimanes, bobinas y sensores, y saber qué tan fuerte es el campo a cierta distancia de un cable.

**Cómo se aplica a un objeto:** el cable de una línea eléctrica o una bobina crean un campo a su alrededor, y con esta ley se calcula su valor en un punto cercano.

**Dirección del campo (regla de la mano derecha):** con el pulgar en el sentido de la corriente, los dedos curvados indican cómo "da vueltas" el campo alrededor del cable.

**Ecuaciones:**

Constante de permeabilidad del vacío:

$$\mu_0 = 4\pi\times10^{-7}\ \frac{\text{T·m}}{\text{A}}$$

Ley de Biot-Savart (aporte de un pedacito $d\vec{l}$ de cable, a una distancia $r$ en la dirección $\hat{r}$):

$$d\vec{B} = \frac{\mu_0}{4\pi}\,\frac{I\,d\vec{l}\times\hat{r}}{r^2}$$

Campo total:

$$\vec{B} = \int d\vec{B}$$

### Resultados típicos

Cable recto muy largo (a una distancia $r$):

$$B = \frac{\mu_0\,I}{2\pi\,r}$$

Centro de una espira circular de radio $R$ (con $N$ vueltas):

$$B = \frac{\mu_0\,N\,I}{2R}$$

Sobre el eje de una espira circular (a una distancia $x$ del centro):

$$B = \frac{\mu_0\,I\,R^2}{2\left(R^2 + x^2\right)^{3/2}}$$

Centro de un arco de circunferencia (ángulo $\theta$ en radianes):

$$B = \frac{\mu_0\,I\,\theta}{4\pi\,R}$$

**Idea útil:** el campo del cable recto baja como $1/r$; si duplicas la distancia, el campo se reduce a la mitad. Para varios cables, los campos se suman como vectores (superposición).

---

## 19. Ley de Ampère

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

---

## 20. Fuerza entre dos cables paralelos

**Qué es (en simple):** cada cable crea un campo magnético, y ese campo empuja al otro cable (que también lleva corriente). Resultado: **corrientes en el mismo sentido se atraen** y **corrientes en sentidos contrarios se repelen**.

**Qué nos permite calcular:** la fuerza por cada metro de cable entre dos cables paralelos.

**Por qué es importante:** de aquí se define el amperio: es la corriente que, en dos cables paralelos separados 1 m, produce cierta fuerza por metro. También explica por qué los cables con corrientes muy grandes (cortocircuitos) se sacuden con violencia.

**Cómo se aplica a un objeto:** dos cables de una instalación con corrientes opuestas se repelen; si la corriente es muy grande, la fuerza puede mover los cables.

**Ecuaciones:**

Campo que crea el cable 1 sobre el cable 2 (a una distancia $d$):

$$B_1 = \frac{\mu_0\,I_1}{2\pi\,d}$$

Fuerza sobre una longitud $L$ del cable 2 ($F = I_2\,L\,B_1$):

$$\frac{F}{L} = \frac{\mu_0\,I_1\,I_2}{2\pi\,d}$$

| Corrientes        | Fuerza    |
| ----------------- | --------- |
| Mismo sentido     | Atracción |
| Sentido contrario | Repulsión |