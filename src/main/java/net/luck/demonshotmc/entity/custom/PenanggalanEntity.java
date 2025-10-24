package net.luck.demonshotmc.entity.custom;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

public class PenanggalanEntity extends PhantomEntity implements GeoEntity {
    private AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);


    public PenanggalanEntity(EntityType<? extends PenanggalanEntity> entityType, World world) {
        super(entityType, world);
        this.movementType = PenanggalanEntity.PenanggalanMovementType.CIRCLE;
        this.targetPosition = Vec3d.ZERO;
        this.circlingCenter = BlockPos.ORIGIN;
        this.moveControl = new  PenanggalanEntity.PenanggalanMoveControl(this);
        this.lookControl = new PenanggalanEntity.PenanggalanLookControl(this);
        this.experiencePoints = 5;
    }

    public static DefaultAttributeContainer.Builder setAttributes()
    {
        return PenanggalanEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 18.0f)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2.5f)
                .add(EntityAttributes.GENERIC_ATTACK_SPEED, 2.0f)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.83f)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 30.0f);
    }
    public boolean canTarget(EntityType<?> type) {
        return true;
    }
    protected boolean isDisallowedInPeaceful() {
        return true;
    }

    protected boolean burnsInDaylight() {
        return true;
    }
    public void tickMovement() {
        if (this.isAlive()) {
            boolean bl = this.burnsInDaylight() && this.isAffectedByDaylight();
            if (bl) {
                ItemStack itemStack = this.getEquippedStack(EquipmentSlot.HEAD);
                if (!itemStack.isEmpty()) {
                    if (itemStack.isDamageable()) {
                        itemStack.setDamage(itemStack.getDamage() + this.random.nextInt(2));
                        if (itemStack.getDamage() >= itemStack.getMaxDamage()) {
                            this.sendEquipmentBreakStatus(EquipmentSlot.HEAD);
                            this.equipStack(EquipmentSlot.HEAD, ItemStack.EMPTY);
                        }
                    }

                    bl = false;
                }

                if (bl) {
                    this.setOnFireFor(8);
                }
            }
        }

        super.tickMovement();
    }

    public EntityGroup getGroup() {
        return EntityGroup.UNDEAD;
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_PHANTOM_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_GHAST_SCREAM;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_PHANTOM_DEATH;
    }

    @Override
    protected void initGoals()
    {
        this.goalSelector.add(1, new StartAttackGoal());
        this.goalSelector.add(2, new SwoopMovementGoal());
        this.goalSelector.add(3, new CircleMovementGoal());
        this.targetSelector.add(1, new FindTargetGoal());

    }

    BlockPos circlingCenter;
    PenanggalanEntity.PenanggalanMovementType movementType;
    class PenanggalanMoveControl extends MoveControl {
        private float targetSpeed = 0.1F;

        public PenanggalanMoveControl(MobEntity owner) {
            super(owner);
        }

        public void tick() {
            if (PenanggalanEntity.this.horizontalCollision) {
                PenanggalanEntity.this.setYaw(PenanggalanEntity.this.getYaw() + 180.0F);
                this.targetSpeed = 0.1F;
            }

            double d = PenanggalanEntity.this.targetPosition.x - PenanggalanEntity.this.getX();
            double e = PenanggalanEntity.this.targetPosition.y - PenanggalanEntity.this.getY();
            double f = PenanggalanEntity.this.targetPosition.z - PenanggalanEntity.this.getZ();
            double g = Math.sqrt(d * d + f * f);
            if (Math.abs(g) > 9.999999747378752E-6) {
                double h = 1.0 - Math.abs(e * 0.699999988079071) / g;
                d *= h;
                f *= h;
                g = Math.sqrt(d * d + f * f);
                double i = Math.sqrt(d * d + f * f + e * e);
                float j = PenanggalanEntity.this.getYaw();
                float k = (float)MathHelper.atan2(f, d);
                float l = MathHelper.wrapDegrees(PenanggalanEntity.this.getYaw() + 90.0F);
                float m = MathHelper.wrapDegrees(k * 57.295776F);
                PenanggalanEntity.this.setYaw(MathHelper.stepUnwrappedAngleTowards(l, m, 4.0F) - 90.0F);
                PenanggalanEntity.this.bodyYaw = PenanggalanEntity.this.getYaw();
                if (MathHelper.angleBetween(j, PenanggalanEntity.this.getYaw()) < 3.0F) {
                    this.targetSpeed = MathHelper.stepTowards(this.targetSpeed, 1.8F, 0.005F * (1.8F / this.targetSpeed));
                } else {
                    this.targetSpeed = MathHelper.stepTowards(this.targetSpeed, 0.2F, 0.025F);
                }

                float n = (float)(-(MathHelper.atan2(-e, g) * 57.2957763671875));
                PenanggalanEntity.this.setPitch(n);
                float o = PenanggalanEntity.this.getYaw() + 90.0F;
                double p = (double)(this.targetSpeed * MathHelper.cos(o * 0.017453292F)) * Math.abs(d / i);
                double q = (double)(this.targetSpeed * MathHelper.sin(o * 0.017453292F)) * Math.abs(f / i);
                double r = (double)(this.targetSpeed * MathHelper.sin(n * 0.017453292F)) * Math.abs(e / i);
                Vec3d vec3d = PenanggalanEntity.this.getVelocity();
                PenanggalanEntity.this.setVelocity(vec3d.add((new Vec3d(p, r, q)).subtract(vec3d).multiply(0.2)));
            }

        }
    }
    private static enum PenanggalanMovementType {
        CIRCLE,
        SWOOP;

        private PenanggalanMovementType() {
        }
    }
    private class PenanggalanBodyControl extends BodyControl {
        public PenanggalanBodyControl(MobEntity entity) {
            super(entity);
        }


    }
    class StartAttackGoal extends Goal {
        private int cooldown;

        StartAttackGoal() {
        }

        public boolean canStart() {
            LivingEntity livingEntity = PenanggalanEntity.this.getTarget();
            return livingEntity != null ? PenanggalanEntity.this.isTarget(livingEntity, TargetPredicate.DEFAULT) : false;
        }

        public void start() {
            this.cooldown = this.getTickCount(10);
            PenanggalanEntity.this.movementType = PenanggalanEntity.PenanggalanMovementType.CIRCLE;
            this.startSwoop();
        }

        public void stop() {
            PenanggalanEntity.this.circlingCenter = PenanggalanEntity.this.world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, PenanggalanEntity.this.circlingCenter).up(10 + PenanggalanEntity.this.random.nextInt(20));
        }

        public void tick() {
            if (PenanggalanEntity.this.movementType == PenanggalanEntity.PenanggalanMovementType.CIRCLE) {
                --this.cooldown;
                if (this.cooldown <= 0) {
                    PenanggalanEntity.this.movementType = PenanggalanEntity.PenanggalanMovementType.SWOOP;
                    this.startSwoop();
                    this.cooldown = this.getTickCount((8 + PenanggalanEntity.this.random.nextInt(4)) * 20);
                    PenanggalanEntity.this.playSound(SoundEvents.ENTITY_PHANTOM_SWOOP, 10.0F, 0.95F + PenanggalanEntity.this.random.nextFloat() * 0.1F);
                }
            }

        }

        private void startSwoop() {
            PenanggalanEntity.this.circlingCenter = PenanggalanEntity.this.getTarget().getBlockPos().up(5 + PenanggalanEntity.this.random.nextInt(5));
            if (PenanggalanEntity.this.circlingCenter.getY() < PenanggalanEntity.this.world.getSeaLevel()) {
                PenanggalanEntity.this.circlingCenter = new BlockPos(PenanggalanEntity.this.circlingCenter.getX(), PenanggalanEntity.this.world.getSeaLevel() + 1, PenanggalanEntity.this.circlingCenter.getZ());
            }

        }
    }

    private class SwoopMovementGoal extends PenanggalanEntity.MovementGoal {
        private static final int CAT_CHECK_INTERVAL = 20;
        private boolean catsNearby;
        private int nextCatCheckAge;

        SwoopMovementGoal() {
            super();
        }

        public boolean canStart() {
            return PenanggalanEntity.this.getTarget() != null && PenanggalanEntity.this.movementType == PenanggalanEntity.PenanggalanMovementType.SWOOP;
        }

        public boolean shouldContinue() {
            LivingEntity livingEntity = PenanggalanEntity.this.getTarget();
            if (livingEntity == null) {
                return false;
            } else if (!livingEntity.isAlive()) {
                return false;
            } else {
                if (livingEntity instanceof PlayerEntity) {
                    PlayerEntity playerEntity = (PlayerEntity) livingEntity;
                    if (livingEntity.isSpectator() || playerEntity.isCreative()) {
                        return false;
                    }
                }

                if (!this.canStart()) {
                    return false;
                } else {
                    if (PenanggalanEntity.this.age > this.nextCatCheckAge) {
                        this.nextCatCheckAge = PenanggalanEntity.this.age + 20;
                        List<CatEntity> list = PenanggalanEntity.this.world.getEntitiesByClass(CatEntity.class, PenanggalanEntity.this.getBoundingBox().expand(16.0), EntityPredicates.VALID_ENTITY);
                        Iterator var3 = list.iterator();

                        while (var3.hasNext()) {
                            CatEntity catEntity = (CatEntity) var3.next();
                            catEntity.hiss();
                        }

                        this.catsNearby = !list.isEmpty();
                    }

                    return !this.catsNearby;
                }
            }
        }
    }
    Vec3d targetPosition;
    abstract class MovementGoal extends Goal {
        public MovementGoal() {
            this.setControls(EnumSet.of(Control.MOVE));
        }

        protected boolean isNearTarget() {
            return PenanggalanEntity.this.targetPosition.squaredDistanceTo(PenanggalanEntity.this.getX(), PenanggalanEntity.this.getY(), PenanggalanEntity.this.getZ()) < 4.0;
        }
    }
    class CircleMovementGoal extends MovementGoal {
        private float angle;
        private float radius;
        private float yOffset;
        private float circlingDirection;

        CircleMovementGoal() {
            super();
        }

        public boolean canStart() {
            return PenanggalanEntity.this.getTarget() == null || PenanggalanEntity.this.movementType == PenanggalanEntity.PenanggalanMovementType.CIRCLE;
        }

        public void start() {
            this.radius = 5.0F + PenanggalanEntity.this.random.nextFloat() * 10.0F;
            this.yOffset = -4.0F + PenanggalanEntity.this.random.nextFloat() * 9.0F;
            this.circlingDirection = PenanggalanEntity.this.random.nextBoolean() ? 1.0F : -1.0F;
            this.adjustDirection();
        }

        public void tick() {
            if (PenanggalanEntity.this.random.nextInt(this.getTickCount(350)) == 0) {
                this.yOffset = -4.0F + PenanggalanEntity.this.random.nextFloat() * 9.0F;
            }

            if (PenanggalanEntity.this.random.nextInt(this.getTickCount(250)) == 0) {
                ++this.radius;
                if (this.radius > 15.0F) {
                    this.radius = 5.0F;
                    this.circlingDirection = -this.circlingDirection;
                }
            }

            if (PenanggalanEntity.this.random.nextInt(this.getTickCount(450)) == 0) {
                this.angle = PenanggalanEntity.this.random.nextFloat() * 2.0F * 3.1415927F;
                this.adjustDirection();
            }

            if (this.isNearTarget()) {
                this.adjustDirection();
            }

            if (PenanggalanEntity.this.targetPosition.y <= PenanggalanEntity.this.getY()) {
                this.yOffset = Math.max(1.5F, this.yOffset);
                this.adjustDirection();
            }

            if (PenanggalanEntity.this.targetPosition.y > PenanggalanEntity.this.getY()) {
                this.yOffset = Math.min(-3.0F, this.yOffset);
                this.adjustDirection();
            }

        }

        private void adjustDirection() {
            if (BlockPos.ORIGIN.equals(PenanggalanEntity.this.circlingCenter)) {
                PenanggalanEntity.this.circlingCenter = PenanggalanEntity.this.getBlockPos();
            }

            this.angle += this.circlingDirection * 15.0F * 0.017453292F;
            PenanggalanEntity.this.targetPosition = Vec3d.of(PenanggalanEntity.this.circlingCenter).add((double)(this.radius * MathHelper.cos(this.angle)), (double)(-4.0F + this.yOffset), (double)(this.radius * MathHelper.sin(this.angle)));
        }
    }

    static class PenanggalanLookControl extends LookControl {
        public PenanggalanLookControl(MobEntity entity) {
            super(entity);
        }

        public void tick() {
        }
    }

    class FindTargetGoal extends Goal {
        private final TargetPredicate PLAYERS_IN_RANGE_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(64.0);
        private int delay = toGoalTicks(20);

        FindTargetGoal() {
        }

        public boolean canStart() {
            if (this.delay > 0) {
                --this.delay;
                return false;
            } else {
                this.delay = toGoalTicks(60);
                List<PlayerEntity> list = PenanggalanEntity.this.world.getPlayers(this.PLAYERS_IN_RANGE_PREDICATE, PenanggalanEntity.this, PenanggalanEntity.this.getBoundingBox().expand(16.0, 8.0, 16.0));
                if (!list.isEmpty()) {
                    list.sort(Comparator.comparing(Entity::getY).reversed());
                    Iterator var2 = list.iterator();

                    while(var2.hasNext()) {
                        PlayerEntity playerEntity = (PlayerEntity)var2.next();
                        if (PenanggalanEntity.this.isTarget(playerEntity, TargetPredicate.DEFAULT)) {
                            PenanggalanEntity.this.setTarget(playerEntity);
                            return true;
                        }
                    }
                }

                return false;
            }
        }

        public boolean shouldContinue() {
            LivingEntity livingEntity = PenanggalanEntity.this.getTarget();
            return livingEntity != null ? PenanggalanEntity.this.isTarget(livingEntity, TargetPredicate.DEFAULT) : false;
        }
    }


    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<GeoAnimatable>(this, "controller", 0, this::predicate));
    }

    private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState)
    {
        if(tAnimationState.isMoving()) {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("animation.penanggalan_entity.move", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        if(!tAnimationState.isMoving()) {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("animation.penanggalan_entity.idle", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        tAnimationState.getController().setAnimation(RawAnimation.begin().then("animation.penanggalan_entity.move", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }


}
