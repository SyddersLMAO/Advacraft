package com.sydders.advacraft.util;

import com.sydders.advacraft.Advacraft;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> NEEDS_ADAMANTITE_TOOL = createTag("needs_adamantite_tool");
        public static final TagKey<Block> INCORRECT_FOR_ADAMANTITE_TOOL = createTag("incorrect_for_adamantite_tool");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Advacraft.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> REPAIRS_ADAMANTITE = createTag("repairs_adamantite");
        public static final TagKey<Item> REPAIRS_BONE = createTag("repairs_bone");

        public static final TagKey<Item> BOWS = createTag("bows");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Advacraft.MOD_ID, name));
        }
    }
}
