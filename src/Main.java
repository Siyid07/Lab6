//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
            Scanner in = new Scanner(System.in);
            double gallons = 0;
            double mpg = 0;
            double pricePerGallon = 0;

            boolean done;

            // Gallons
            done = false;
            do {
                System.out.print("Enter gallons in tank: ");
                if (in.hasNextDouble()) {
                    gallons = in.nextDouble();
                    in.nextLine();
                    done = true;
                } else {
                    System.out.println("Invalid input.");
                    in.nextLine();
                }
            } while (!done);

            // MPG
            done = false;
            do {
                System.out.print("Enter miles per gallon: ");
                if (in.hasNextDouble()) {
                    mpg = in.nextDouble();
                    in.nextLine();
                    done = true;
                } else {
                    System.out.println("Invalid input.");
                    in.nextLine();
                }
            } while (!done);

            // Price
            done = false;
            do {
                System.out.print("Enter price per gallon: ");
                if (in.hasNextDouble()) {
                    pricePerGallon = in.nextDouble();
                    in.nextLine();
                    done = true;
                } else {
                    System.out.println("Invalid input.");
                    in.nextLine();
                }
            } while (!done);

            double costPer100Miles = (100 / mpg) * pricePerGallon;
            double distance = gallons * mpg;

            System.out.println("Cost to drive 100 miles: $" + costPer100Miles);
            System.out.println("Distance with full tank: " + distance + " miles");
        }
    }

}