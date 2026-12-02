package club.app;
import club.model.*;
public class Main {
    public static void main(String[] args) {
        Membership[] members = new Membership[4];
        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            BasicMembership tina =
                new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected:" + e.getMessage());
        }

        freezeMember(members, "Meera", 20);
        freezeMember(members, "Meera", 15);
        freezeMember(members, "Karan", 30);
        freezeMember(members, "Asha", 10);

        double total = 0;

        for (Membership m : members) {
            total = total + m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf(
            java.util.Locale.US,
            "Total fees: Rs. %.2f%n",
            total
        );
    }

    public static void freezeMember(
        Membership[] members, String name, int days
    ) {

        for (Membership m : members) {

            if (m.getName().equals(name)) {

                if (m instanceof Freezable) {

                    Freezable f = (Freezable) m;

                    try {
                        f.freeze(days);

                        System.out.println(
                            name + ": frozen " +
                            f.getFrozenDays() + " day(s)"
                        );
                    }
                    catch (FreezeLimitException e) {

                        System.out.println(
                            name + ": " + e.getMessage()
                        );
                    }
                }
                else {

                    System.out.println(
                        name + ": freezing not available for " +
                        m.type()
                    );
                }

                break;
            }
        }
    }
}


