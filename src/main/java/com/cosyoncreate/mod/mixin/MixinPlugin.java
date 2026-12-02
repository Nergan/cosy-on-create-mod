package com.cosyoncreate.mod.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/** Cosy Critters is optional. Skip the mixins when its classes are not installed. */
public class MixinPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    /**
     * Class.forName defines the target. BirdParticle extends Particle, so that
     * loads Particle before Sable's mixin is prepared and the client aborts.
     * The class file is enough to know Cosy Critters is installed.
     */
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String path = targetClassName.replace('.', '/') + ".class";
        return MixinPlugin.class.getClassLoader().getResource(path) != null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
