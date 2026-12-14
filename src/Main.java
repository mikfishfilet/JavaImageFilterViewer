import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Main {

    public static void main(String[] args) {

        try {
            // Load the original image
            File inputFile = new File("RustHeliDown.jpg");
            BufferedImage originalImage = ImageIO.read(inputFile);

            if (originalImage == null) {
                System.out.println("Error: The image could not be loaded.");
                return;
            }

            System.out.println("Image loaded successfully!");

            // Display image dimensions
            System.out.println("Image width: " + originalImage.getWidth());
            System.out.println("Image height: " + originalImage.getHeight());

            // Apply and save all four filters
            BufferedImage grayscaleImage = grayscale(originalImage);
            saveImage(grayscaleImage, "grayscale.png");

            BufferedImage invertedImage = invert(originalImage);
            saveImage(invertedImage, "inverted.png");

            BufferedImage brightenedImage = brighten(originalImage);
            saveImage(brightenedImage, "brightened.png");

            BufferedImage darkenedImage = darken(originalImage);
            saveImage(darkenedImage, "darkened.png");

            System.out.println("All image filters have been applied!");
            System.out.println("Filtered images were saved successfully.");

        } catch (IOException e) {
            System.out.println("Error loading or saving image: " + e.getMessage());
        }
    }

    // Grayscale filter
    public static BufferedImage grayscale(BufferedImage image) {
        return applyFilter(image, "grayscale");
    }

    // Invert colors filter
    public static BufferedImage invert(BufferedImage image) {
        return applyFilter(image, "invert");
    }

    // Brighten filter
    public static BufferedImage brighten(BufferedImage image) {
        return applyFilter(image, "brighten");
    }

    // Darken filter
    public static BufferedImage darken(BufferedImage image) {
        return applyFilter(image, "darken");
    }

    // Process each pixel and apply the selected filter
    public static BufferedImage applyFilter(BufferedImage image, String filter) {

        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage filteredImage =
                new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // Nested loops process every pixel
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Color originalColor = new Color(image.getRGB(x, y));

                int red = originalColor.getRed();
                int green = originalColor.getGreen();
                int blue = originalColor.getBlue();

                int newRed = red;
                int newGreen = green;
                int newBlue = blue;

                switch (filter) {

                    case "grayscale":
                        int average = (red + green + blue) / 3;
                        newRed = average;
                        newGreen = average;
                        newBlue = average;
                        break;

                    case "invert":
                        newRed = 255 - red;
                        newGreen = 255 - green;
                        newBlue = 255 - blue;
                        break;

                    case "brighten":
                        newRed = red + 40;
                        newGreen = green + 40;
                        newBlue = blue + 40;
                        break;

                    case "darken":
                        newRed = red - 40;
                        newGreen = green - 40;
                        newBlue = blue - 40;
                        break;
                }

                // Keep color values between 0 and 255
                newRed = clamp(newRed);
                newGreen = clamp(newGreen);
                newBlue = clamp(newBlue);

                Color newColor = new Color(newRed, newGreen, newBlue);

                filteredImage.setRGB(x, y, newColor.getRGB());
            }
        }

        return filteredImage;
    }

    // Keep RGB values within the valid range
    public static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    // Save the filtered image as a PNG file
    public static void saveImage(BufferedImage image, String fileName)
            throws IOException {

        File outputFile = new File(fileName);
        ImageIO.write(image, "png", outputFile);

        System.out.println("Created: " + fileName);
    }
}
