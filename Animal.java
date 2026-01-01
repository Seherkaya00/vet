package animal;

import medical.MedicalRecord;

public abstract class Animal {

    protected AnimalIdentity identity;
    private MedicalRecord medicalRecord;

    public Animal(AnimalIdentity identity) {
        this.identity = identity;
        this.medicalRecord = new MedicalRecord(); // Tıbbi geçmiş başlatılır
    }

    public AnimalIdentity getIdentity() {
        return identity;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public abstract String getAnimalType();

    public abstract String getName();
}