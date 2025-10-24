package net.luck.demonshotmc.entity.custom;

import net.minecraft.entity.EntityGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CodEntity;
import net.minecraft.entity.passive.SalmonEntity;
import net.minecraft.entity.passive.TropicalFishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;

public class HammerheadEntity extends TropicalFishEntity implements GeoEntity {
    private AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public HammerheadEntity(EntityType<? extends TropicalFishEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 10;
        this.setPathfindingPenalty(PathNodeType.WATER, 0.0F);

    }

    public static DefaultAttributeContainer.Builder setAttributes()
    {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0f)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3.5f)
                .add(EntityAttributes.GENERIC_ATTACK_SPEED, 2.0f)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 3.8f);
    }

    @Nullable
    protected WanderAroundGoal wanderGoal;

    public EntityNavigation createNavigation(World world) {
        return new SwimNavigation(this, world);
    }
    public EntityGroup getGroup() {
        return EntityGroup.AQUATIC;
    }

    public void travel(Vec3d movementInput) {
        if (this.isLogicalSideForUpdatingMovement() && this.isTouchingWater()) {
            this.updateVelocity(0.1F, movementInput);
            this.move(MovementType.SELF, this.getVelocity());
            this.setVelocity(this.getVelocity().multiply(0.3));
        } else {
            super.travel(movementInput);
        }

    }


    @Override
    protected void initGoals()
    {
        GoToWalkTargetGoal goToWalkTargetGoal = new GoToWalkTargetGoal(this, 3.4);
        this.wanderGoal = new WanderAroundGoal(this, 1.0, 80);
        this.goalSelector.add(2, new MeleeAttackGoal(this, 3.4f, false));
        this.goalSelector.add(3, new LookAroundGoal(this));
        this.goalSelector.add(4, goToWalkTargetGoal);
        this.goalSelector.add(5, new HammerheadEntity.SwimToRandomPlaceGoal(this));

        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, DrownedEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, ZombieEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, SalmonEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, CodEntity.class, true));

        this.wanderGoal.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
        goToWalkTargetGoal.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
    }

    public boolean canBreatheInWater() {
        return true;
    }
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        return world.getFluidState(pos).isIn(FluidTags.WATER) ? 10.0F + world.getPhototaxisFavor(pos) : super.getPathfindingFavor(pos, world);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<GeoAnimatable>(this, "controller", 0, this::predicate));
    }

    private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState)
    {
        if(tAnimationState.isMoving())
        {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("animation.hammerhead_entity.move", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        tAnimationState.getController().setAnimation(RawAnimation.begin().then("animation.hammerhead_entity.idle", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    static class FishMoveControl extends MoveControl {
        private final HammerheadEntity fish;

        FishMoveControl(HammerheadEntity owner) {
            super(owner);
            this.fish = owner;
        }

        public void tick() {
            if (this.fish.submergedInWater) {
                this.fish.setVelocity(this.fish.getVelocity().add(0.0D, 0.005D, 0.0D));
            }

            if (this.state == State.MOVE_TO && !this.fish.getNavigation().isIdle()) {
                double d = this.targetX - this.fish.getX();
                double e = this.targetY - this.fish.getY();
                double f = this.targetZ - this.fish.getZ();
                double g = (double) Math.sqrt(d * d + e * e + f * f);
                e /= g;
                float h = (float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F;
                this.fish.bodyYaw = this.fish.getYaw();
                float i = (float)(this.speed * this.fish.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED).getValue());
                this.fish.setMovementSpeed(MathHelper.lerp(0.125F, this.fish.getMovementSpeed(), i));
                this.fish.setVelocity(this.fish.getVelocity().add(0.0D, (double)this.fish.getMovementSpeed() * e * 0.1D, 0.0D));
            } else {
                this.fish.setMovementSpeed(3.0F);
            }
        }
    }

    static class SwimToRandomPlaceGoal extends SwimAroundGoal {
        private final HammerheadEntity fish;

        public SwimToRandomPlaceGoal(HammerheadEntity fish) {
            super(fish, 1.0D, 40);
            this.fish = fish;
        }

        public boolean canStart() {
            return this.fish.hasSelfControl() && super.canStart();
        }
    }

    protected boolean hasSelfControl() {
        return super.hasSelfControl();
    }



    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
