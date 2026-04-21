package xyz.nyroma.entities;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class HammerheadSharkEntity extends WaterAnimal implements GeoEntity {
    // Cache interne GeckoLib — une instance par entité en jeu
    // Stocke l'état courant des animations (quelle animation joue, à quel timestamp)
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // Constructeur standard — EntityType décrit "ce qu'est" l'entité,
    // World est le monde dans lequel elle est instanciée
    public HammerheadSharkEntity(EntityType<? extends HammerheadSharkEntity> type, Level level) {
        super(type, level);
    }

    // Méthode statique qui définit les stats de base
    // Elle est appelée depuis ModEntities au moment de l'enregistrement
    // Elle retourne un Builder qu'on peut chaîner avec .add() pour chaque stat
    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.FOLLOW_RANGE, 30) ;
    }

    @Override
    protected void registerGoals(){
        // Comportement
        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.addGoal(1, new RandomSwimmingGoal(this, 1.0, 10));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0f));

        // Ciblage — priorité plus haute = plus urgent
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(
                this, Player.class,
                10,     // intervalle de scan en ticks
                true,   // doit avoir ligne de vue
                false,
                null
        ));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(
                this, AbstractFish.class,
                20,     // scan moins fréquent pour les poissons
                false,  // pas besoin de ligne de vue
                false,
                null
        ));
    }

    // ── GeckoLib ──────────────────────────────────────────────────────────────

    // C'est ici que tu définis quelles animations jouent selon les conditions
    // Un "controller" = un canal d'animation indépendant
    // Tu peux en avoir plusieurs en parallèle (ex: un pour le corps, un pour la gueule)
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

        // Premier controller : nage/idle
        controllers.add(new AnimationController<>("movement", 5,
                state -> {
            if (state.isMoving()) {
                return state.setAndContinue(RawAnimation.begin()
                        .thenLoop("animation.hammerhead-shark.swim"));
            }
            return state.setAndContinue(RawAnimation.begin()
                    .thenLoop("animation.hammerhead-shark.idle"));
        }));

        // Deuxième controller : attaque (indépendant du premier)
        controllers.add(new AnimationController<>("attack", 0, state -> {
            // On verra plus tard comment le déclencher depuis l'IA
            return state.setAndContinue(RawAnimation.begin()
                    .thenPlay("animation.hammerhead-shark.attack"));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
