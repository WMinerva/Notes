---
id: '"Circuitos de corriente alterna"'
aliases:
tags:
date: "Dec 09 2026"
---
# Circuitos de corriente alterna (CA)

## 33. Corriente alterna y valores rms(root-mean-square)

**Qué es (en simple):** en la corriente alterna, el voltaje y la corriente cambian de sentido de forma periódica, siguiendo una onda sinusoidal. Es la que llega a las casas (60 Hz en unos países y 50 Hz en otros). Como el valor cambia todo el tiempo, se usa un valor "equivalente" llamado **rms**: el que produciría el mismo calentamiento que una corriente continua.

**Qué nos permite calcular:** el voltaje y la corriente "efectivos" de un enchufe y la potencia real que consume un aparato.

**Por qué es importante:** cuando se dice que un enchufe es de $120\ \text{V}$, ese es el valor **rms**. El valor máximo es mayor.

**Ecuaciones:**

Voltaje y corriente instantáneos:

$$v(t) = V_{max}\sin(\omega t) \qquad\qquad i(t) = I_{max}\sin(\omega t - \phi)$$

$$\omega = 2\pi f \qquad\qquad T = \frac{1}{f}$$

Valores rms:

$$V_{rms} = \frac{V_{max}}{\sqrt{2}} \qquad\qquad I_{rms} = \frac{I_{max}}{\sqrt{2}}$$

Potencia promedio en una resistencia:

$$P_{prom} = I_{rms}^2\,R = \frac{V_{rms}^2}{R}$$

**Ejemplo:** $V_{rms} = 120\ \text{V}$ corresponde a $V_{max} = 120\sqrt{2} \approx 170\ \text{V}$.

---

## 34. Circuito LC (oscilaciones)

**Qué es (en simple):** un capacitor cargado conectado a un inductor. La energía "va y viene": el capacitor se descarga y la corriente carga el campo magnético de la bobina, luego la bobina vuelve a cargar el capacitor al revés, y así sucesivamente. Es como un péndulo o un resorte, pero eléctrico.

**Qué nos permite calcular:** la frecuencia a la que oscila el circuito, y cuánta carga o corriente hay en cada instante.

**Por qué es importante:** es la base de los circuitos que **sintonizan** una frecuencia, como las radios, y de los osciladores.

**Ecuaciones:**

Frecuencia angular y frecuencia de oscilación:

$$\omega = \frac{1}{\sqrt{L\,C}} \qquad\qquad f = \frac{1}{2\pi\sqrt{L\,C}}$$

Carga y corriente (el capacitor parte con carga máxima $Q_{max}$):

$$q(t) = Q_{max}\cos(\omega t) \qquad\qquad i(t) = -\omega\,Q_{max}\sin(\omega t)$$

Energía total (se conserva, solo cambia de lugar):

$$U = \frac{q^2}{2C} + \tfrac{1}{2}\,L\,i^2 = \frac{Q_{max}^2}{2C} = \tfrac{1}{2}\,L\,I_{max}^2$$

**Idea útil:** cuando el capacitor tiene toda la energía, la corriente es cero. Cuando la bobina tiene toda la energía, el capacitor está descargado.

**Con resistencia (circuito RLC sin fuente):** la resistencia disipa energía y las oscilaciones se van apagando.

---

## 35. Elementos en corriente alterna

**Qué es (en simple):** en CA, cada elemento responde distinto según la frecuencia. La resistencia siempre se comporta igual, pero la bobina y el capacitor ofrecen una "oposición" que depende de la frecuencia, llamada **reactancia**.

| Elemento | Oposición | Relación de fase |
|---|---|---|
| Resistencia | $R$ | Voltaje y corriente **en fase** |
| Inductor | Reactancia inductiva $X_L$ | El voltaje **adelanta** a la corriente $90^\circ$ |
| Capacitor | Reactancia capacitiva $X_C$ | La corriente **adelanta** al voltaje $90^\circ$ |

**Ecuaciones:**

$$X_L = \omega\,L = 2\pi f\,L \qquad\qquad X_C = \frac{1}{\omega\,C} = \frac{1}{2\pi f\,C}$$

Ley de Ohm para cada elemento (con valores máximos o rms, pero no mezclados):

$$V_R = I\,R \qquad\qquad V_L = I\,X_L \qquad\qquad V_C = I\,X_C$$

**Unidades:** las reactancias se miden en ohmios ($\Omega$).

**Cómo se comportan según la frecuencia:**
- **Inductor:** frecuencia alta → $X_L$ grande (bloquea la CA). Frecuencia cero (CC) → se comporta como un cable.
- **Capacitor:** frecuencia alta → $X_C$ pequeña (deja pasar la CA). Frecuencia cero (CC) → se comporta como un circuito abierto.

