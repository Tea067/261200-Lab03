//680610750 ทาวิศ มหาวงศ์
public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;                   //cm
    private double weight;                   //kg
    private String bloodtype;                //A B O AB
    private String phoneNumber;

    private boolean validateNamelength (String name){
        return (name.length() <= 30);        //naem should be less than 30 characters
    }
    private boolean validateBloodtype(String bloodtype) {
        return (bloodtype.equals("O") ||
                bloodtype.equals("o") ||
                bloodtype.equals("A") ||
                bloodtype.equals("a") ||
                bloodtype.equals("B") ||
                bloodtype.equals("b") ||
                bloodtype.equals("AB") ||
                bloodtype.equals("ab"));    //reasonable ways to
    }

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodtype, String phoneNumber) {
        this.id = id;
        if (validateNamelength(name))
            this.name = name;
        else
            this.name = "Unknown";

        if (birthYear <= 2026)               //This year 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 160;               //average Thai height

        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 60;                //average weight

        if (validateBloodtype(bloodtype))
            this.bloodtype = bloodtype;
        else
            this.bloodtype = "Unknown";

        this.phoneNumber = phoneNumber;
    }

    public Patient(){ //
        this(999, "Unknown", 2026, 160, 30, "Unknown", "Unknown");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodtype() {
        return bloodtype;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getAge(int currentYear) {
        if (currentYear < birthYear)
            return 0;
        return currentYear - birthYear;
    }

    public double getBMI(){
        double heightInMeters = height / 100;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Bloodtype: " + bloodtype + "\n" +
                "Patient Phone number: " + phoneNumber;
    }
}