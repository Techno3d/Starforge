package com.github.techno3d.starforge.gems;

import net.minecraft.world.item.Item;

/**
 * The base gem item from mining gem ores in the wild. 
 * These are our additions to the gems already available in game
 */
public class GemItem extends Item {
    public GemItem(Properties properties, Gems gem) {
        super(properties);
    }
}
