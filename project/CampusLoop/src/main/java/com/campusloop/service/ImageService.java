
package com.campusloop.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.BufferedImage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;

@Service
public class ImageService {

    private final Path uploadDirectory;

    public ImageService(
            @Value("${app.upload.dir:uploads}") String uploadDir) {

        this.uploadDirectory = Path.of(uploadDir)
                .toAbsolutePath()
                .normalize();
    }

    public String uploadImage(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Please select an image"
            );
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Image size must be below 5 MB"
            );
        }

        try (ImageInputStream input =
                ImageIO.createImageInputStream(file.getInputStream())) {

            if (input == null) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid image"
                );
            }

            Iterator<ImageReader> readers =
                    ImageIO.getImageReaders(input);

            if (!readers.hasNext()) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid image"
                );
            }

            ImageReader reader = readers.next();

            try {
                reader.setInput(input);

                String format = reader.getFormatName();

                if (!format.equalsIgnoreCase("jpeg")
                        && !format.equalsIgnoreCase("png")) {

                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Only JPG and PNG images are allowed"
                    );
                }

                long pixels = (long) reader.getWidth(0)
                        * reader.getHeight(0);

                if (pixels > 20000000) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Image resolution is too large"
                    );
                }

                BufferedImage image = reader.read(0);

                String extension =
                    format.equalsIgnoreCase("png") ? "png" : "jpg";

                String fileName =
                    UUID.randomUUID() + "." + extension;

                Files.createDirectories(uploadDirectory);

                Path destination =
                    uploadDirectory.resolve(fileName);

                if (!ImageIO.write(
                        image, extension, destination.toFile())) {

                    throw new IOException("Image encoding failed");
                }

                return "/uploads/" + fileName;

            } finally {
                reader.dispose();
            }

        } catch (IOException exception) {

            throw new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unable to process image"
            );
        }
    }
}
