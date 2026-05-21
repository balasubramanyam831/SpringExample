package car.example.setter.injection;

public class Car {
    private Specification specification;

    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    /* This is constrctor so we cooment it and make use of setter at bottom
        public Car(Specification specification) {
            this.specification = specification;
        }
    */
    public void displayDetails(){
        System.out.println("car details :"+specification.toString());
    }
}
