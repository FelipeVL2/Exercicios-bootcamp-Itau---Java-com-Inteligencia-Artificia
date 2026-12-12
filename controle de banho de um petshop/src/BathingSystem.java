public class BathingSystem {

    private boolean clean = true;

    private int water = 30;

    private int shampoo = 10;

    private Pet pet = null;

    public BathingSystem() {

    }

    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o Pet na máquina");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;

        pet.setClean(true);
        System.out.println("O " + pet.getName() + " está limpo");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade de áqua está no máximo");
            return;
        }
        water += 2;
    }

    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("A capacidade de shampoo está no máximo");
            return;
        }
        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;

    }

    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A máquina está suja, limpe-a para colocar outro pet");
            return;
        }
        if (hasPet()) {
            System.out.print("O " + pet.getName() + " está na máquina");
            return;
        }

        this.pet = pet;
        System.out.println("O " + pet.getName() + " entrou para o banho");
    }

    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O " + pet.getName() + " foi tirado da máquina");
        this.pet = null;
    }

    public void washTheMAchine() {
        water -= 3;
        shampoo -= 1;
        this.clean = true;
        System.out.print("A máquina foi limpa");
    }

}