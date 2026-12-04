package fi.dy.masa.servux.util;

import org.jetbrains.annotations.NotNull;

import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.*;
import net.minecraft.world.entity.Entity;

public class PermissionsUtil
{
	public static final String REGEX_ALLOWED = "[^a-z0-9:_./\\-]+";        // Identifier Safe

	// FIXME - To be used while Permissions API is broken
	public static <T extends PermissionSetSupplier>PermissionProviderCheck<T> owner()
	{
		return Commands.hasPermission(CommandPermissionLevels.LEVEL_OWNERS);
	}

	public static <T extends PermissionSetSupplier>PermissionProviderCheck<T> admin()
	{
		return Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS);
	}

	// FIXME - Temporary vanilla fallback until fabric-permissions-api adds 26.4 PermissionProviderCheck support
	public static <T extends PermissionSetSupplier> PermissionProviderCheck<T> require(@NotNull String node, int level)
	{
		PermissionLevel pl = PermissionLevel.byId(MathUtils.clamp(level, 0, PermissionLevel.OWNERS.id()));
		return Commands.hasPermission(new PermissionCheck.Require(new Permission.HasCommandLevel(pl)));
	}

	// OLD
	public static boolean require(CommandSourceStack ctx, @NotNull String node, int level)
	{
		PermissionLevel pl = PermissionLevel.byId(MathUtils.clamp(level, 0, PermissionLevel.OWNERS.id()));
		Identifier id = Identifier.parse(sanitizeNode(node));

		if (ctx.isPlayer() && ctx.getPlayer() != null)
		{
			return ctx.getPlayer().checkPermission(id, pl);
		}

		return ctx.permissions().hasPermission(new Permission.HasCommandLevel(pl));
	}

	public static boolean check(Entity entity, @NotNull String node, int level)
	{
		PermissionLevel pl = PermissionLevel.byId(MathUtils.clamp(level, 0, PermissionLevel.OWNERS.id()));
		Identifier id = Identifier.parse(sanitizeNode(node));
		return entity.checkPermission(id, pl);
	}

	public static String sanitizeNode(@NotNull final String node)
	{
		return node.toLowerCase().replaceAll(REGEX_ALLOWED, "");
	}
}
