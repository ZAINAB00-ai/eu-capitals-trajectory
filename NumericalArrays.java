import java.util.*;

public class NumericalArrays {

    // Returnerar det vanligaste heltalet (mode)
    public static int mode(int[] values) {
        HashMap<Integer, Integer> countMap = new HashMap<>();

        for (int v : values) {
            countMap.put(v, countMap.getOrDefault(v, 0) + 1);
        }

        int mode = values[0];
        int maxCount = 0;

        for (int key : countMap.keySet()) {
            int count = countMap.get(key);
            if (count > maxCount) {
                maxCount = count;
                mode = key;
            }
        }

        return mode;
    }

    // Räknar hur många telefonnummer förekommer mer än en gång
    public static int countShared(String[] values) {
        HashMap<String, Integer> countMap = new HashMap<>();

        for (String v : values) {
            countMap.put(v, countMap.getOrDefault(v, 0) + 1);
        }

        int sharedCount = 0;
        for (int count : countMap.values()) {
            if (count > 1) {
                sharedCount++;
            }
        }

        return sharedCount;
    }

    // Högsta värdet
    public static double max(double[] values) {
        double max = values[0];
        for (double v : values) {
            if (v > max) max = v;
        }
        return max;
    }

    // Lägsta värdet
    public static double min(double[] values) {
        double min = values[0];
        for (double v : values) {
            if (v < min) min = v;
        }
        return min;
    }

    // Medelvärde
    public static double average(double[] values) {
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }

    // Median
    public static double median(double[] values) {
        double[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        int n = copy.length;
        if (n % 2 == 0) {
            return (copy[n/2 - 1] + copy[n/2]) / 2.0;
        } else {
            return copy[n/2];
        }
    }

    // Standardavvikelse
    public static double standardDeviation(double[] values) {
        double mean = average(values);
        double sum = 0;
        for (double v : values) sum += (v - mean) * (v - mean);
        return Math.sqrt(sum / values.length);
    }
}
