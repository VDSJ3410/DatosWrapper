//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Byte
        Byte edad = 25;
        System.out.println("Byte edad = " + edad);
        System.out.println("Byte MAX_VALUE = " + Byte.MAX_VALUE);

        //Short
        Short anio = 2025;
        System.out.println("\nShort año = " + anio);
        System.out.println("Short MIN_VALUE = " + Short.MIN_VALUE);

        //Integer
        Integer poblacionCiudad = 1_500_000;
        System.out.println("\nInteger población ciudad = " + poblacionCiudad);
        System.out.println("Integer parseInt(\"123\") = " + Integer.parseInt("123"));
        System.out.println("Integer toHexString(255) = " + Integer.toHexString(255));

        //Long
        Long poblacionMundial = 8_000_000_000L;
        System.out.println("\nLong población Mundial = " + poblacionMundial);
        System.out.println("Long  compare(100L, 200L) = " + Long.compare(100L, 200L));

        //Float
        Float precio = 99.99f;
        System.out.println("\nFloat precio = " + precio);
        System.out.println("Float isNan(0.0f / 0.0f) = " + Float.isNaN(0.0f / 0.0f));

        //Double
        Double pi = 3.141592653589793;
        System.out.println("\nDouble pi = " + pi);
        System.out.println("Double valueOf(\"2.718\" = " + Double.valueOf("2.718"));

        //Character
        Character inicial = 'C';
        System.out.println("\nCharacter Inicial = " + inicial);
        System.out.println("Character.isLetter('9') = " + Character.isLetter('9'));
        System.out.println("Character.toLowerCase('A') = " + Character.toLowerCase('A'));

        //Boolean
        Boolean esJavaGenial = Boolean.TRUE;
        System.out.println("\nBoolean es Java genial = " + esJavaGenial);
        System.out.println("Boolean.parseBoolean(\"false\" = " + Boolean.parseBoolean("false"));

        // === Operaciones con Wrappers ===
        System.out.println("\n=== Operaciones con Wrappers ===");

        Integer x = 10;
        Integer y = 20;

        //Autoboxing y unboxing
        int suma = x +y;
        System.out.println("Suma (x + y) = " + suma);

        //Comparaciones
        System.out.println("x.compareTo(y) = " + x.compareTo(y));
        System.out.println("x.equals(y) = " + x.equals(y));

        //Conversión tipos
        String str = x.toString();
        System.out.println("x.toString() = " + str);

        int numero = Integer.parseInt("1234");
        System.out.println("Integer.parseInt(\1234\" = " + numero);



    }
}