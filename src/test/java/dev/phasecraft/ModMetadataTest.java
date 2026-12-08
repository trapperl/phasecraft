package dev.phasecraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

/** What a launcher or Mod Menu shows of PhaseCraft: fabric.mod.json and the icon it names. */
class ModMetadataTest {
    private static final Path RESOURCES = Path.of("src/main/resources");
    private static final String REPOSITORY = "https://github.com/trapperl/phasecraft";

    private static JsonObject modJson() throws IOException {
        return JsonParser.parseString(Files.readString(RESOURCES.resolve("fabric.mod.json"))).getAsJsonObject();
    }

    @Test
    void theIconIsASquarePng() throws IOException {
        Path icon = RESOURCES.resolve(modJson().get("icon").getAsString());
        assertTrue(Files.isRegularFile(icon), "the icon fabric.mod.json names is missing: " + icon);
        BufferedImage image = ImageIO.read(icon.toFile());
        assertNotNull(image, "not a readable image: " + icon);
        assertEquals(image.getWidth(), image.getHeight(), "the icon is not square");
        assertEquals(128, image.getWidth(), "the icon is not 128 pixels across");
    }

    @Test
    void contactPointsAtTheRepository() throws IOException {
        JsonObject contact = modJson().getAsJsonObject("contact");
        assertNotNull(contact, "fabric.mod.json has no contact");
        assertEquals(REPOSITORY, contact.get("homepage").getAsString());
        assertEquals(REPOSITORY, contact.get("sources").getAsString());
        assertEquals(REPOSITORY + "/issues", contact.get("issues").getAsString());
    }
}
