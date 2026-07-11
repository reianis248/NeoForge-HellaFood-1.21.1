package net.reianis.hellafood.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class HellaFoodProperties {
    public static final FoodProperties RAW_COMMON_MEAT = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .effect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F).build();
    public static final FoodProperties COOKED_COMMON_MEAT = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.56F).build();
}
