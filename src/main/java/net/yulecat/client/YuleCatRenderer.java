package net.yulecat.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.yulecat.YuleCatMod;
import net.yulecat.entity.YuleCat;

public class YuleCatRenderer extends MobRenderer<YuleCat, YuleCatRenderState, YuleCatModel> {
    private static final Identifier TEXTURE = YuleCatMod.id("textures/entity/yule_cat.png");

    public YuleCatRenderer(EntityRendererProvider.Context context) {
        // Модель запекается напрямую, без регистрации слоя: так меньше зависимостей от API Fabric.
        super(context, new YuleCatModel(YuleCatModel.createBodyLayer().bakeRoot()), 0.4F);
    }

    @Override
    public YuleCatRenderState createRenderState() {
        return new YuleCatRenderState();
    }

    @Override
    public void extractRenderState(YuleCat entity, YuleCatRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.aggressive = entity.isAggressive();
    }

    @Override
    public Identifier getTextureLocation(YuleCatRenderState state) {
        return TEXTURE;
    }
}
