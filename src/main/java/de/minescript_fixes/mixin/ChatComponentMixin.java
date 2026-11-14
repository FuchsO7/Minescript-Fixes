package de.minescript_fixes.mixin;

import de.minescript_fixes.MinescriptFixes;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minescript.common.Minescript;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatComponentMixin {
    @Inject(
            at = @At("HEAD"),
            method = "addServerSystemMessage(Lnet/minecraft/network/chat/Component;)V",
            cancellable = true
    )
    private void minescriptFixes$addServerSystemMessage(Component message, CallbackInfo ci) {
        if (MinescriptFixes.triggerChatListenerOnServerSystemMessages)
            if (Minescript.onClientChatReceived(message))
                ci.cancel();
    }
}