**Regla para recordar la fase:** "**ELI** the **ICE** man".
- **ELI:** en el inductor ($L$), el voltaje ($E$) adelanta a la corriente ($I$).
- **ICE:** en el capacitor ($C$), la corriente ($I$) adelanta al voltaje ($E$).

---

## 36. Circuito RLC en serie

**Qué es (en simple):** resistencia, bobina y capacitor conectados en serie a una fuente de CA. Como las caídas de voltaje en cada elemento no están en fase, **no se suman como números simples**, sino como vectores (fasores). La oposición total se llama **impedancia**.

**Qué nos permite calcular:** la corriente que pasa por el circuito, el desfase entre voltaje y corriente, y el voltaje en cada elemento.

**Por qué es importante:** casi todos los circuitos reales de CA (motores, filtros, radios) se pueden modelar así.

**Ecuaciones:**

Impedancia:

$$Z = \sqrt{R^2 + \left(X_L - X_C\right)^2}$$

Corriente (con valores máximos o rms, siempre los mismos en ambos lados):

$$I = \frac{V}{Z}$$

Ángulo de fase entre el voltaje de la fuente y la corriente:

$$\tan\phi = \frac{X_L - X_C}{R}$$

Voltaje total (suma como vectores, no como números):

$$V = \sqrt{V_R^2 + \left(V_L - V_C\right)^2}$$

**Interpretación del ángulo $\phi$:**

| Condición | Resultado |
|---|---|
| $X_L > X_C$ | $\phi > 0$: circuito inductivo (el voltaje adelanta a la corriente) |
| $X_C > X_L$ | $\phi < 0$: circuito capacitivo (la corriente adelanta al voltaje) |
| $X_L = X_C$ | $\phi = 0$: circuito en resonancia |

**Idea útil:** los voltajes en el inductor y en el capacitor están desfasados $180^\circ$ entre sí, por eso se **restan**. Es posible que $V_L$ o $V_C$ sean mayores que el voltaje de la fuente.

---

## 37. Resonancia

**Qué es (en simple):** a cierta frecuencia, el efecto de la bobina y el del capacitor se cancelan, y el circuito solo "siente" la resistencia. La corriente alcanza su valor **máximo**. Es como empujar un columpio justo al ritmo adecuado: con poco esfuerzo, el movimiento crece mucho.

**Qué nos permite calcular:** la frecuencia a la que el circuito responde mejor.

**Por qué es importante:** es el principio de la sintonización de radios y TV: se ajusta $L$ o $C$ para que el circuito resuene a la frecuencia de la estación deseada y se "ignoren" las demás.

**Ecuaciones:**

Condición de resonancia:

$$X_L = X_C$$

Frecuencia de resonancia (es la misma que la del circuito LC):

$$\omega_0 = \frac{1}{\sqrt{L\,C}} \qquad\qquad f_0 = \frac{1}{2\pi\sqrt{L\,C}}$$

En resonancia:

$$Z = R \qquad\qquad I_{max} = \frac{V}{R} \qquad\qquad \phi = 0$$

Factor de calidad (qué tan "afilada" es la resonancia: mayor $Q$ = más selectiva):

$$Q = \frac{\omega_0\,L}{R} = \frac{1}{\omega_0\,C\,R}$$

---

## 38. Potencia en circuitos de CA

**Qué es (en simple):** en CA, no toda la potencia entregada por la fuente se convierte en trabajo útil. Parte va y viene entre la fuente y los elementos reactivos (bobina y capacitor). Solo la **resistencia** consume potencia de verdad. El **factor de potencia** indica qué fracción de la potencia es realmente útil.

**Qué nos permite calcular:** la potencia real que consume un circuito de CA.

**Por qué es importante:** un factor de potencia bajo significa que la red eléctrica transporta más corriente de la necesaria, con pérdidas de calor en los cables. Por eso las industrias corrigen el factor de potencia de sus motores con capacitores.

**Ecuaciones:**

Potencia promedio:

$$P_{prom} = I_{rms}\,V_{rms}\cos\phi$$

Factor de potencia:

$$\cos\phi = \frac{R}{Z}$$

Como solo la resistencia disipa energía:

$$P_{prom} = I_{rms}^2\,R$$

**Casos extremos:**
- Solo resistencia: $\phi = 0$, $\cos\phi = 1$ (toda la potencia es útil).
- Solo bobina o solo capacitor: $\phi = \pm 90^\circ$, $\cos\phi = 0$ (la potencia promedio es cero).
- Resonancia: $\cos\phi = 1$.