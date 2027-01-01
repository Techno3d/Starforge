package com.github.techno3d.starforge.gems;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

/**
 * Item that represents `gems` infused with experience.
 */
public class InfusedGemItem extends Item {
    private Gems gemType;

    public InfusedGemItem(Properties properties, Gems gem) {
        super(properties);
        gemType = gem;
    }

    public Gems gemType() {
        return gemType;
    }

    public ResourceKey<Enchantment>[] possibleEnchants() {
        return gemType.possibleEnchants();
    }
}
