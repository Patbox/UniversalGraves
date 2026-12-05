package eu.pb4.graves.other;

import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.entity.player.Player;

import java.util.function.Predicate;

public class FabricPermissionBridge {
    public static boolean checkPermission(Player player, Identifier permission, PermissionLevel level) {
        return player.checkPermission(permission, level);
    }

    public static boolean checkPermission(CommandSourceStack player, Identifier permission, PermissionLevel level) {
        return player.checkPermission(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }
}