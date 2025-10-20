package helper;

public class ConversionCompuesta {
    public static Double ConvertirCompuesto(String abreviatura1,
                                           String abreviatura2,
                                           float tasa) {
        Double m1 = Conversion.desdeAnio.get(abreviatura1);
        Double m2 = Conversion.desdeAnio.get(abreviatura2);
        return m1*(Math.pow((1+tasa/m2),(m2/m1))-1);
    }
}
