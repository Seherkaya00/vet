package main;

import animal.Animal;
import animal.AnimalIdentity;
import animal.Bird;
import animal.Breed;
import animal.Cat;
import animal.Dog;
import chip.*;
import core.*;
import exception.*;
import medical.*;
import people.*;
import prescription.*;
import appointment.*;
import report.*;
import util.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== LOGIN =====
        LoginManager loginManager = new LoginManager();
        while (true) {
            try {
                System.out.print("Enter username: ");
                String username = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();
                loginManager.login(username, password);
                System.out.println("Login successful!\n");
                break;
            } catch (LoginFailedException e) {
                System.out.println("Login Failed: " + e.getMessage() + ". Try again.");
            }
        }

        // ===== SELECT USER TYPE =====
        int userChoice = 0;
        while (true) {
            try {
                System.out.println("Who is using the system?");
                System.out.println("1. Assistant");
                System.out.println("2. Veterinarian");
                System.out.println("3. Employer");
                System.out.println("4. Pet Owner");
                System.out.print("Enter choice (1-4): ");
                userChoice = Integer.parseInt(sc.nextLine());
                if (userChoice < 1 || userChoice > 4) throw new ValidationException("Invalid choice");
                break;
            } catch (NumberFormatException | ValidationException e) {
                System.out.println("Please enter a valid number between 1 and 4.");
            }
        }

        // ===== CREATE USERS =====
        Assistant assistant = new Assistant("A001", "Ayşe", "ayse@vet.com", "assistpass", "Reception");
        Veterinarian vet = new Veterinarian("V001", "Dr. Ahmet", "ahmet@vet.com", "vetpass", "Surgery");
        PetOwner owner = new PetOwner("P001", "Mehmet", "mehmet@mail.com", "ownerpass");

        // ===== ADD ANIMAL =====
        System.out.println("\n--- Add a new Animal ---");

        Animal animal = null;
        AnimalIdentity identity = null;

        // --- STEP 1: TYPE ---
        int typeChoice = 0;
        while (true) {
            try {
                System.out.println("Select animal type:");
                System.out.println("1. Dog");
                System.out.println("2. Cat");
                System.out.println("3. Bird");
                System.out.print("Enter choice (1-3): ");
                typeChoice = Integer.parseInt(sc.nextLine());
                if (typeChoice < 1 || typeChoice > 3) throw new ValidationException("Invalid animal type");
                break;
            } catch (NumberFormatException | ValidationException e) {
                System.out.println("Please enter 1, 2, or 3.");
            }
        }

        // --- STEP 2: BREED ---
        Breed breed = null;
        while (true) {
            try {
                System.out.println("Select breed:");
                Breed[] breeds = Breed.values();
                int i = 1;
                for (Breed b : breeds) {
                    if ((typeChoice == 1 && (b == Breed.MALTESE_TERRIER || b == Breed.GOLDEN || b == Breed.MIXED)) ||
                            (typeChoice == 2 && (b == Breed.PERSIAN || b == Breed.SIAMESE || b == Breed.MIXED)) ||
                            (typeChoice == 3 && (b == Breed.MIXED))) {
                        System.out.println(i + ". " + b);
                    }
                    i++;
                }
                System.out.print("Enter breed number: ");
                int breedChoice = Integer.parseInt(sc.nextLine());
                if (breedChoice < 1 || breedChoice > Breed.values().length) throw new ValidationException("Invalid breed choice");
                breed = Breed.values()[breedChoice - 1];
                break;
            } catch (NumberFormatException | ValidationException e) {
                System.out.println("Please enter a valid breed number.");
            }
        }

        // --- STEP 3: NAME ---
        String name = null;
        while (true) {
            try {
                System.out.print("Enter animal name: ");
                name = sc.nextLine();
                ValidationUtil.requireNonBlank(name, "Name");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // --- STEP 4: AGE ---
        int age = 0;
        while (true) {
            try {
                System.out.print("Enter age: ");
                age = Integer.parseInt(sc.nextLine());
                if (age < 0) throw new AnimalException("Age cannot be negative!");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            } catch (AnimalException e) {
                System.out.println(e.getMessage());
            }
        }

        // --- STEP 5: WEIGHT ---
        double weight = 0;
        while (true) {
            try {
                System.out.print("Enter weight: ");
                weight = Double.parseDouble(sc.nextLine());
                if (weight <= 0) throw new ValidationException("Weight must be positive");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // Create Animal
        identity = new AnimalIdentity(name, age, weight, breed);
        switch (typeChoice) {
            case 1 -> animal = new Dog(identity);
            case 2 -> animal = new Cat(identity);
            case 3 -> animal = new Bird(identity);
        }
        owner.addAnimal(animal);

        // ===== CHIP =====
        ChipService chipService = new ChipService();
        while (true) {
            try {
                System.out.print("Enter chip ID for the animal: ");
                String chipId = sc.nextLine();
                Chip chip = new Chip(chipId, animal);
                chipService.registerChip(chip.getChipId(), animal);
                System.out.println("Chip registered successfully.");
                break;
            } catch (IllegalArgumentException | ChipException e) {
                System.out.println(e.getMessage());
            }
        }

        // ===== MEDICAL OPERATION =====
        System.out.println("\n--- Select Medical Operation ---");
        System.out.println("1. Checkup (100 $)");
        System.out.println("2. Vaccination (50 $)");
        System.out.println("3. Surgery (500 $)");
        System.out.println("4. Disease Treatment (300 $ + Prescription)");

        int opChoice = 0;
        while (true) {
            try {
                System.out.print("Enter choice (1-4): ");
                opChoice = Integer.parseInt(sc.nextLine());
                if (opChoice < 1 || opChoice > 4) throw new ValidationException("Invalid operation choice");
                break;
            } catch (NumberFormatException | ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        MedicalOperation operation = null;
        switch (opChoice) {
            case 1 -> operation = new Checkup(animal, vet, "Routine Checkup", 100, "Healthy");
            case 2 -> operation = new Vaccination(animal, vet, "Vaccination", 50, "Rabies");
            case 3 -> operation = new Surgery(animal, vet, "Surgery", 500, 60);
            case 4 -> {
                Medicine med = new Medicine("Albadox", "Antibiotic", 200);
                prescripton.Dosage dosage = new prescripton.Dosage(2, 250, "After meals");
                Prescription presc = new Prescription(vet, animal, med, dosage);
                operation = new DiseaseTreatment(animal, vet, "Treatment", 300, "Illness");
                ((DiseaseTreatment) operation).setPrescription(presc);
            }
        }

        animal.getMedicalRecord().addOperation(operation);
        System.out.println("Medical operation added successfully. Cost: " + operation.getCost() + "$");

        // ===== FUTURE OPERATION =====
        FutureOperation futureOp = new FutureOperation("Stitch removal", LocalDate.now().plusDays(5));
        animal.getMedicalRecord().addFutureOperation(futureOp);

        // ===== APPOINTMENT =====
        AppointmentManager appManager = new AppointmentManager();
        Appointment appointment = new Appointment(
                IdGenerator.generate("APP"),
                animal.getIdentity().getName(),
                owner.getId(),
                vet.getId(),
                LocalDate.now().plusDays(1),
                LocalTime.of(10, 0),
                AppointmentStatus.REQUESTED
        );
        try {
            if (!appManager.addAppointment(appointment)) {
                throw new AppointmentException("Appointment conflict!");
            }
        } catch (AppointmentException e) {
            System.out.println(e.getMessage());
        }

        // ===== REPORTS =====
        AnimalHistoryReport animalHistory = new AnimalHistoryReport(animal.getIdentity().getName(), appManager.getAllAppointments());
        OwnerInfoReport ownerReport = new OwnerInfoReport(owner.getId(), appManager.getAllAppointments());
        DailyClinicReport dailyReport = new DailyClinicReport(LocalDate.now(), appManager.getAllAppointments());

        System.out.println("\n===== ANIMAL MEDICAL RECORD =====");
        animal.getMedicalRecord().showHistory();

        System.out.println("\n===== UPCOMING OPERATIONS =====");
        animal.getMedicalRecord().showFuturePlans();

        System.out.println("\n===== ANIMAL HISTORY REPORT =====");
        System.out.println(animalHistory.generate());

        System.out.println("\n===== OWNER REPORT =====");
        System.out.println(ownerReport.generate());

        System.out.println("\n===== DAILY CLINIC REPORT =====");
        System.out.println(dailyReport.generate());

        sc.close();
    }
}