package frc.robot;
import org.opencv.core.*;
import org.opencv.videoio.VideoCapture;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public class OpenCVStuff {
    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }
    public static void main(String args[])
    {
        VideoCapture camera = new VideoCapture(0);
        if (!camera.isOpened()) 
        {
            System.out.println("Error: Could not open camera.");
            return;
        } else 
        {
            System.out.println("Camera opened successfully.");
        }
        Mat frame = new Mat();
        JFrame frameWindow = new JFrame("Webcam Feed");
        JLabel imageLabel = new JLabel();
        frameWindow.add(imageLabel);
        frameWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameWindow.setVisible(true);

        while (true) {
            // Read a new frame from the camera
            if (camera.read(frame)) {
                // Convert the OpenCV Mat image to a Java BufferedImage
                BufferedImage bufferedImage = matToBufferedImage(frame);
                
                // Display the image in the JFrame
                imageLabel.setIcon(new ImageIcon(bufferedImage));
                frameWindow.pack();
            } else {
                System.out.println("Error: Could not read frame.");
                break;
            }

            // Optional: Add a small delay to control the frame rate
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // Release the camera resources and close the window (code will not reach here in this infinite loop example)
        camera.release();
        frameWindow.dispose();
        }
    }

    public static BufferedImage matToBufferedImage(Mat matrix) {
        int type = BufferedImage.TYPE_BYTE_GRAY;
        if (matrix.channels() > 1) {
            type = BufferedImage.TYPE_3BYTE_BGR;
        }
        int bufferSize = matrix.channels() * matrix.cols() * matrix.rows();
        byte[] b = new byte[bufferSize];
        matrix.get(0, 0, b); // Get all the pixels
        BufferedImage image = new BufferedImage(matrix.cols(), matrix.rows(), type);
        final byte[] targetPixels = ((DataBufferByte) image.getRaster().getDataBuffer()).getData();
        System.arraycopy(b, 0, targetPixels, 0, b.length);
        return image;
    }
}
//}
