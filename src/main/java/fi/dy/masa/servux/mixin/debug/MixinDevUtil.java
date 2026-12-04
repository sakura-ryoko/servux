package fi.dy.masa.servux.mixin.debug;

import net.minecraft.util.DevUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.servux.Reference;

@Mixin(DevUtil.class)
public abstract class MixinDevUtil
{
    @Shadow @Mutable public static boolean IS_RUNNING_IN_IDE;

    public MixinDevUtil() {}

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void servux_enableServerDevelopmentMode(CallbackInfo ci)
    {
        IS_RUNNING_IN_IDE = Reference.RUNNING_IN_IDE;
    }
}
