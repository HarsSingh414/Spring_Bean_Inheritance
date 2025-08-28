package org.example;

public class Student {

        private String country;
        private int pin;
        private String policy;
        private int sid;
        private String StudentName;


        // Getter and Setter for country
        public String getcountry() {
            return country;
        }

        public void setcountry(String country) {
            this.country = country;
        }

        // Getter and Setter for pin
        public int getPin() {
            return pin;
        }

        public void setPin(int pin) {
            this.pin = pin;
        }

        // Getter and Setter for policy
        public String getPolicy() {
            return policy;
        }

        public void setPolicy(String policy) {
            this.policy = policy;
        }

        // Getter and Setter for eid
        public int getsid() {
            return sid;
        }

        public void setsid(int sid) {
            this.sid = sid;
        }

        // Getter and Setter for employeeName
        public String getStudentName() {
            return StudentName;
        }

        public void setStudentName(String StudentName) {
            this.StudentName = StudentName;
        }

    @Override
    public String toString() {
        return "Student{" +
                "country='" + country + '\'' +
                ", pin=" + pin +
                ", policy='" + policy + '\'' +
                ", sid=" + sid +
                ", StudentName='" + StudentName + '\'' +
                '}';
    }
}
