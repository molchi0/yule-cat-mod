package net.yulecat.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/**
 * Дьявольский йольский кот: круглое пухлое тело, большая голова с выпученными глазами,
 * маленькие рожки и ушки, короткие лапки, хвост с чёртовой «лопаткой» на конце. Текстура 64x64.
 */
public class YuleCatModel extends EntityModel<YuleCatRenderState> {
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart frontRightLeg;
    private final ModelPart frontLeftLeg;
    private final ModelPart backRightLeg;
    private final ModelPart backLeftLeg;

    public YuleCatModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.tail = root.getChild("tail");
        this.frontRightLeg = root.getChild("front_right_leg");
        this.frontLeftLeg = root.getChild("front_left_leg");
        this.backRightLeg = root.getChild("back_right_leg");
        this.backLeftLeg = root.getChild("back_left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Круглое пузо: основное тело и ещё один «слой» жира снизу.
        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.5F, -4.0F, -5.5F, 11.0F, 8.0F, 11.0F)
                        .texOffs(0, 0).addBox(-5.0F, 2.0F, -5.0F, 10.0F, 3.0F, 10.0F),
                PartPose.offset(0.0F, 17.0F, 0.0F));

        // Голова: лицо на передней грани (текстура 8,28), сверху две выпученные глазные «шишки».
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-4.5F, -8.0F, -6.0F, 9.0F, 8.0F, 8.0F)
                        .texOffs(36, 20).addBox(0.2F, -7.0F, -9.0F, 4.0F, 4.0F, 3.0F)
                        .texOffs(36, 28).addBox(-4.2F, -7.0F, -9.0F, 4.0F, 4.0F, 3.0F)
                        // усы (по два с каждой стороны)
                        .texOffs(20, 38).addBox(4.5F, -3.5F, -6.0F, 4.0F, 1.0F, 1.0F)
                        .texOffs(20, 38).addBox(4.5F, -2.0F, -6.0F, 4.0F, 1.0F, 1.0F)
                        .texOffs(20, 38).addBox(-8.5F, -3.5F, -6.0F, 4.0F, 1.0F, 1.0F)
                        .texOffs(20, 38).addBox(-8.5F, -2.0F, -6.0F, 4.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 16.0F, -3.5F));

        // Ушки и маленькие рожки.
        head.addOrReplaceChild("ear_left",
                CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(3.5F, -8.0F, -1.0F, 0.0F, 0.0F, 0.25F));
        head.addOrReplaceChild("ear_right",
                CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-3.5F, -8.0F, -1.0F, 0.0F, 0.0F, -0.25F));
        head.addOrReplaceChild("horn_left",
                CubeListBuilder.create().texOffs(10, 38).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(1.8F, -8.0F, -3.5F, 0.0F, 0.0F, 0.3F));
        head.addOrReplaceChild("horn_right",
                CubeListBuilder.create().texOffs(10, 38).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(-1.8F, -8.0F, -3.5F, 0.0F, 0.0F, -0.3F));

        // Короткие толстые лапки.
        root.addOrReplaceChild("front_right_leg",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(-3.5F, 21.0F, -3.5F));
        root.addOrReplaceChild("front_left_leg",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(3.5F, 21.0F, -3.5F));
        root.addOrReplaceChild("back_right_leg",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(-3.5F, 21.0F, 3.5F));
        root.addOrReplaceChild("back_left_leg",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(3.5F, 21.0F, 3.5F));

        // Хвост поднят вверх, на конце красная чёртова «лопатка».
        PartDefinition tail = root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(46, 36).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 18.0F, 5.0F, -0.35F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(0, 46).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, -6.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(YuleCatRenderState state) {
        super.setupAnim(state);
        float walk = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        float age = state.ageInTicks;

        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;

        // Очень быстрый бег: лапки мелькают часто и широко.
        float swing = Mth.cos(walk * 1.3F) * 1.8F * speed;
        this.frontRightLeg.xRot = swing;
        this.backLeftLeg.xRot = swing;
        this.frontLeftLeg.xRot = -swing;
        this.backRightLeg.xRot = -swing;

        // Хвост виляет, а в атаке задран и мечется быстрее.
        float wag = state.aggressive ? 0.6F : 0.25F;
        float rate = state.aggressive ? 0.9F : 0.25F;
        this.tail.yRot = Mth.sin(age * rate) * wag;
        this.tail.xRot = state.aggressive ? -0.7F : -0.35F;
    }
}
