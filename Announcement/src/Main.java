//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Announcement bmwAnnouncement = new Announcement(
                "BMW i4, 83.9 kWh, 2024 il, 22 800 km",
                65000.0,
                "Baku",
                "BMW",
                "F30",
                2023,
                "Liftbek",
                "Black",
                "83.9 kWh / 536 a.g. / Elektro",
                22800,
                "Auto",
                "Tam",
                true,
                4,
                "New"
        );
        System.out.println(bmwAnnouncement);

        Announcement chevroletCobalt = new Announcement(
                "Chevrolet Cobalt, 1.5 L, 2026 il, yeni",
                23000.0,
                "Baku",
                "Chevrolet",
                "Cobalt",
                2026,
                "Sedan",
                "White",
                "1.5 L / 106 a.g. / Benzin",
                0,
                "Auto",
                "On",
                true,
                5,
                "Vurugu yoxdur!");

        System.out.println(chevroletCobalt);

    }

}
