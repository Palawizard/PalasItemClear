package net.palasitemclear.clear;

import java.util.Collection;
import java.util.List;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

/**
 * Marks the drops of mobs killed by players with a scoreboard tag, which is saved with the item
 * entity and therefore survives chunk unloads and restarts.
 */
public final class PlayerKillDrops {
    static final String TAG = "palasitemclear.player_kill";
    private static final double DROP_SEARCH_MARGIN = 0.5;

    private PlayerKillDrops() {
    }

    /**
     * Follows the vanilla kill credit, so projectiles, tamed wolves, and a fall or fire death shortly
     * after a player's hit count as player kills.
     */
    public static boolean isPlayerKill(LivingEntity victim) {
        return !(victim instanceof Player) && victim.getKillCredit() instanceof Player;
    }

    public static void mark(Collection<ItemEntity> drops) {
        for (ItemEntity drop : drops) {
            drop.addTag(TAG);
        }
    }

    /**
     * Finds the items a mob has just dropped, for loaders whose death event does not list them. Items
     * that have not ticked yet were spawned during the current tick. {@code ItemEntity.getAge()} cannot
     * tell: a nether star starts at a negative age.
     */
    public static List<ItemEntity> findFreshDrops(LivingEntity victim) {
        return victim.level().getEntitiesOfClass(
                ItemEntity.class,
                victim.getBoundingBox().inflate(DROP_SEARCH_MARGIN),
                item -> item.tickCount == 0
        );
    }

    static boolean isMarked(ItemEntity item) {
        return item.getTags().contains(TAG);
    }
}
