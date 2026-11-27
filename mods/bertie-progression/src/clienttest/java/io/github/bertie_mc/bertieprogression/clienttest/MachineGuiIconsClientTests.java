package io.github.bertie_mc.bertieprogression.clienttest;

import com.mojang.blaze3d.platform.NativeImage;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiStack;
import io.github.bertie_mc.testing.client.ClientTest;
import io.github.bertie_mc.testing.client.context.ClientTestContext;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public final class MachineGuiIconsClientTests {
    private static final List<String> ITEMS = List.of(
            "unbound:bioreactor_mk1",
            "unbound:coal_generator_mk1",
            "unbound:bioreactor_mk2",
            "unbound:coal_generator_mk2",
            "minecraft:stone",
            "minecraft:oak_log");

    @ClientTest
    public static void iconsRenderInVanillaAndEmiWithBothOrders(ClientTestContext context) throws Exception {
        try (var world = context.worldBuilder().create()) {
            world.connection().waitForClientboundPackets();
            context.runOnClient(client -> client.setScreen(new IconsScreen()));
            context.waitTicks(10);
            context.takeScreenshot("unbound-gui-icons-forward");
            context.runOnClient(client -> inspect(client, "forward"));
            context.runOnClient(client -> ((IconsScreen) client.screen).reverse = true);
            context.waitTicks(30);
            context.takeScreenshot("unbound-gui-icons-reverse");
            context.runOnClient(client -> inspect(client, "reverse"));
            boolean[] ready = {false};
            for (int n = 0; n < 30 && !ready[0]; n++) {
                context.runOnClient(client -> ready[0] = EmiApi.getRecipeManager().getRecipes().stream()
                        .anyMatch(
                                r -> r.getId() != null && r.getId().toString().startsWith("bertieemi:unbound/fuel/")));
                if (!ready[0]) context.waitTicks(10);
            }
            if (!ready[0]) throw new AssertionError("Unbound EMI integration did not finish indexing");
            context.runOnClient(client -> {
                if (EmiApi.getRecipeManager().getRecipes().stream()
                        .anyMatch(
                                r -> r.getId() != null && r.getId().toString().startsWith("bertieemi:unbound/drops/")))
                    throw new AssertionError("Duplicate Unbound mob drop pages remain");
            });
            context.runOnClient(client -> client.setScreen(null));
        }
    }

    private static void inspect(Minecraft client, String phase) {
        try (NativeImage image = Screenshot.takeScreenshot(client.getMainRenderTarget())) {
            double scale = client.getWindow().getGuiScale();
            for (int row = 0; row < 2; row++)
                for (int col = 0; col < ITEMS.size(); col++) {
                    int count = 0;
                    for (int y = (int) ((46 + row * 42) * scale); y < (int) ((60 + row * 42) * scale); y++)
                        for (int x = (int) ((21 + col * 55) * scale); x < (int) ((35 + col * 55) * scale); x++)
                            if ((image.getPixelRGBA(x, y) & 0xffffff) != 0x454545) count++;
                    System.out.println("GUI_ICON " + phase + " row=" + row + " " + ITEMS.get(col) + " pixels=" + count);
                    if (count < 8)
                        throw new AssertionError(
                                "Blank GUI icon: " + ITEMS.get(col) + " row=" + row + " order=" + phase);
                }
        }
    }

    private static final class IconsScreen extends Screen {
        boolean reverse;

        IconsScreen() {
            super(Component.literal("Unbound GUI icon probe"));
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }

        @Override
        public void render(GuiGraphics g, int mx, int my, float delta) {
            g.fill(0, 0, width, height, 0xff202020);
            g.drawString(font, "Vanilla and EMI machine icons", 20, 15, 0xffffff);
            for (int row = 0; row < 2; row++)
                for (int n = 0; n < ITEMS.size(); n++) {
                    int col = reverse ? ITEMS.size() - 1 - n : n, x = 20 + col * 55, y = 45 + row * 42;
                    g.fill(x - 1, y - 1, x + 17, y + 17, 0xff454545);
                    var stack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(ITEMS.get(col))));
                    if (row == 0) g.renderItem(stack, x, y);
                    else EmiStack.of(stack).render(g, x, y, delta);
                    g.drawString(font, Integer.toString(col + 1), x, y + 20, 0xffffff);
                }
        }
    }
}
