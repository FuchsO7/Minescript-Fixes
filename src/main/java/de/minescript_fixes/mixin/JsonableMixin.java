package de.minescript_fixes.mixin;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import de.minescript_fixes.MinescriptFixes;
import net.minescript.common.Jsonable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Jsonable.class)
public class JsonableMixin {

    @WrapOperation(
            at = @At(value = "INVOKE", target = "Lcom/google/gson/GsonBuilder;create()Lcom/google/gson/Gson;"),
            method = "toJson"
    )
    private Gson minescriptFixes$allowSpecialFloatingPointsInGsonBuilder(GsonBuilder instance, Operation<Gson> original) {
        if (MinescriptFixes.allowSpecialFloatingPointSerialization)
            return original.call(instance.serializeSpecialFloatingPointValues());
        else
            return original.call(instance);
    }
}
