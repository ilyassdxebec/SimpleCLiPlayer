import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class AudioPlayer {
    public static void main(String[] args)  {
      String filePath = "D:\\Nessyou - Khoud lak nafass ( Freestyle 1 ).wav";
        ;
      File file = new File(filePath);

      try{
          AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
          Scanner scanner = new Scanner(System.in);
          Clip clip = AudioSystem.getClip();
          clip.open(audioStream);


          String response ="";
          while (!response.equals("Q")){

              System.out.println("P = play");
              System.out.println("S = stop");
              System.out.println("R = reset");
              System.out.println("Q = quit");
              System.out.print("Enter your choice: ");

              response = scanner.next().toUpperCase();

              switch (response){
                  case "P" -> clip.start();
                  case "S" -> clip.stop();
                  case "R" -> clip.setMicrosecondPosition(0);
                  case "Q" -> clip.close();

                  default -> System.out.println("invalid choice!");


              }

          }

          audioStream.close();
          scanner.close();
      }
       catch (UnsupportedAudioFileException | LineUnavailableException e) {
          throw new RuntimeException(e);
      } catch (IOException e) {
          System.out.println("something went wrong!");
       }
      finally {
          System.out.println("Bye!");
      }
    }
}