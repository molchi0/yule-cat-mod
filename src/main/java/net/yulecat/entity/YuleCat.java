package net.yulecat.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Дьявольский (йольский) кот: пухлый, маленький, пучеглазый. Очень быстрый, умирает от любого удара.
 * Бросается на игрока, снимает 1 сердечко и накладывает тошноту, а сразу после удара сам погибает.
 */
public class YuleCat extends Monster {
    /** Здоровье: 1.0 = любой удар убивает. */
    public static final double MAX_HEALTH = 1.0D;
    /** Скорость ходьбы: очень быстрая (зомби 0.23, паук 0.3, игрок в спринте около 0.13 по шкале мира). */
    public static final double MOVEMENT_SPEED = 0.5D;
    /** Урон удара: 2.0 = 1 сердечко (на сложности «Тяжёлая» больше, как от любого моба). */
    public static final double ATTACK_DAMAGE = 2.0D;
    /** Длительность тошноты после удара. 200 тиков = 10 секунд. */
    public static final int NAUSEA_TICKS = 200;

    public YuleCat(EntityType<? extends YuleCat> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE);
    }

    @Override
    protected void registerGoals() {
        // Ближний бой: несётся на игрока и кусает.
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** Укус: 1 сердечко и тошнота; если урон игроку нанесён, кот погибает. */
    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit && target instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.NAUSEA, NAUSEA_TICKS, 0));
            // Умирает, нанеся урон: смертельный урон самому себе (со звуком смерти), запасной вариант: убрать.
            if (!this.hurtServer(level, level.damageSources().generic(), (float) (MAX_HEALTH * 100.0D))) {
                this.discard();
            }
        }
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.OCELOT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.OCELOT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.OCELOT_DEATH;
    }
}
