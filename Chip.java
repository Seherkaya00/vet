package chip;

import animal.Animal;

public class Chip {
    // Bir hayvana takılan mikroçipi temsil eder
    // Her çip benzersiz bir numaraya sahiptir

    private String chipId;
    private Animal animal;

    public Chip(String chipId, Animal animal) {

        // ❌ Chip numarası boş olamaz
        if (chipId == null || chipId.isEmpty()) {
            throw new IllegalArgumentException("Chip ID boş olamaz!");
        }

        // ❌ Chip hayvansız olamaz
        if (animal == null) {
            throw new IllegalArgumentException("Chip bir hayvana ait olmalıdır!");
        }

        this.chipId = chipId;
        this.animal = animal;
    }

    public String getChipId() {
        return chipId;
    }

    public Animal getAnimal() {
        return animal;
    }
}