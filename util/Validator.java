package actividadTPC.util;

public class Validator {
    public static boolean validarDni(String dni) {
        dni = dni.toUpperCase();
        int numero = Integer.parseInt(dni.substring(0, 8));
        int resto = numero%23;
        String tabla = "TRWAGMYFPDXBNJZSQVHLCKE";
        char letraCorrecta = tabla.charAt(resto);
        return letraCorrecta == dni.charAt(8);
    }
    public static boolean validarCCC(String ccc) {

        int[] pesos = {1,2,4,8,5,10,9,7,3,6};

        // ===== DC1 =====
        String bloque1 = "00" + ccc.substring(0,8);

        int suma1 = 0;
        for (int i = 0; i < 10; i++) {
            suma1 += Character.getNumericValue(bloque1.charAt(i)) * pesos[i];
        }

        int dc1 = 11 - (suma1 % 11);
        if (dc1 == 11) dc1 = 0;
        else if (dc1 == 10) dc1 = 1;

        // ===== DC2 =====
        String bloque2 = ccc.substring(10,20);

        int suma2 = 0;
        for (int i = 0; i < 10; i++) {
            suma2 += Character.getNumericValue(bloque2.charAt(i)) * pesos[i];
        }

        int dc2 = 11 - (suma2 % 11);
        if (dc2 == 11) dc2 = 0;
        else if (dc2 == 10) dc2 = 1;

        // ===== comparar =====
        return dc1 == Character.getNumericValue(ccc.charAt(8)) &&
                dc2 == Character.getNumericValue(ccc.charAt(9));
    }
}
