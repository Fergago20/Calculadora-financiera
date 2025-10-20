// language: java
package helper;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Conversion {
    // factores: años por unidad
    public static final Map<String, Double> aAnio;
    // factores: unidades por año
    public static final Map<String, Double> desdeAnio;
    // conversiones directas entre unidades
    public static final Map<String, Double> entreUnidades;

    static {
        double DIAS_POR_ANIO = 365.2425; // año exacto promedio
        double DIAS_POR_ANIO_COMERCIAL = 360.0;

        Map<String, Double> a = new HashMap<>();
        // años por unidad
        a.put("anio", 1.0);
        a.put("n", 1.0);

        a.put("sem", 1.0 / 2.0);     // semestre
        a.put("cuat", 1.0 / 3.0);    // cuatrimestre
        a.put("trim", 1.0 / 4.0);    // trimestre
        a.put("bim", 1.0 / 6.0);     // bimestre

        a.put("m", 1.0 / 12.0);      // mes
        a.put("mes", 1.0 / 12.0);

        a.put("d", 1.0 / DIAS_POR_ANIO);
        a.put("dia", 1.0 / DIAS_POR_ANIO);
        a.put("dia360", 1.0 / DIAS_POR_ANIO_COMERCIAL);

        Map<String, Double> desde = new HashMap<>();
        // unidades por año (inversos)
        desde.put("anio", 1.0);
        desde.put("n", 1.0);

        desde.put("sem", 2.0);
        desde.put("cuat", 3.0);
        desde.put("trim", 4.0);
        desde.put("bim", 6.0);

        desde.put("m", 12.0);
        desde.put("mes", 12.0);

        desde.put("d", DIAS_POR_ANIO);
        desde.put("dia", DIAS_POR_ANIO);
        desde.put("dia360", DIAS_POR_ANIO_COMERCIAL);

        aAnio = Collections.unmodifiableMap(a);
        desdeAnio = Collections.unmodifiableMap(desde);

        // 🔁 Conversiones cruzadas comunes
        Map<String, Double> c = new HashMap<>();

        // Meses ↔ otras unidades
        c.put("mesatrim", 1.0 / 3.0);
        c.put("trimames", 3.0);
        c.put("mesacuat", 1.0 / 4.0);
        c.put("cuatames", 4.0);
        c.put("mesasem", 1.0 / 6.0);
        c.put("semames", 6.0);
        c.put("mesabim", 1.0 / 2.0);
        c.put("bimames", 2.0);

        // Trimestres ↔ Semestres, Cuatrimestres
        c.put("trimasem", 1.0 / 2.0);
        c.put("sematrim", 2.0);
        c.put("trimacuat", 3.0 / 4.0);
        c.put("cuatatrim", 4.0 / 3.0);

        // Cuatrimestres ↔ Semestres
        c.put("cuatasem", 2.0 / 3.0);
        c.put("semacuat", 3.0 / 2.0);

        entreUnidades = Collections.unmodifiableMap(c);
    }
}
