public class Driver {
    public static void main(String[] args) {
        Driver driver = new Driver();

        Docter d = new Docter();
        d.docterName = "Ashok";
        d.docterAge = 35;
        driver.printDocter(d);
    }
    void printDocter(Docter d){
        System.out.println(d.docterName+" "+d.docterAge);
    }
}
