package net.yulecat.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/** Состояние для отрисовки: бросается ли кот на цель (тогда прижимает уши и распушает хвост). */
public class YuleCatRenderState extends LivingEntityRenderState {
    public boolean aggressive;
}
