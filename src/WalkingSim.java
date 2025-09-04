import java.util.Random;
import java.io.File;
import processing.core.PImage;

public class WalkingSim {
  private static Random randGen;
  private static int bgColor;
  private static PImage frames[];
  private static Walker walkers[];

  public static void main(String[] args) {
    Utility.runApplication();
  }

  public static void setup() {
    randGen = new Random();
    bgColor = randGen.nextInt();
    frames = new PImage[Walker.NUM_FRAMES];
    for (int i = 0; i < Walker.NUM_FRAMES; i++) {
      frames[i] = Utility.loadImage("images" + File.separator + "walk-" + i + ".png");
    }
    walkers = new Walker[8];
    int randNum = randGen.nextInt(walkers.length) + 1;
    for (int i = 0; i < randNum; i++) {
      float tempX = randGen.nextInt(Utility.width());
      float tempY = randGen.nextInt(Utility.height());
      walkers[i] = new Walker(tempX, tempY);
    }

  }

  public static void draw() {
    Utility.background(bgColor);
    for (int i = 0; i < walkers.length; i++) {
      if (walkers[i] != null) {
        if (walkers[i].isWalking()) {
          walkers[i].setPositionX(walkers[i].getPositionX() + 3);
          walkers[i].update();
          if (walkers[i].getPositionX() > (Utility.width() - frames[0].width)) {
            walkers[i].setPositionX(walkers[i].getPositionX() % Utility.width());
          }
        }
        Utility.image(frames[walkers[i].getCurrentFrame()], walkers[i].getPositionX(),
            walkers[i].getPositionY());
      }
      
    }
  }

  public static boolean isMouseOver(Walker walkers) {
    if (Utility.mouseX() > (walkers.getPositionX() - frames[0].width / 2)
        && Utility.mouseX() < (walkers.getPositionX() + frames[0].width / 2)
        && Utility.mouseY() > (walkers.getPositionY() - frames[0].height / 2)
        && Utility.mouseY() < (walkers.getPositionY() + frames[0].height / 2)) {
      return true;
    }
    return false;

  }

  public static void mousePressed() {
    for (int i = 0; i < 8; i++) {
      if (walkers[i] != null) {
        boolean mouse = isMouseOver(walkers[i]);
        if (mouse) {
          walkers[i].setWalking(true);
        }
      }
    }
  }

  public static void keyPressed(char key) {
    if (key == 'a') {
      for (int i = 0; i < walkers.length; i++) {
        if (walkers[i] == null) {
          float tempX = randGen.nextInt(Utility.width());
          float tempY = randGen.nextInt(Utility.height());
          walkers[i] = new Walker(tempX, tempY);
          break;
        }
      }
    }
    if (key == 's') {
      for (int i = 0; i < walkers.length; i++) {
        if (walkers[i] != null) {
          walkers[i].setWalking(false);
        }

      }
    }
  }

}
