---
id: '"Corriente y densidad de corriente"'
aliases:
tags:
date: "Dec 07 2026"
---
# Corriente eléctrica

## 7. Corriente y densidad de corriente

**Qué es (en simple):** la corriente es el "caudal" de carga que pasa por un cable, igual que el caudal de agua en una tubería. Se mide contando cuánta carga cruza una sección del cable cada segundo.

**Qué nos permite calcular:**
- Cuánta carga pasa por un cable en cierto tiempo.
- Qué tan "apretada" va la corriente en un cable (densidad de corriente): la misma corriente en un cable más delgado es más intensa.
- Qué tan rápido se mueven realmente los electrones dentro del metal.

**Por qué es importante:** la corriente es lo que realmente hace funcionar los aparatos, y la densidad de corriente indica si un cable aguanta o se sobrecalienta.

**Cómo se aplica a un objeto:** en un cable de cobre, los electrones se mueven muy lento (velocidad de arrastre del orden de mm/s o menos), pero el efecto se transmite casi instantáneamente porque todos los electrones empujan a la vez, como al abrir una llave en una manguera llena de agua.

**Ecuaciones:**

Corriente:

$$I = \frac{dQ}{dt} \qquad\Rightarrow\qquad I = \frac{Q}{t} \ \text{(si es constante)}$$

Densidad de corriente (corriente por unidad de área):

$$J = \frac{I}{A}$$

Velocidad de arrastre ($n$ = electrones por metro cúbico, $q$ = carga de cada portador):

$$I = n\,q\,A\,v_d \qquad\Rightarrow\qquad J = n\,q\,v_d$$

**Unidades:** $1\ \text{A} = 1\ \text{C/s}$. La densidad de corriente se mide en $\text{A/m}^2$.

**Convención:** el sentido de la corriente se toma como el del movimiento de cargas **positivas**, es decir, contrario al movimiento real de los electrones.

**Idea útil:** si el cable se hace más delgado y la corriente es la misma, $v_d$ aumenta.

---

## 8. Resistencia y resistividad

**Qué es (en simple):** la resistencia mide cuánto "estorba" un objeto al paso de la corriente. Un cable largo y delgado estorba más que uno corto y grueso, igual que una tubería larga y angosta ofrece más resistencia al agua.

**Qué nos permite calcular:** la resistencia de un cable o alambre a partir de su material y su forma.

**Por qué es importante:** decide cuánta corriente pasa por un aparato, cuánto calor se produce en un cable y de qué grosor deben ser los cables de una instalación.

**Cómo se aplica a un objeto:** para fabricar un alambre con cierta resistencia usando una masa fija de metal, se usa la masa y la densidad para hallar el volumen, y luego se despeja longitud y diámetro (como en los ejercicios del alambre de cobre y de plata).

**Ecuaciones:**

Resistencia de un conductor uniforme (longitud $L$, área $A$, resistividad $\rho$):

$$R = \rho\,\frac{L}{A}$$

Resistividad (propiedad del material) y su inversa, la conductividad:

$$\rho = \frac{1}{\sigma}$$

Resistencia por unidad de longitud:

$$\frac{R}{L} = \frac{\rho}{A}$$

Volumen y masa de un alambre (para problemas con masa fija):

$$V = A\,L = \frac{m}{\rho_m}$$

**Unidades:** $R$ en ohmios ($\Omega$), $\rho$ en $\Omega\cdot\text{m}$.

### Efecto de la temperatura

En los metales, al calentarse aumenta la resistencia, porque los átomos vibran más y estorban a los electrones. En los semiconductores pasa lo contrario.

$$\rho = \rho_0\left[1 + \alpha\,(T - T_0)\right]$$

$$R = R_0\left[1 + \alpha\,(T - T_0)\right]$$

- $\alpha$: coeficiente de temperatura del material ($^\circ\text{C}^{-1}$)
- $T_0$: temperatura de referencia, normalmente $20\,^\circ\text{C}$

---

## 9. Ley de Ohm

**Qué es (en simple):** en muchos materiales, si duplicas el voltaje, la corriente también se duplica. La resistencia es la constante que relaciona ambos.

**Qué nos permite calcular:** la corriente que pasa por un aparato conociendo su resistencia y el voltaje, o cualquiera de las tres cantidades si se conocen las otras dos.

**Por qué es importante:** es la ecuación más usada en circuitos y la base para analizar cualquier circuito sencillo.

**Cómo se aplica a un objeto:** si conectas una bombilla de resistencia conocida a un enchufe, sabes cuánta corriente pasa. También sirve para saber si un cable soporta un aparato.

**Ecuaciones:**

$$\Delta V = I\,R \qquad\Rightarrow\qquad R = \frac{\Delta V}{I}$$

Forma microscópica (con campo eléctrico $E$ dentro del material):

$$\vec{J} = \sigma\,\vec{E}$$

**Material óhmico vs. no óhmico:**
- **Óhmico:** $R$ es constante y la gráfica $I$ contra $\Delta V$ es una recta (metales a temperatura constante).
- **No óhmico:** $R$ cambia con el voltaje o la corriente y la gráfica es una curva (diodos, semiconductores, filamento de bombilla).

**Idea útil:** si al duplicar $\Delta V$ la corriente cambia en un factor distinto de 2, el conductor no es óhmico.

---

## 10. Potencia eléctrica y energía

**Qué es (en simple):** la potencia indica qué tan rápido un aparato transforma energía eléctrica en otra forma (luz, calor, movimiento). Un aparato de más watts consume más energía por segundo.

**Qué nos permite calcular:**
- La corriente que consume un aparato a partir de su potencia.
- Cuánta energía gasta en cierto tiempo y cuánto cuesta.
- Cuánto calor genera una resistencia.

**Por qué es importante:** sirve para dimensionar cables y cortacircuitos, comparar aparatos (como una lámpara incandescente y una ahorradora) y calcular la factura de electricidad.

**Cómo se aplica a un objeto:** un tostador de 750 W conectado a 120 V consume $750/120 \approx 6.25\ \text{A}$. Si varios aparatos se conectan en paralelo, sus corrientes se suman y el cortacircuitos puede dispararse.

**Ecuaciones:**

Potencia:

$$P = I\,\Delta V$$

Con la ley de Ohm, otras dos formas muy usadas:

$$P = I^2 R = \frac{(\Delta V)^2}{R}$$

Energía consumida en un tiempo $t$:

$$E = P\,t$$

Costo:

$$\text{Costo} = E\,[\text{kWh}] \times \text{tarifa}$$

Ahorro porcentual entre dos aparatos de igual uso:

$$\text{Ahorro} = \frac{P_2 - P_1}{P_2}\times 100\,\%$$

**Unidades:** $1\ \text{W} = 1\ \text{J/s}$ y $1\ \text{kWh} = 3.6\times10^6\ \text{J}$.

**Idea útil:** para pasar de W y horas a kWh, divide la potencia entre 1000 y multiplica por las horas.