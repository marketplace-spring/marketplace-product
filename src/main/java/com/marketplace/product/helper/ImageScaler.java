package com.marketplace.product.helper;

import net.coobird.thumbnailator.Thumbnails;
import net.coobird.thumbnailator.resizers.configurations.ScalingMode;
import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class ImageScaler {

    public static BufferedImage scaleImage(InputStream originalImageStream, int targetWidth, String outputFormat) throws IOException {
        BufferedImage originalImage = ImageIO.read(originalImageStream);
        if (originalImage == null) {
            throw new IOException("Could not read image from stream.");
        }

        return Thumbnails.of(originalImage)
                .width(targetWidth)
                .outputFormat(outputFormat)
                .scalingMode(ScalingMode.BICUBIC)
                .asBufferedImage();
    }

    public static ByteArrayInputStream toByteArrayInputStream(BufferedImage image, String formatName) throws IOException {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(image, formatName, os);
        return new ByteArrayInputStream(os.toByteArray());
    }
}