import java.util.ArrayList;
import java.util.Random;
import java.awt.*;

public class BigRectLister
{
    static final int TOTAL_RECTANGLES = 100;
    static Random rand = new Random();
    static ArrayList<Rectangle> rects = new ArrayList<>();
    static BigRectangleFilter filter;

    public static void main(String[] args)
    {
        int counter = 0;
        createDataSet();
        filter = new BigRectangleFilter();

        for(Rectangle rect : rects)
        {
            if(filter.accept(rect))
            {
                counter++;
                System.out.printf("Rectangle #%3d Accepted: %5.2f\t%5.2f\n", counter, rect.getHeight(), rect.getWidth());
            }
        }
        System.out.println("\n" + counter + " rects accepted out of " + rects.size());
    }

    private static void createDataSet()
    {
        int height = 0;
        int width = 0;

        for(int r = 0; r < TOTAL_RECTANGLES; r++)
        {
            height = rand.nextInt(4) + 1;
            width = rand.nextInt(4) + 1;
            rects.add(new Rectangle(width, height));
        }
    }
}
