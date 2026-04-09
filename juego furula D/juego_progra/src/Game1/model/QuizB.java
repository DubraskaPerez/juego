package Game1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;



public class QuizB {
   

    private static final Map<String, List<QuizQuestion>> QUESTIONS = Map.of(

        "Electrico", List.of(
            new QuizQuestion(
                "Un computador se apaga solo sin previo aviso. Cual es la causa mas probable?",
                List.of(
                    "La pantalla esta sucia",
                    "Falla en la fuente de poder o sobrecalentamiento",
                    "El teclado tiene polvo",
                    "El mouse no funciona"
                ),
                1
            ),
            new QuizQuestion(
                "Al enchufar un dispositivo, el disyuntor salta de inmediato. Que indica esto?",
                List.of(
                    "El cable es muy largo",
                    "Hay un cortocircuito o sobrecarga en el circuito",
                    "Falta aceite en el motor",
                    "El dispositivo necesita WiFi"
                ),
                1
            ),
            new QuizQuestion(
                "Las luces del laboratorio parpadean constantemente. Que se debe revisar primero?",
                List.of(
                    "El color de las paredes",
                    "Las conexiones electricas y el voltaje de entrada",
                    "La temperatura del aire",
                    "El nivel de agua"
                ),
                1
            ),
            new QuizQuestion(
                "Un computador enciende pero no da imagen en el monitor. Que revisarias primero?",
                List.of(
                    "El color del gabinete",
                    "El cable de video y la tarjeta grafica",
                    "El mouse inalambrico",
                    "La velocidad del internet"
                ),
                1
            ),
            new QuizQuestion(
                "Que componente protege los equipos electricos ante subidas de voltaje?",
                List.of(
                    "La impresora",
                    "El regulador de voltaje o UPS",
                    "El ventilador de techo",
                    "El cable HDMI"
                ),
                1
            )
        ),

        "Seguridad", List.of(
            new QuizQuestion(
                "Las camaras de seguridad dejan de grabar aunque tienen electricidad. Cual es la causa?",
                List.of(
                    "Hace demasiado calor afuera",
                    "El disco duro de almacenamiento esta lleno o danado",
                    "Las camaras son de mal color",
                    "Falta pintura en las paredes"
                ),
                1
            ),
            new QuizQuestion(
                "El sistema de control de acceso no reconoce las tarjetas. Que revisarias?",
                List.of(
                    "El color de las tarjetas",
                    "El lector, el software y la base de datos de usuarios",
                    "La velocidad del ascensor",
                    "El menu del comedor"
                ),
                1
            ),
            new QuizQuestion(
                "Una alarma contra incendios se activa sin haber fuego. Que puede estar causando esto?",
                List.of(
                    "Alguien dejo una ventana abierta",
                    "El sensor esta sucio o hay humo de cocina cerca",
                    "El edificio es muy alto",
                    "La alarma es demasiado nueva"
                ),
                1
            ),
            new QuizQuestion(
                "Que significa que un sistema de seguridad muestre luz roja fija en el panel?",
                List.of(
                    "Todo funciona perfectamente",
                    "Hay una zona en alerta o una falla detectada",
                    "Necesita mas decoracion",
                    "La bateria sobra"
                ),
                1
            ),
            new QuizQuestion(
                "El servidor de seguridad se reinicia solo cada hora. Que sospecharias?",
                List.of(
                    "Que el edificio tiene muchos pisos",
                    "Sobrecalentamiento o falla de software en el servidor",
                    "Que hay mucho trafico afuera",
                    "Que el vigilante llego tarde"
                ),
                1
            )
        ),

        "Laboratorio", List.of(
            new QuizQuestion(
                "Un computador del laboratorio se congela constantemente. Cual es la razon mas probable?",
                List.of(
                    "El monitor es muy grande",
                    "RAM insuficiente o un proceso consumiendo todos los recursos",
                    "El teclado tiene letras borradas",
                    "El cable de red es azul"
                ),
                1
            ),
            new QuizQuestion(
                "Los equipos del lab generan interferencia en los computadores cercanos. Que se instala?",
                List.of(
                    "Mas mesas de trabajo",
                    "Blindaje electromagnetico o filtros de interferencia",
                    "Ventanas mas grandes",
                    "Mas sillas ergonomicas"
                ),
                1
            ),
            new QuizQuestion(
                "Un equipo de laboratorio muestra error de temperatura fuera de rango. Que haces primero?",
                List.of(
                    "Apagar todas las luces",
                    "Revisar el sistema de ventilacion y el sensor de temperatura",
                    "Cambiar el idioma del equipo",
                    "Llamar al director"
                ),
                1
            ),
            new QuizQuestion(
                "El software de analisis arroja resultados inconsistentes. Cual es la causa mas comun?",
                List.of(
                    "El software es de color oscuro",
                    "Datos de calibracion desactualizados o corrupcion en la base de datos",
                    "El laboratorio tiene muchas ventanas",
                    "El tecnico es zurdo"
                ),
                1
            ),
            new QuizQuestion(
                "Que se debe hacer antes de reparar un equipo electrico de alta tension?",
                List.of(
                    "Encender mas luces",
                    "Desconectar la energia y verificar que no haya carga residual",
                    "Agregar mas cables",
                    "Esperar a que llueva"
                ),
                1
            )
        ),

        "Aulas", List.of(
            new QuizQuestion(
                "El proyector del aula muestra la imagen con colores incorrectos. Que revisarias?",
                List.of(
                    "El color de la pared",
                    "El cable de conexion y la configuracion de color del proyector",
                    "La temperatura del salon",
                    "El horario de clases"
                ),
                1
            ),
            new QuizQuestion(
                "El sistema de audio del aula produce un zumbido constante. Cual es la causa mas frecuente?",
                List.of(
                    "Los estudiantes hablan mucho",
                    "Bucle de tierra o interferencia electrica en el sistema de audio",
                    "Las sillas son incomodas",
                    "El pizarron es verde"
                ),
                1
            ),
            new QuizQuestion(
                "Los computadores se conectan al WiFi pero no cargan paginas web. Que revisarias?",
                List.of(
                    "El color de los computadores",
                    "La configuracion DNS, el router o el firewall del colegio",
                    "El tamano de las mesas",
                    "El numero de estudiantes"
                ),
                1
            ),
            new QuizQuestion(
                "La pantalla interactiva responde con retraso al tacto. Que puede estar fallando?",
                List.of(
                    "El marcador es muy grueso",
                    "El driver del panel tactil o la calibracion del dispositivo",
                    "La pintura de la pared",
                    "El aire acondicionado"
                ),
                1
            ),
            new QuizQuestion(
                "Que herramienta usarias para diagnosticar por que un computador arranca muy lento?",
                List.of(
                    "Una regla",
                    "El administrador de tareas o un software de diagnostico del sistema",
                    "Un cuaderno",
                    "Un borrador"
                ),
                1
            )
        ),

        "Techo", List.of(
            new QuizQuestion(
                "Hay una filtracion de agua en el techo cerca de un panel electrico. Que haces primero?",
                List.of(
                    "Poner un balde y seguir trabajando",
                    "Cortar la energia del area y aislar la zona antes de reparar",
                    "Pintar el techo de nuevo",
                    "Abrir mas ventanas"
                ),
                1
            ),
            new QuizQuestion(
                "Las antenas del techo generan interferencia en los equipos del piso inferior. Que harias?",
                List.of(
                    "Quitar todas las antenas",
                    "Reorientar las antenas y agregar filtros de frecuencia",
                    "Cambiar el color del techo",
                    "Poner mas mesas abajo"
                ),
                1
            ),
            new QuizQuestion(
                "El sistema solar del techo no genera suficiente energia en un dia soleado. Que revisarias?",
                List.of(
                    "Si el sol es suficientemente redondo",
                    "Los paneles por suciedad, sombra o falla en el inversor",
                    "El color de los cables",
                    "La cantidad de nubes del mes pasado"
                ),
                1
            ),
            new QuizQuestion(
                "Se detecta corrosion en las estructuras metalicas del techo. Que tratamiento se aplica?",
                List.of(
                    "Agua con jabon y esperar",
                    "Limpiar, aplicar convertidor de oxido y pintura anticorrosiva",
                    "Soplar con aire",
                    "Pintar encima sin limpiar"
                ),
                1
            ),
            new QuizQuestion(
                "Cual es el mayor riesgo de dejar cables expuestos en el techo de un edificio?",
                List.of(
                    "Que se vean feos",
                    "Cortocircuito por lluvia, electrocucion o incendio",
                    "Que atraigan pajaros bonitos",
                    "Que el edificio crezca mas"
                ),
                1
            )
        )
    );

