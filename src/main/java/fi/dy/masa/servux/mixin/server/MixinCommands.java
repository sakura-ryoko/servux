package fi.dy.masa.servux.mixin.server;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.servux.commands.CommandProvider;

@Mixin(Commands.class)
public class MixinCommands
{
    @Inject(method = "registerVanillaCommands", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/commands/WhitelistCommand;register(Lcom/mojang/brigadier/CommandDispatcher;)V",
            shift = At.Shift.AFTER))
    private static void servux_injectCommands(CommandDispatcher<CommandSourceStack> dispatcher, Commands.CommandSelection commandSelection, CommandBuildContext context, CallbackInfo ci)
    {
        ((CommandProvider) CommandProvider.getInstance()).registerCommands(dispatcher, context, commandSelection);
    }
}
