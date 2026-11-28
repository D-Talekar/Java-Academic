public class BugCatcher {
  public static void main(String[] args) {
    int butterflies = 10;
    int beetles = 12;
    int ladybugs = 20;

    System.out.println("I caught " + butterflies + " 🦋 butterflies!");
    System.out.println("I caught " + beetles + " 🪲 beetles!");
    System.out.println("I caught " + ladybugs + " 🐞 ladybugs!");

    int total = butterflies + beetles;
    System.out.println("I caught " + total + " total bugs!");

    int jars = 11;
    int bugsPerJar = total / jars;
    System.out.println("That's " + bugsPerJar + " bugs per jar!");
  }
}