    private static final List<QuizQuestion> DEFAULT_QUESTIONS = List.of(
        new QuizQuestion(
            "Un equipo deja de funcionar de repente. Cual es el primer paso de diagnostico?",
            List.of(
                "Golpearlo suavemente",
                "Verificar la alimentacion electrica y conexiones basicas",
                "Llamar a alguien a quejarse",
                "Ignorarlo y usar otro"
            ),
            1
        ),
        new QuizQuestion(
            "Que significa el termino diagnostico en mantenimiento de equipos?",
            List.of(
                "Decorar el equipo",
                "Identificar la causa raiz de una falla",
                "Comprar un equipo nuevo",
                "Apagar y encender repetidamente"
            ),
            1
        ),
        new QuizQuestion(
            "Cual es la mejor practica antes de reparar cualquier equipo electronico?",
            List.of(
                "Encenderlo al maximo",
                "Desconectarlo de la corriente y usar proteccion antiestatica",
                "Abrirlo de inmediato",
                "Llenarlo de lubricante"
            ),
            1
        )
    );

    private QuizB() {}

    public static List<QuizQuestion> getQuestionsForZone(String zoneName) {
        List<QuizQuestion> pool = QUESTIONS.getOrDefault(zoneName, DEFAULT_QUESTIONS);
        List<QuizQuestion> shuffled = new ArrayList<>(pool);
        Collections.shuffle(shuffled);
        return shuffled.subList(0, Math.min(3, shuffled.size()));
    }
}
    

