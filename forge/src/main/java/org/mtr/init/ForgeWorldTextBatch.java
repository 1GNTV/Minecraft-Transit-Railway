package org.mtr.init;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.mtr.mod.render.WorldTextBatch;

/** Own builder avoids corrupting Minecraft's shared tessellator or addon buffers. */
public final class ForgeWorldTextBatch {
    /** World text batching is opt-in on Forge; disabling it keeps addon (JCM) text on the vanilla GraphicsHolder path. */
    public static final boolean ENABLED = "true".equalsIgnoreCase(System.getProperty("mtr.next.forgeTextBatch", "false"));
    private static final MultiBufferSource.BufferSource SOURCE = MultiBufferSource.immediate(new BufferBuilder(4096));
    private static boolean dirty;
    static { WorldTextBatch.register(ForgeWorldTextBatch::flush); }
    private ForgeWorldTextBatch() {}
    public static void flush() { if (dirty) { dirty = false; SOURCE.endBatch(); } }
    public static void draw(Component text, PoseStack pose, int x, int y, int color, boolean shadow, int light) {
        dirty = true;
        Minecraft.getInstance().font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), SOURCE, Font.DisplayMode.NORMAL, 0, light);
    }
    public static void draw(FormattedCharSequence text, PoseStack pose, int x, int y, int color, boolean shadow, int light) {
        dirty = true;
        Minecraft.getInstance().font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), SOURCE, Font.DisplayMode.NORMAL, 0, light);
    }
    public static void draw(String text, PoseStack pose, int x, int y, int color, boolean shadow, int light) {
        dirty = true;
        Minecraft.getInstance().font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), SOURCE, Font.DisplayMode.NORMAL, 0, light);
    }
}
