package de.minescript_fixes.mixin;

import de.minescript_fixes.MinescriptFixes;
import net.minescript.common.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Mixin(Config.class)
public abstract class ConfigMixin {

    @Shadow
    protected abstract void reportInfo(Consumer<Config.Status> out, String messagePattern, Object... arguments);

    @Shadow
    public abstract String getValue(String name);

    @Inject(
            at = @At("HEAD"),
            method = "setValue",
            cancellable = true
    )
    private void minescriptFixes$extendConfigSetter(String name, String value, Consumer<Config.Status> out, CallbackInfo ci) {
        switch (name) {
            case "allow_special_floating_point_serialization":
                MinescriptFixes.allowSpecialFloatingPointSerialization = Boolean.parseBoolean(value);
                this.reportInfo(out, "Setting allow_special_floating_point_serialization to {}", MinescriptFixes.allowSpecialFloatingPointSerialization);
                ci.cancel();
                return;
            case "trigger_chat_listener_on_server_system_messages":
                MinescriptFixes.triggerChatListenerOnServerSystemMessages = Boolean.parseBoolean(value);
                this.reportInfo(out, "Setting trigger_chat_listener_on_server_system_messages to {}", MinescriptFixes.triggerChatListenerOnServerSystemMessages);
                ci.cancel();
                return;
            default:
                return;
        }
    }

    @Inject(
            at = @At("HEAD"),
            method = "getValue",
            cancellable = true
    )
    private void minescriptFixes$extendConfigGetter(String name, CallbackInfoReturnable<String> cir) {
        switch (name) {
            case "allow_special_floating_point_serialization":
                cir.setReturnValue(String.valueOf(MinescriptFixes.allowSpecialFloatingPointSerialization));
                cir.cancel();
                return;
            case "trigger_chat_listener_on_server_system_messages":
                cir.setReturnValue(String.valueOf(MinescriptFixes.triggerChatListenerOnServerSystemMessages));
                cir.cancel();
                return;
            default:
                return;
        }
    }

    @Inject(
            at = @At(value = "TAIL"),
            method = "forEachValue"
    )
    private void minescriptFixes$extendConfigIterator(BiConsumer<String, String> consumer, CallbackInfo ci) {
        consumer.accept("allow_special_floating_point_serialization", this.getValue("allow_special_floating_point_serialization"));
        consumer.accept("trigger_chat_listener_on_server_system_messages", this.getValue("trigger_chat_listener_on_server_system_messages"));
    }
}
