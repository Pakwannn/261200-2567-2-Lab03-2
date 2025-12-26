public class Patient {
    private int id ;
    private String name ;
    private int birthYear ;
    private double height ;
    private double weight ;
    private String bloodGroup ;
    private int phoneNumber ;

    public Patient (int DD ,String N , int BT , double HG , double W , String BG , int NM) {
        if (BT > 0 ) {
            this.name = N;
            this.id = DD;
            this.birthYear = BT; }
        if (HG > 0 ) {
            this.height = HG;
        }

        if (W > 0 ) {
            this.weight = W;
        }

        if (BG != null) {
            String bg = BG.toUpperCase();
            if (bg.equals("A") || bg.equals("B") || bg.equals("O") || bg.equals("AB")) {
                this.bloodGroup = BG;
            } else {
                System.out.println("Invalid blood group");
            }
        }

        if (NM > 0) {
            this.phoneNumber = NM;
        }
    }

        public int getId() {
            return this.id ;
        }

        public String getName() {
            return this.name ;
        }

        public int getBirthyear() {
            return this.birthYear ;
        }
        public double getHeight() {
            return this.height ;
        }
        public double getWeight() {
            return this.weight ;
        }
        public int getAge (int currentYear){
            if (currentYear - this.birthYear > 0) {
                return currentYear - this.birthYear ;
            }
            else {
                return 888;
            }
        }

    public double getBMI() {
        if (height <= 0 || weight <= 0) {
            return 0.0;
        }
        double heightInMeter = height / 100.0;
        return weight / (heightInMeter * heightInMeter);
    }

        public void displayDetails(int currentYear) {
            System.out.println("Patient Name: " + name);
            System.out.println("Patient Age: " + getAge(currentYear));
            System.out.println("Patient Height (m): " + height);
            System.out.println("Patient Weight (kg): " + weight);
            System.out.println("Blood Group: " + bloodGroup);
            System.out.println("BMI: " + getBMI());
        }



    }