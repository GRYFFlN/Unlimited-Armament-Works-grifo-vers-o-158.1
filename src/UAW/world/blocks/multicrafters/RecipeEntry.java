package UAW.world.blocks.multicrafters;

import arc.struct.Seq;
import mindustry.type.*;
import multicraft.IOEntry;

/** Compatibility helper for MultiCrafterLibV8 IO entries. */
public class RecipeEntry extends IOEntry {

    public RecipeEntry(Seq<ItemStack> items) {
        this(items, Seq.with(), 0f);
    }

    public RecipeEntry(Seq<ItemStack> items, Seq<LiquidStack> fluids) {
        this(items, fluids, 0f);
    }

    public RecipeEntry(Seq<ItemStack> items, Seq<LiquidStack> fluids, float power) {
        this.items = items.toArray(ItemStack.class);
        this.fluids = fluids.toArray(LiquidStack.class);
        this.power = power;
        cacheUnique();
    }

    public RecipeEntry() {
    }
}
