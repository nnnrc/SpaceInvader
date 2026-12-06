package engine;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import currency.PlayerAssets;
import currency.PlayerAssetsState;
import entity.ShipType;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.Collections;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import screen.Screen;
import screen.ShipCustomization;
import shop.ShopTestFixtures;
import vfx.Icon;

/**
 * Checks that the menus show the ship in the color chosen in the Hangar
 * (SCRUM-63). The game already did, but the main menu kept the white hull
 * of its icon and Choose ship always drew the ship in green.
 */
class MenuShipColorTest {

    /** A color that is neither the default green nor the icon's white. */
    private static final int CHOSEN_INDEX = 1;

    @TempDir Path temp;
    private final Screen screen = new Screen(448, 520, 60);
    private final DrawManager drawing = Core.getDrawManager();
    private Field shopField;
    private Object previousShop;
    private int previousColorIndex;

    @BeforeEach
    void chooseAColorAndUseAnIsolatedShop() throws Exception {
        previousColorIndex = ShipCustomization.getColorIndex();
        ShipCustomization.setColorIndex(CHOSEN_INDEX);

        shopField = Core.class.getDeclaredField("shopController");
        shopField.setAccessible(true);
        previousShop = shopField.get(null);
        PlayerAssets assets = new PlayerAssets();
        assertTrue(assets.restore(new PlayerAssetsState(0,
                Collections.emptySet(), Collections.emptyMap())));
        shopField.set(null, ShopTestFixtures.upgradeController(assets,
                        new ShopTestFixtures.SaveFile(Core.getFileManager(),
                        temp.resolve("assets.properties"))));
    }

    @AfterEach
    void restore() throws Exception {
        ShipCustomization.setColorIndex(previousColorIndex);
        shopField.set(null, previousShop);
    }

    @Test
    void mainMenuShipHullUsesTheChosenColor() throws Exception {
        BufferedImage image = render(() -> drawing.drawTitle(screen));
        int scale = 4;
        int left = screen.getWidth() / 2 - Icon.TITLE_SHIP.getWidth() * scale / 2;
        int top = screen.getHeight() / 3 - 40
                - (Icon.TITLE_SHIP.getHeight() + 3) * scale - 3;
        int width = Icon.TITLE_SHIP.getWidth() * scale;
        int height = Icon.TITLE_SHIP.getHeight() * scale + 6;

        assertTrue(hasColor(image, ShipCustomization.getColor(), left, top,
                width, height), "The hull is drawn in the chosen color");
        assertFalse(hasColor(image, GameColors.ICON_UI, left, top, width,
                height), "No part of the hull keeps the icon's white");
        assertTrue(hasColor(image, GameColors.ICON_LIFE, left, top, width,
                height), "The wings keep their own color");
    }

    @Test
    void chooseShipPreviewUsesTheChosenColor() throws Exception {
        ShipType ship = ShipType.STANDARD;
        BufferedImage image = render(() -> drawing.drawShipSelection(screen,
                ShipType.values(), ship.ordinal(), ship));
        int baseline = screen.getHeight() / 3 + ship.ordinal() * 85;
        int left = screen.getWidth() / 2 - 13;
        int top = baseline - 40;

        assertTrue(hasColor(image, ShipCustomization.getColor(), left, top,
                26, 16), "The preview is drawn in the chosen color");
        assertFalse(hasColor(image, Color.GREEN, left, top, 26, 16),
                "The preview is not drawn in the default green");
    }

    @Test
    void mainMenuTitleUsesTheChosenColor() throws Exception {
        BufferedImage image = render(() -> drawing.drawTitle(screen));
        int baseline = screen.getHeight() / 3;

        assertTrue(hasColor(image, ShipCustomization.getColor(), 0,
                        baseline - 30, screen.getWidth(), 30),
                "The game title is drawn in the chosen color");
        assertFalse(hasColor(image, Color.GREEN, 0, 0, screen.getWidth(),
                screen.getHeight()), "Nothing on the main menu stays green");
    }

    @Test
    void menuCursorAndTitleUseTheChosenColor() throws Exception {
        BufferedImage image = render(() -> drawing.drawHangarMenu(screen, 0));

        assertTrue(hasColor(image, ShipCustomization.getColor(), 0,
                        screen.getHeight() / 5 - 30, screen.getWidth(), 30),
                "The screen title is drawn in the chosen color");
        assertTrue(hasColor(image, ShipCustomization.getColor(), 0,
                        screen.getHeight() / 2 - 20, screen.getWidth(), 20),
                "The selected option is drawn in the chosen color");
        assertFalse(hasColor(image, Color.GREEN, 0, 0, screen.getWidth(),
                screen.getHeight()), "Nothing on the Hangar menu stays green");
    }

    private BufferedImage render(final Runnable draw) throws Exception {
        drawing.initDrawing(screen);
        try {
            draw.run();
            Field buffer = DrawManager.class.getDeclaredField("backBuffer");
            buffer.setAccessible(true);
            return (BufferedImage) buffer.get(null);
        } finally {
            drawing.completeDrawing(screen);
        }
    }

    private static boolean hasColor(final BufferedImage image,
            final Color color, final int left, final int top,
            final int width, final int height) {
        for (int y = Math.max(0, top); y < top + height; y++)
            for (int x = Math.max(0, left); x < left + width; x++)
                if (image.getRGB(x, y) == color.getRGB())
                    return true;
        return false;
    }
}
