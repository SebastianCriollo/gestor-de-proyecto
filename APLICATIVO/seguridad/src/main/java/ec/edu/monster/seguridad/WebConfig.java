package ec.edu.monster.seguridad;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Sirve los archivos de uploads/fotos/ bajo la URL /uploads/fotos/**
        // Ejemplo: GET /uploads/fotos/EMP001_abc.jpg
        //          → lee el archivo de disk: uploads/fotos/EMP001_abc.jpg
        Path uploadsDir = Paths.get("uploads");
        String uploadsPath = uploadsDir.toFile().getAbsolutePath();

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadsPath + "/");
    }
}