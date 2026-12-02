package net.yulecat;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;
import net.yulecat.entity.YuleCat;
import net.yulecat.registry.ModEntities;
import net.yulecat.registry.ModItems;

public class YuleCatMod implements ModInitializer {
    public static final String MOD_ID = "yule_cat";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Порядок важен: предметы ссылаются на сущности.
        ModEntities.init();
        ModItems.init();

        FabricDefaultAttributeRegistry.register(ModEntities.YULE_CAT, YuleCat.createAttributes());

        // Сам по себе дьявольский кот не появляется: спавна по биомам нет.
        // Только по команде /summon или из яйца призыва.
    }
}
