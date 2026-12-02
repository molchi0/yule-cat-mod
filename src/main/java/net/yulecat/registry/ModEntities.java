package net.yulecat.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.yulecat.YuleCatMod;
import net.yulecat.entity.YuleCat;

public final class ModEntities {
    private ModEntities() {}

    public static final EntityType<YuleCat> YULE_CAT = register(
            "yule_cat",
            EntityType.Builder.<YuleCat>of(YuleCat::new, MobCategory.MONSTER)
                    // Пухлый и маленький: меньше обычной кошки по высоте.
                    .sized(0.7F, 0.6F)
                    .clientTrackingRange(8)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, YuleCatMod.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    /** Вызов нужен, чтобы статические поля инициализировались в нужный момент. */
    public static void init() {}
}
