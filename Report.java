package report;

/**
 * WHY:
 * - Tüm raporlar bir "sözleşmeye" uysun
 * - Her rapor generate() metodu üretmek zorunda olsun
 * - Polymorphism göstermek için ideal
 */
public interface Report {

    /**
     * Her rapor kendine özgü bir çıktı üretir.
     */
    String generate();
}
