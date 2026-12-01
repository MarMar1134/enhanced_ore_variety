package net.marmar.enhanced_ore_variety.datagen.lang.spanish;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class VeLangProvider extends AbstractSpanishLangProvider{
    public VeLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "es_ve", registryLookup);
    }
}
