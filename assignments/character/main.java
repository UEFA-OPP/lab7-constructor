public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.getName());
        System.out.println(s1.getAge());

        Student s2 = new Student("Tuya");
        Student s3 = new Student("Enkh", 25);
        System.out.println(s2.getName() + " " + s2.getAge());
        System.out.println(s3.getName() + " " + s3.getAge());

        BankAccount acc = new BankAccount(null, -100);
        System.out.println(acc.getOwner() + " dans: " + acc.getBalance());
        acc.deposit(50);
        System.out.println("Orlogo daraa: " + acc.getBalance());

        Product p1 = new Product("Phone", 999.99);
        Product p2 = new Product("Tablet", 450, "10 inch delgets");
        System.out.println(p1.getName() + " " + p1.getPrice());
        System.out.println(p2.getName() + " " + p2.getPrice() + " " + p2.getDescription());

        Student s = new Student("Nara", 19);
        System.out.println("Getter ashiglaj ner: " + s.getName());
    }
}