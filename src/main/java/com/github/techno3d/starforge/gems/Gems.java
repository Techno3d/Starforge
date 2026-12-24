package com.github.techno3d.starforge.gems;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

/**
 * Gems represent enchant gems.
 * @param name Can be null. If provided, will be used to register an item for this gem. This is meant for custom gems.
 * @param infusedName The item name for the infused variant of the gem.
 * @param rarity The rarity of both the regular (if provided) and infused gem variants.
 * @param itemProps The item properities to be attached to both the regular (if provided) and infused gem variants
 * @param oreBlockName Can be null. If provided, will be used to register an ore block for this gem. This is meant for custom gems.
 * @param oreTags The block tags for the ore block to be registered. Will be ignored if oreBlockName is null
 */
public enum Gems {
    RUBY("ruby", "infused_ruby", Rarity.UNCOMMON, new Item.Properties(), null);

    private final String name;
    private final String infusedName;
    private final Rarity rarity;
    private final Item.Properties itemProps;
    private final String oreBlockName;

    // `Name` and `oreBlockName` can be `null`
    Gems(String name, String infusedName, Rarity rarity, Item.Properties props, String oreBlockName) {
        this.name = name;
        this.infusedName = infusedName;
        this.rarity = rarity;
        this.itemProps = props;
        this.oreBlockName = oreBlockName;
    }
    
    public String regularName() { 
        return name; 
    }

    public String infusedName() {
        return infusedName;
    }

    public Rarity rarity() {
        return rarity;
    }

    public Item.Properties itemProps() {
        return itemProps;
    }

    public String oreBlockName() {
        return oreBlockName;
    }
}