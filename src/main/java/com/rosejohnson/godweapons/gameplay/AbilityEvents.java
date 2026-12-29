package com.rosejohnson.godweapons.gameplay;

import com.rosejohnson.godweapons.GodWeapons;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = GodWeapons.MOD_ID)
public final class AbilityEvents {
    private AbilityEvents() {}
    @SubscribeEvent
    public static void onStaffUse(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide()) return;
        Player player = event.getEntity();
        ItemStack held = event.getItemStack();
        int staff = held.is(GodWeapons.FIRE_STAFF.get()) ? 0 : held.is(GodWeapons.GRAVITY_STAFF.get()) ? 1 :
                held.is(GodWeapons.DESTRUCTION_STAFF.get()) ? 2 : held.is(GodWeapons.ICE_STAFF.get()) ? 3 :
                held.is(GodWeapons.SWORD_STAFF.get()) ? 4 : -1;
        if (staff < 0 || !(player instanceof ServerPlayer serverPlayer)) return;
        int id = serverPlayer.getPersistentData().getInt("godweapons_selected_ability");
        if (AbilityCatalog.staffFor(id) != staff) id = staff * 4;
        cast(serverPlayer, id);
        event.setCanceled(true);
    }

    private static void cast(ServerPlayer player, int id) {
        ServerLevel level = player.serverLevel();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 origin = player.getEyePosition();
        Vec3 center = origin.add(look.scale(8));
        float damage = switch (id) { case 6,9,11,19 -> 24f; case 0,2,3,5,8,10,16,18 -> 14f; default -> 8f; };
        int colorParticles = switch (id / 4) { case 0 -> 0; case 1 -> 1; case 2 -> 2; case 3 -> 3; default -> 4; };
        var particle = switch (colorParticles) {
            case 0 -> ParticleTypes.FLAME; case 1 -> ParticleTypes.END_ROD; case 2 -> ParticleTypes.SOUL_FIRE_FLAME;
            case 3 -> ParticleTypes.SNOWFLAKE; default -> ParticleTypes.CRIT;
        };
        level.playSound(null, player.blockPosition(), id / 4 == 0 ? SoundEvents.BLAZE_SHOOT : SoundEvents.EVOKER_CAST_SPELL,
                SoundSource.PLAYERS, 1.8f, 0.65f + (id % 4) * 0.12f);
        int count = id == 1 || id == 12 ? 180 : id == 6 || id == 9 || id == 19 ? 140 : 70;
        for (int i = 0; i < count; i++) {
            double t = i / (double) count * Math.PI * 2;
            double radius = (id == 1 || id == 12 ? 8 : 3.5) * (0.35 + (i % 11) / 16.0);
            double x = center.x + Math.cos(t * (1 + id % 3)) * radius;
            double z = center.z + Math.sin(t * (1 + id % 3)) * radius;
            double y = center.y + Math.sin(t * 3) * (id == 1 || id == 12 ? 2.5 : 1.4);
            level.sendParticles(particle, x, y, z, 2, 0.18, 0.18, 0.18, 0.025);
        }
        if (id == 0 || id == 2 || id == 3 || id == 5 || id == 6 || id == 8 || id == 9 || id == 10 || id == 11 || id == 16 || id == 18 || id == 19) {
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, center.x, center.y, center.z, id == 6 || id == 9 || id == 19 ? 3 : 1, 1.2, 1.2, 1.2, 0.1);
        }
        double radius = switch (id) { case 1,6,9,10,11,12,19 -> 9.0; case 7,13,14,15 -> 6.0; default -> 4.5; };
        AABB area = new AABB(center, center).inflate(radius);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area, e -> e != player && e.isAlive())) {
            Vec3 away = target.position().subtract(player.position()).normalize();
            if (id == 4 || id == 7) target.setDeltaMovement(target.getDeltaMovement().subtract(away.scale(id == 7 ? 1.8 : 0.8)).add(0, 0.25, 0));
            else if (id == 5 || id == 6 || id == 10 || id == 11 || id == 19) target.setDeltaMovement(target.getDeltaMovement().add(away.scale(1.3)).add(0, 0.55, 0));
            else if (id == 3 || id == 16 || id == 17 || id == 18) target.setDeltaMovement(target.getDeltaMovement().add(0, 0.9, 0));
            target.hurt(player.damageSources().indirectMagic(player, player), damage);
            if (id == 12 || id == 13 || id == 14 || id == 15) target.setTicksFrozen(Math.min(target.getTicksFrozen() + 100, 400));
            target.hurtMarked = true;
        }
        if (id == 1 || id == 12) {
            level.sendParticles(particle, player.getX(), player.getY() + 0.1, player.getZ(), 120, 7, 0.4, 7, 0.015);
        }
        player.getCooldowns().addCooldown(player.getMainHandItem().getItem(), id == 1 || id == 6 || id == 9 || id == 19 ? 160 : 55);
        player.displayClientMessage(net.minecraft.network.chat.Component.literal("§b✦ " + AbilityCatalog.name(id) + " unleashed!"), true);
    }
}