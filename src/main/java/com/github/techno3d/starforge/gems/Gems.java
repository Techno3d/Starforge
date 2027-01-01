package com.github.techno3d.starforge.gems;

import javax.annotation.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Gems represent enchant gems.
 * @param name If the name does not contain a namespace (if : not contained), then a new item should be created
 * @param infusedName The item name for the infused variant of the gem.
 * @param rarity The rarity of both the regular (if provided) and infused gem variants.
 * @param itemProps The item properities to be attached to both the regular (if provided) and infused gem variants
 * @param oreBlockName Can be null. If provided, will be used to register an ore block for this gem. This is meant for custom gems.
 * @param oreTags The block tags for the ore block to be registered. Will be ignored if oreBlockName is null
 */
public enum Gems {
    RUBY("ruby", "infused_ruby", Rarity.UNCOMMON, new Item.Properties(), "ruby_ore", Enchantments.SHARPNESS, Enchantments.EFFICIENCY),
    // Diamond is special in that we want it to apply 2 random enchants
    DIAMOND("minecraft:diamond", "infused_diamond", Rarity.UNCOMMON, new Item.Properties(), null, (ResourceKey<Enchantment>[])null);

    private final String name;
    private final String infusedName;
    private final Rarity rarity;
    private final Item.Properties itemProps;
    private final String oreBlockName;
    private final ResourceKey<Enchantment>[] enchants;
    private DeferredItem<InfusedGemItem> itemRef;
    private DeferredItem<Item> regularItemRef;

    @SafeVarargs
    Gems(String name, String infusedName, Rarity rarity, Item.Properties props, @Nullable String oreBlockName, ResourceKey<Enchantment>... enchants) {
        this.name = name;
        this.infusedName = infusedName;
        this.rarity = rarity;
        this.itemProps = props;
        this.oreBlockName = oreBlockName;
        this.enchants = enchants;
    }

    @SafeVarargs
    Gems(String name, String infusedName, Rarity rarity, Item.Properties props, ResourceKey<Enchantment>... enchants) {
        this(name, infusedName, rarity, props, null, enchants);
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

    public ResourceKey<Enchantment>[] possibleEnchants() {
        return enchants;
    }

    public DeferredItem<InfusedGemItem> getInfusedGem() {
        return itemRef;
    }

    public Item getGem() {
        if (regularItemRef != null) {
            return  regularItemRef.asItem();
        }
        else {
            return BuiltInRegistries.ITEM.get(ResourceLocation.parse(name));
        }
    }

    public DeferredItem<Item> registerGem(DeferredRegister.Items item_registry) {
        
        regularItemRef = item_registry.registerSimpleItem(regularName(), itemProps());
        return regularItemRef;
    }

    public DeferredItem<InfusedGemItem> registerInfusedGem(DeferredRegister.Items item_registry) {
        itemRef = item_registry.registerItem(infusedName(), (props) -> new InfusedGemItem(props, this), itemProps()); 
        return itemRef;
    }

    public static boolean isInfusedGem(Item item) {
        for(Gems gem : Gems.values()) {
            if(gem.itemRef != null && item.equals(gem.itemRef.get())) {
                return true;
            }
        }
        return false;
    }
}