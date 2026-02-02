package com.sydders.advacraft.item;

import com.sydders.advacraft.util.ModTags;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

public class ModToolMaterials {

    public static final ToolMaterial ADAMANTITE_TOOL_MATERIAL = new ToolMaterial(
            ModTags.Blocks.NEEDS_ADAMANTITE_TOOL,
            2567,
            9.0F,
            5F,
            15,
            ModTags.Items.REPAIRS_ADAMANTITE
    );

    public static final ToolMaterial BONE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.NEEDS_DIAMOND_TOOL,
            1024,
            8.0F,
            5F,
            15,
            ModTags.Items.REPAIRS_BONE
    );
}
