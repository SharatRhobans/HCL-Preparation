import java.util.*;

class HillValley {
    public static void main(String[] args) {
      
        int[] steps = {3, 1, 2, 1, 1, 3, -4, -1, 1, 5, 3};
        
        int elevation = 0;
        int hills = 0;
        int valleys = 0;

        for (int step : steps) {
            int previousElevation = elevation;
            elevation += step;
            if (previousElevation > 0 && elevation <= 0) {
                hills++;
            } 
            else if (previousElevation < 0 && elevation >= 0) {
                valleys++;
            }
        }

        System.out.println("Hills: " + hills);
        System.out.println("Valleys: " + valleys);
    }
}