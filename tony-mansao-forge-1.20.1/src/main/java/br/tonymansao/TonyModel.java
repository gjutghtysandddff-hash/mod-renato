package br.tonymansao;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;

public class TonyModel extends HumanoidModel<TonyEntity> {
    public TonyModel(ModelPart raiz) { super(raiz); }

    @Override public void setupAnim(TonyEntity e, float a, float b, float idade, float d, float f) {
        super.setupAnim(e, a, b, idade, d, f);
        rightArm.yScale = leftArm.yScale = e.fase() == 2 ? 1.7F : 1F;
        float torto = e.fase() == 0 ? 0F : 0.4F;
        if (e.fase() == 1) torto += (float) Math.sin(idade * 2.5F) * 0.3F;
        head.zRot = hat.zRot = torto;
    }
}
