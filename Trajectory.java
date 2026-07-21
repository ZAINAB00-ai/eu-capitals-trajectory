import java.io.File;
import java.util.Scanner;


public class Trajectory {

    public static void main(String[] args) throws Exception {
        // --- STEP 1: Open file ---
        Scanner scanner = new Scanner(new File("eucapitals.txt"));

        // Read number of cities
        int n = Integer.parseInt(scanner.nextLine().trim());

        // --- STEP 2: Read coordinates ---
        Coordinate[] cities = new Coordinate[n];
        int index = 0;

        while (scanner.hasNextLine() && index < n) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            // Split line by spaces or commas
            String[] parts = line.split("[ ,]+");
            double lat = Double.parseDouble(parts[0]);
            double lon = Double.parseDouble(parts[1]);

            cities[index++] = new Coordinate(lat, lon);
        }
        scanner.close();

        // --- STEP 3: Compute trajectory (nearest neighbor) ---
        Coordinate[] trajectory = new Coordinate[n];
        boolean[] visited = new boolean[n];

        trajectory[0] = cities[0]; // anchor city
        visited[0] = true;

        for (int step = 1; step < n; step++) {
            Coordinate last = trajectory[step - 1];
            double minDist = Double.MAX_VALUE;
            int nearest = -1;

            for (int i = 0; i < n; i++) {
                if (!visited[i]) {
                    double d = last.distanceTo(cities[i]);
                    if (d < minDist) {
                        minDist = d;
                        nearest = i;
                    }
                }
            }

            trajectory[step] = cities[nearest];
            visited[nearest] = true;
        }

        // --- STEP 4: Draw trajectory using StdDraw ---
        StdDraw.setCanvasSize(800, 800);
        StdDraw.setXscale(-180, 180);
        StdDraw.setYscale(-90, 90);

        // Draw lines connecting cities
        StdDraw.setPenRadius(0.002); // line width
        for (int i = 0; i < n - 1; i++) {
            StdDraw.line(
                trajectory[i].getLongitude(), trajectory[i].getLatitude(),
                trajectory[i + 1].getLongitude(), trajectory[i + 1].getLatitude()
            );
        }

        // Draw points (anchor city in red)
        StdDraw.setPenRadius(0.01); // dot radius
        for (int i = 0; i < n; i++) {
            if (i == 0) StdDraw.setPenColor(StdDraw.RED); // anchor city
            else StdDraw.setPenColor(StdDraw.BLACK);

            StdDraw.point(
                trajectory[i].getLongitude(),
                trajectory[i].getLatitude()
            );
        }

        // Save the image
        StdDraw.save("trajectory.jpg");
    }
}
