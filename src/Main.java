public class Main {
    public static void main(String[] args) {
        Weapon weapon1 = new Weapon(WeaponType.coldWeapons, "Булава");
        Weapon weapon2 = new Weapon(WeaponType.fireArms, "Револьвер");
        Weapon weapon3 = new Weapon(WeaponType.throwingWeapons, "Арбалет");


        Boss boss = new Boss(850, 250, "Air", weapon1);
        System.out.println(" Главный босс: " + boss.bossInfo());


        Skeleton skeleton1 = new Skeleton(500, 300, "Fire", weapon3, 20);
        Skeleton skeleton2 = new Skeleton(300, 500, "Water", weapon3, 25);

        System.out.println(" Cкелет 1: " + skeleton1.skeletonInfo());
        System.out.println(" Скелет 2: " + skeleton2.skeletonInfo());
    }
}
