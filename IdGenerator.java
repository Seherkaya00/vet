package util;

/**
 * WHY:
 * - Projede birçok yerde ID gerekir (Appointment, Report vb.)
 * - ID üretimini tek yerde toplarsak tekrar (duplication) olmaz.
 * - Konsol projelerinde en pratik yöntem: prefix + timestamp
 */
public final class IdGenerator {

    // Utility class'lar new'lenmesin diye private constructor kullanırız.
    private IdGenerator() {}

    /**
     * Prefix vererek benzersiz bir ID üretir.
     * Örn: "A" -> A-1735680000000
     */

    // currentTimeMillis() metodu benzersiz ıd kullanmak için kullandık
    public static String generate(String prefix) {
        if (prefix == null || prefix.trim().isEmpty()) {
            // Prefix olmazsa raporda/ekranda ID'ler anlamsız olur.
            prefix = "ID";
        }
        return prefix.trim().toUpperCase() + "-" + System.currentTimeMillis();
    }
}
