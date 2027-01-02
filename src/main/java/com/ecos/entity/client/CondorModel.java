package com.ecos.entity.client;

import com.ecos.ECOSDeLosAndes;
import com.ecos.entity.CondorEntity;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

public class CondorModel extends GeoModel<CondorEntity> {

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return ECOSDeLosAndes.id("geo/condor.geo.json");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return ECOSDeLosAndes.id("textures/entity/condor.png");
    }

    @Override
    public Identifier getAnimationResource(CondorEntity animatable) {
        return ECOSDeLosAndes.id("animations/condor.animation.json");
    }
}