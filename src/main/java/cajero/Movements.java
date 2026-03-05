package cajero;

public class Movements {

            // Attributes
            private String dateTime;
            private String concept;
            private float value;
            private float resultingBalance;

            // Constructors
            public Movements() {}

            public Movements(String dateTime, String concept, float value, float resultingBalance) {
                this.dateTime = dateTime;
                this.concept = concept;
                this.value = value;
                this.resultingBalance = resultingBalance;
            }

            // Getters And Setters
            public String getDateTime() {
                return dateTime;
            }
            public void setDateTime(String dateTime) {
                this.dateTime = dateTime;
            }

            public String getConcept() {
                return concept;
            }
            public void setConcept(String concept) {
                this.concept = concept;
            }

            public float getValue() {
                return value;
            }
            public void setValue(float value) {
                this.value = value;
            }

            public float getResultingBalance() {
                return resultingBalance;
            }
            public void setResultingBalance(float resultingBalance) {
                this.resultingBalance = resultingBalance;
            }
        }
