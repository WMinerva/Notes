---
id: '"Magnetismo"'
aliases:
tags:
date: "Dec 08 2026"
---

# Magnetismo

## 15. Campo magnético

**Qué es (en simple):** así como una carga crea un campo eléctrico a su alrededor, las **cargas en movimiento** (corrientes) y los imanes crean un campo magnético. Es una zona de influencia que empuja a otras cargas **que se están moviendo**: una carga quieta no siente ninguna fuerza magnética.

**Qué nos permite calcular:** la fuerza que siente una partícula cargada o un cable con corriente cuando está dentro de un campo magnético, y la trayectoria que sigue la partícula.

**Por qué es importante:**
- Es la base de los motores eléctricos, generadores, altavoces, discos duros y resonancias magnéticas.
- Permite guiar y medir partículas (aceleradores, espectrómetros de masas, tubos de imagen antiguos).
- Explica por qué la Tierra desvía las partículas del viento solar (auroras).

**Diferencia clave con el campo eléctrico:**
- El campo eléctrico empuja **en la dirección del campo**.
- El campo magnético empuja **de lado**: la fuerza es perpendicular tanto al campo como a la velocidad. Por eso **no realiza trabajo** y no cambia la rapidez de la partícula, solo su dirección.

**Unidades:** el campo magnético se mide en tesla ($\text{T}$).

$$1\ \text{T} = 1\ \frac{\text{N}}{\text{A·m}} \qquad\qquad 1\ \text{gauss} = 10^{-4}\ \text{T}$$

**Ley de Gauss del magnetismo:** las líneas del campo magnético son lazos cerrados (no existen cargas magnéticas aisladas, como "polos norte" sueltos):

$$\oint \vec{B}\cdot d\vec{A} = 0$$

---

## 16. Fuerza magnética sobre una carga en movimiento

**Qué es (en simple):** una carga que se mueve dentro de un campo magnético recibe un empujón lateral. La dirección se halla con la **regla de la mano derecha**: dedos en la dirección de $\vec{v}$, se giran hacia $\vec{B}$, y el pulgar indica la fuerza (si la carga es positiva; si es negativa, la fuerza va al revés).

**Qué nos permite calcular:** cuánta fuerza siente una partícula y cómo se desvía.

**Cómo se aplica a un objeto:** un electrón disparado dentro de un campo magnético uniforme describe un círculo. Midiendo el radio se pueden calcular su velocidad o su masa.

**Ecuaciones:**

Fuerza magnética:

$$\vec{F} = q\,\vec{v}\times\vec{B}$$

$$F = |q|\,v\,B\,\sin\theta$$

($\theta$ es el ángulo entre $\vec{v}$ y $\vec{B}$. Si $\theta = 0$ o $180^\circ$, no hay fuerza. Si $\theta = 90^\circ$, la fuerza es máxima.)

Fuerza total (campo eléctrico y magnético juntos, fuerza de Lorentz):

$$\vec{F} = q\left(\vec{E} + \vec{v}\times\vec{B}\right)$$

### Movimiento circular de una partícula

Cuando $\vec{v}\perp\vec{B}$, la fuerza magnética actúa como fuerza centrípeta ($qvB = mv^2/r$) y la partícula describe una circunferencia:

$$r = \frac{m\,v}{|q|\,B}$$

Velocidad angular, frecuencia y período:

$$\omega = \frac{|q|\,B}{m} \qquad\qquad f = \frac{|q|\,B}{2\pi\,m} \qquad\qquad T = \frac{2\pi\,m}{|q|\,B}$$

**Idea útil:** el período **no depende de la velocidad**. Una partícula más rápida describe un círculo más grande, pero tarda el mismo tiempo en dar la vuelta (principio del ciclotrón).

Si $\vec{v}$ tiene una componente paralela a $\vec{B}$, la trayectoria es una **hélice**: círculo en el plano perpendicular y avance uniforme a lo largo del campo.

Energía cinética de una partícula acelerada previamente por un voltaje $\Delta V$:

$$q\,\Delta V = \tfrac{1}{2}\,m\,v^2$$

### Aplicaciones

**Selector de velocidades** (campos $\vec{E}$ y $\vec{B}$ perpendiculares): solo pasan en línea recta las partículas cuya fuerza eléctrica y magnética se cancelan.

$$q\,E = q\,v\,B \qquad\Rightarrow\qquad v = \frac{E}{B}$$

**Espectrómetro de masas:** separa partículas por su masa, porque cada una describe un círculo de distinto radio.

$$\frac{m}{q} = \frac{r\,B}{v}$$

**Efecto Hall:** al pasar corriente por una lámina dentro de un campo magnético, los portadores se desvían hacia un lado y aparece un voltaje transversal. Sirve para medir campos magnéticos y saber el signo y la densidad de los portadores ($t$ es el espesor de la lámina en la dirección del campo).

$$\Delta V_H = \frac{I\,B}{n\,q\,t}$$

---

## 17. Fuerza magnética sobre un cable con corriente

**Qué es (en simple):** una corriente es un montón de cargas en movimiento, así que un cable con corriente dentro de un campo magnético también recibe un empujón lateral. Es la fuerza que hace girar los motores eléctricos.

**Qué nos permite calcular:** la fuerza sobre un cable recto o curvo, y el giro (torque) sobre una espira.

**Por qué es importante:** es el principio del motor eléctrico, del altavoz y de los medidores de aguja (galvanómetros).

**Cómo se aplica a un objeto:** en un motor, una espira con corriente dentro de un imán gira porque la fuerza sobre sus dos lados opuestos es contraria y produce un torque.

**Ecuaciones:**

Cable recto de longitud $L$ en campo uniforme:

$$\vec{F} = I\,\vec{L}\times\vec{B} \qquad\qquad F = I\,L\,B\,\sin\theta$$

Para un cable de forma cualquiera:

$$d\vec{F} = I\,d\vec{l}\times\vec{B}$$

### Torque sobre una espira

Una espira plana de área $A$, con $N$ vueltas y corriente $I$, se comporta como un pequeño imán. Su **momento magnético** es:

$$\mu = N\,I\,A$$

Torque sobre la espira (con $\theta$ el ángulo entre $\vec{\mu}$ y $\vec{B}$):

$$\vec{\tau} = \vec{\mu}\times\vec{B} \qquad\qquad \tau = N\,I\,A\,B\,\sin\theta$$

Energía potencial de la espira (mínima cuando $\vec{\mu}$ está alineado con $\vec{B}$):

$$U = -\vec{\mu}\cdot\vec{B}$$

**Idea útil:** la espira gira hasta alinear su momento magnético con el campo. Para que el motor siga girando, se invierte la corriente cada media vuelta (conmutador).