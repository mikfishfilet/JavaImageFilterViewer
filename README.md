# Java Image Filter Viewer

## Project Name
Java Image Filter Viewer

## Program Description
Java Image Filter Viewer is a Java console application that loads an original image and applies different image filters by modifying individual pixel color values. The program uses Java's BufferedImage, ImageIO, File, and Color classes to process and save new versions of the image.

The program uses methods to organize the filter operations, nested loops to process each pixel, and exception handling to manage image loading and saving errors.

## Original Image
The original image used for this project is:

**RustHeliDown.jpg**

## Filters Created

The program creates four different filtered versions of the original image:

1. **Grayscale:** Converts the image to black and white by averaging the red, green, and blue color values.
2. **Invert Colors:** Reverses the RGB color values to create an inverted color effect.
3. **Brighten:** Increases the red, green, and blue values by 40 to make the image brighter.
4. **Darken:** Decreases the red, green, and blue values by 40 to make the image darker.

The program also ensures that RGB values stay between 0 and 255.

## Files Created

- `Main.java` - Contains the Java program and filter methods.
- `RustHeliDown.jpg` - Original image used by the program.
- `grayscale.png` - Grayscale version.
- `inverted.png` - Inverted-color version.
- `brightened.png` - Brightened version.
- `darkened.png` - Darkened version.
- `program-running.png` - Screenshot showing the program running.

## How to Run the Program

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure `RustHeliDown.jpg` is located in the main project folder.
4. Open `Main.java`.
5. Run the `main` method.
6. The program will load the original image, apply all four filters, and save the filtered images in the project folder.

## Program Output Screenshot

The following screenshot shows the program running and successfully creating the filtered images.
<img width="348" height="260" alt="image" src="https://github.com/user-attachments/assets/d79dc035-5023-4a99-8919-45f11f0dc507" />

## Filtered Image Results

### Original Image
<img width="862" height="490" alt="image" src="https://github.com/user-attachments/assets/35813843-9ca1-4a66-83d0-2f6ea606fd03" />


### Grayscale
<img width="856" height="493" alt="image" src="https://github.com/user-attachments/assets/029ce86c-d0ec-4079-a7f0-6199f0c7838f" />


### Inverted Colors
<img width="856" height="495" alt="image" src="https://github.com/user-attachments/assets/da75c6c7-776f-4bd6-923a-734d47204fa1" />


### Brightened
<img width="865" height="499" alt="image" src="https://github.com/user-attachments/assets/030246a2-d723-4398-a3ca-b6978f192e8e" />


### Darkened
<img width="856" height="493" alt="image" src="https://github.com/user-attachments/assets/4b8e0d0e-ef21-475a-905e-ca82f5c149fd" />


## Reflection
For this assignment, I chose a picture of a Rust helicopter (RustHeliDown.jpg). My program created four filters: grayscale, inverted colors, brightened, and darkened. The grayscale filter was the easiest to understand because it simply averages the red, green, and blue values to remove the color from the image. The invert filter was a little more difficult to understand because it required subtracting each RGB value from 255. Changing RGB values affects the appearance of an image by changing its colors, brightness, and overall look. It is important to keep RGB values between 0 and 255 because values outside that range are not valid and could cause incorrect colors or image distortion. This assignment helped me better understand how images are made up of individual pixels and how Java can change those pixels to create different effects.
