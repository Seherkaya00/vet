package animal;

// Hayvanın kimlik kartı gibidir
public class AnimalIdentity {

    private String name;
    private int age;
    private double weight;
    private Breed breed;

    public AnimalIdentity(String name, int age, double weight, Breed breed) {

        // YAŞ KONTROLÜ
        if (age < 0) {
            System.out.println("Yaş negatif olamaz!");
            this.age = 0; // default değer
        } else {
            this.age = age;
        }

        this.name = name;
        this.weight = weight;
        this.breed = breed;
    }

    // Kimlik bilgileri tek seferde oluşturulur
    // Hayvan kimliği sonradan parçalanmaz
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
