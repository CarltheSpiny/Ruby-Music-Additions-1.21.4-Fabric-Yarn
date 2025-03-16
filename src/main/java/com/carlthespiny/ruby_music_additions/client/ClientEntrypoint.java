package com.carlthespiny.ruby_music_additions.client;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClientEntrypoint implements ClientModInitializer {
    private static KeyBinding keyBinding;
    private static long lastSkippedTime = 0;
    private static boolean isBeingHandled = false;

    @Override
    public void onInitializeClient() {
        keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ruby_music_additions.music_skip",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT,
                "category.ruby_music_additions.gameplay"
        ));

        RubyMusicAdditions.LOGGER.info("Client keybinds initialized!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean keyPress = InputUtil.isKeyPressed(client.getWindow().getHandle(), keyBinding.getDefaultKey().getCode());
            if ((keyBinding.isPressed() || keyPress)) {
                if (!isBeingHandled) {
                    isBeingHandled = true;
                    Common.skip = true;

                    if (client.player != null)
                        client.player.sendMessage(Text.literal("Song skipped!"), true);
                }
            }

            if (isBeingHandled && !keyPress)
                isBeingHandled = false;
        });
    }
}
