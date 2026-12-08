---
id: '"Induccion"'
aliases:
tags:
date: Dec 08 2026
---

# Inducción electromagnética

## 21. Flujo magnético

**Qué es (en simple):** el flujo magnético mide cuánto campo magnético atraviesa una superficie, como cuánta lluvia cae dentro de un aro. Depende de tres cosas: qué tan fuerte es el campo, qué tan grande es el área y cómo está inclinada la superficie respecto al campo.

**Qué nos permite calcular:** la cantidad de campo que pasa por una espira o bobina. Es la cantidad que, al cambiar, genera corriente (ley de Faraday).

**Ecuaciones:**

$$\Phi_B = \int \vec{B}\cdot d\vec{A}$$

Campo uniforme y superficie plana ($\theta$ es el ángulo entre $\vec{B}$ y la **normal** al área):

$$\Phi_B = B\,A\cos\theta$$

**Unidades:** $1\ \text{Wb} = 1\ \text{T·m}^2$ (weber).

**Idea útil:** el flujo es máximo cuando el campo es perpendicular al plano de la espira ($\theta = 0$) y es cero cuando el campo es paralelo a ella ($\theta = 90^\circ$).

---

## 22. Ley de Faraday

**Qué es (en simple):** si el flujo magnético que atraviesa una espira **cambia**, aparece un voltaje (fem inducida) en ella, y si la espira está cerrada, circula una corriente. Lo que importa es el **cambio**: un imán quieto dentro de una bobina no produce nada, pero uno que se mueve sí.

**Qué nos permite calcular:** el voltaje y la corriente que se inducen cuando cambia el campo, el área o la orientación de una espira.

**Por qué es importante:** es la base de los generadores eléctricos, transformadores, micrófonos, cargadores inalámbricos, frenos magnéticos y lectores de tarjetas.

**Cómo se aplica a un objeto:** en una central eléctrica, una bobina gira dentro de un campo magnético. Al girar, el flujo cambia continuamente y se produce el voltaje que llega a las casas.

**Hay tres formas de cambiar el flujo:**
- Cambiar la intensidad del campo $B$.
- Cambiar el área $A$ de la espira.
- Cambiar el ángulo $\theta$ (girar la espira).

**Ecuaciones:**

Ley de Faraday (bobina de $N$ vueltas):

$$\varepsilon = -N\,\frac{d\Phi_B}{dt}$$

Si el cambio es uniforme:

$$\varepsilon = -N\,\frac{\Delta\Phi_B}{\Delta t}$$

Corriente inducida en una espira de resistencia $R$:

$$I = \frac{|\varepsilon|}{R}$$

Carga total que circula por la espira al cambiar el flujo (no depende de qué tan rápido ocurre el cambio):

$$Q = \frac{N\,|\Delta\Phi_B|}{R}$$

---

## 23. Ley de Lenz

**Qué es (en simple):** dice **hacia dónde** va la corriente inducida (el signo menos de Faraday). La corriente inducida siempre se opone al cambio que la produce, como si el sistema "se resistiera" a que lo modifiquen.

**Cómo se usa (método):**
1. Fíjate en cómo cambia el flujo original (aumenta o disminuye).
2. La espira intenta contrarrestarlo: crea un campo inducido que **se opone al cambio**.
   - Si el flujo **aumenta**, el campo inducido apunta en **contra** del campo original.
   - Si el flujo **disminuye**, el campo inducido apunta en el **mismo sentido** que el original.
3. Con la regla de la mano derecha, halla el sentido de la corriente que produce ese campo.

**Por qué es importante:** garantiza la conservación de la energía. Si la corriente inducida ayudara al cambio, se generaría energía de la nada. Por eso hay que **hacer trabajo** para mover un imán dentro de una bobina o para girar un generador.

**Ejemplo:** al acercar el polo norte de un imán a una espira, el flujo hacia ella aumenta. La espira crea un campo que lo empuja de vuelta, es decir, se comporta como si tuviera un polo norte del lado del imán y lo repele.

---

## 24. fem de movimiento

**Qué es (en simple):** si mueves un conductor dentro de un campo magnético, sus cargas libres sienten la fuerza magnética y se acumulan en los extremos, creando un voltaje. Es lo que pasa en una varilla metálica que se desliza sobre unos rieles dentro de un campo.

**Qué nos permite calcular:** el voltaje generado entre los extremos de una varilla que se mueve, y la corriente que pasa si forma parte de un circuito cerrado.

**Cómo se aplica a un objeto:** un avión que vuela a través del campo magnético terrestre tiene una pequeña diferencia de voltaje entre las puntas de sus alas. Una varilla que se desliza sobre rieles conectados a una resistencia produce una corriente.

**Ecuaciones:**

Varilla de longitud $L$ que se mueve con velocidad $v$, perpendicular al campo:

$$\varepsilon = B\,L\,v$$

Si la velocidad forma un ángulo $\theta$ con el campo:

$$\varepsilon = B\,L\,v\sin\theta$$

Corriente en un circuito con resistencia $R$:

$$I = \frac{B\,L\,v}{R}$$

Fuerza magnética que se opone al movimiento (hay que empujar con esa misma fuerza para mantener $v$ constante):

$$F = I\,L\,B = \frac{B^2\,L^2\,v}{R}$$

Potencia mecánica que se convierte en eléctrica (la que se disipa en la resistencia):

$$P = F\,v = \frac{B^2\,L^2\,v^2}{R} = \frac{\varepsilon^2}{R}$$

---

## 25. Generadores y campo eléctrico inducido

### Generador de corriente alterna

**Qué es (en simple):** una bobina que gira con rapidez constante dentro de un campo magnético. Como el flujo cambia de forma periódica, el voltaje es una onda sinusoidal que cambia de signo (corriente alterna).

**Ecuaciones:**

Flujo y fem con $\theta = \omega t$ (bobina de $N$ vueltas, área $A$):

$$\Phi_B = B\,A\cos(\omega t)$$

$$\varepsilon(t) = N\,B\,A\,\omega\,\sin(\omega t)$$

Voltaje máximo:

$$\varepsilon_{max} = N\,B\,A\,\omega \qquad\qquad \omega = 2\pi f$$

**Idea útil:** más vueltas, más campo, más área o más velocidad de giro dan más voltaje.

### Campo eléctrico inducido

**Qué es (en simple):** un campo magnético que cambia en el tiempo crea un campo eléctrico, aunque no haya cargas. Ese campo eléctrico "gira" alrededor del campo magnético y es el que empuja las cargas en la espira. Este campo, a diferencia del electrostático, forma lazos cerrados.

**Ecuación:**

$$\oint \vec{E}\cdot d\vec{l} = -\frac{d\Phi_B}{dt}$$

### Corrientes de Foucault (parásitas)

**Qué es (en simple):** cuando un trozo de metal macizo atraviesa un campo magnético que cambia, se inducen corrientes circulares dentro de él. Estas corrientes se oponen al cambio (ley de Lenz) y calientan el metal.

**Aplicaciones:**
- **Estufas de inducción:** calientan la olla directamente con esas corrientes.
- **Frenos magnéticos:** frenan trenes y montañas rusas sin contacto.
- **Detectores de metales.**
- **Problema a evitar:** en transformadores y motores se usan núcleos hechos de láminas aisladas para reducir esas corrientes y las pérdidas de calor.