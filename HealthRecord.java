//680610751 ธนกร อัมพุกานน
  public class HealthRecord {

  // Instance field
  private int height;  // person's height in centimeters
  
  // Constants (static final)
  private static final int MIN_PERMITTED_HEIGHT = 30;
  private static final int MAX_PERMITTED_HEIGHT = 275;
  private static final int DEFAULT_HEIGHT = 165;

  // Class-level tracking (static)
  // start tallest at the minimum and shortest at the maximum
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;            // number of objects
    private static double averageHeight = 0.0; // average height

  // Constructor: set height using setHeight() so it gets checked
  public HealthRecord(int height) {
        this.setHeight(height);
        counter++; // count after the average has been updated
    }
    public int getHeight() {
      return height;
    }

    // Set the height (use default if out of range)
    public void setHeight(int height) {
        int oldHeight = this.height;
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT ) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT ;
        }
        updateAverage(oldHeight);
        // update tallest
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        // update shortest
        if (this.height < shortestHeight) {
            shortestHeight  = this.height;

        }
    }
    // Update the average using the validated height
    private void updateAverage(int oldHeight) {
        if (oldHeight == 0) {
            // new object: y' = (y*n + x) / (n+1)
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        } else {
            // existing object: replace its old value
            averageHeight += (double) (this.height - oldHeight) / counter;
        }
    }
    // Get the shortest height of all objects
    public static int getShortestHeight() {
        return shortestHeight;
    }
    // Get the tallest height of all objects
    public static int getTallestHeight() {
        return tallestHeight;
    }
    // Get the average height of all objects
    public static double getAverageHeight() {return averageHeight;}

    public String getDetails() {
        return "Height (cm): " + getHeight();

    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + String.format("%.2f", getAverageHeight());
    }


}