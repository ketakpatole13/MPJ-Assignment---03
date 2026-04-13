package polymorphism;

// ─── Demo ────────────────────────────────────────────────────────────────────

public class HillStationDemo {

    public static void main(String[] args) {
        HillStation place;

        System.out.println("--- Manali ---");
        place = new Manali();
        place.famousFood();
        place.famousFor();

        System.out.println("\n--- Mussoorie ---");
        place = new Mussoorie();
        place.famousFood();
        place.famousFor();

        System.out.println("\n--- Gulmarg ---");
        place = new Gulmarg();
        place.famousFood();
        place.famousFor();
    }
}

// ─── Parent Class ─────────────────────────────────────────────────────────────

class HillStation {

    void famousFood() {
        System.out.println("Local hill station snacks.");
    }

    void famousFor() {
        System.out.println("Scenic beauty and weather.");
    }
}

// ─── Subclasses ───────────────────────────────────────────────────────────────

class Manali extends HillStation {

    @Override
    void famousFood() {
        System.out.println("Manali is famous for Siddu.");
    }

    @Override
    void famousFor() {
        System.out.println("Manali is famous for Adventure Sports.");
    }
}

class Mussoorie extends HillStation {

    @Override
    void famousFood() {
        System.out.println("Mussoorie is famous for Aloo ke Gutke.");
    }

    @Override
    void famousFor() {
        System.out.println("Mussoorie is famous for Kempty Falls.");
    }
}

class Gulmarg extends HillStation {

    @Override
    void famousFood() {
        System.out.println("Gulmarg is famous for Wazwan.");
    }

    @Override
    void famousFor() {
        System.out.println("Gulmarg is famous for Skiing and Gondola rides.");
    }
}
