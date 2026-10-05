public class FairDice {
    int dice(){
        double random = Math.random() * 6;
        return (int) Math.ceil(random);
    }
    public static void main(String[] args) {
        System.out.println("Welcome to the world of dice...\n");
        FairDice dc = new FairDice();
        for (int i = 0; i < 10; i++) {
            System.out.println("Your outcome is : " + dc.dice());
        }
    }

}
