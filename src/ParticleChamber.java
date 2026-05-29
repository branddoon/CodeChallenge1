import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ParticleChamber {

  public static String[] animate(int speed, String initialState) {
    int totalOfParticles = initialState.length();

    List<int[]> particlesOfChamber = new ArrayList<>();
    for (int i = 0; i < totalOfParticles; i++) {
      char directionOfParticle = initialState.charAt(i);
      if (directionOfParticle == 'R') particlesOfChamber.add(new int[]{i, 1});
      else if (directionOfParticle == 'L') particlesOfChamber.add(new int[]{i, -1});
    }

    int initialTime = 0;
    for (int[] particleOfChamber : particlesOfChamber) {
      int position = particleOfChamber[0], direction = particleOfChamber[1];
      int totalOfTime = (direction == 1)
      ? (totalOfParticles - position + speed - 1) / speed
      : position / speed + 1;
      if (totalOfTime > initialTime) initialTime = totalOfTime;
    }

    String[] result = new String[initialTime + 1];
    char[] frame = new char[totalOfParticles];
    for (int t = 0; t <= initialTime; t++) {
      Arrays.fill(frame, '.');
      for (int[] particle : particlesOfChamber) {
        int newPosition = particle[0] + particle[1] * speed * t;
        if (newPosition >= 0 && newPosition < totalOfParticles) frame[newPosition] = 'X';
      }
      result[t] = new String(frame);
    }

    return result;
  }


  public static void main(String[] args) {
    String[] result = animate(3, "RR..LRL");
    for (String s : result) {
      System.out.println("\"" + s + "\"");
    }
  }
}