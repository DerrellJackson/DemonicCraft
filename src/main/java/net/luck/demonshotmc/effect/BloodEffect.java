package net.luck.demonshotmc.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;

public class BloodEffect extends StatusEffect {
    protected BloodEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }
    @Override
    public void applyUpdateEffect(LivingEntity pLivingEntity, int pAmplifier) {
        if (!pLivingEntity.world.isClient()) {
            pLivingEntity.setVelocity(0.0f, 0.0f, 0.0f);
            if(pLivingEntity instanceof MobEntity) {
                ((MobEntity) pLivingEntity).setBaby(true);
            }
            if(pLivingEntity.getHealth() < pLivingEntity.getMaxHealth()) {
                pLivingEntity.heal(1f);
            }
            if(pLivingEntity instanceof PlayerEntity) {
                ((PlayerEntity) pLivingEntity).getHungerManager().add(pAmplifier + 1, 1.0F);
            }
        }

        super.applyUpdateEffect(pLivingEntity, pAmplifier);
    }

    @Override
    public boolean canApplyUpdateEffect(int pDuration, int pAmplifier) {
        return true;
    }
}
