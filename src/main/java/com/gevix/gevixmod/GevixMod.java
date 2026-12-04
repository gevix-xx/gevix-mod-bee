package com.gevix.gevixmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class GevixMod implements ModInitializer {

    private static final String TRIGGER = "gevix";

    @Override
    public void onInitialize() {
        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, params) -> {
            String text = message.getSignedContent().trim();
            if (text.equalsIgnoreCase(TRIGGER)) {
                // Make sure inventory changes happen on the main server thread
                sender.getServer().execute(() -> giveDiamondSet(sender));
            }
        });
    }

    private static void giveDiamondSet(ServerPlayerEntity player) {
        ItemStack[] set = {
            new ItemStack(Items.DIAMOND_HELMET),
            new ItemStack(Items.DIAMOND_CHESTPLATE),
            new ItemStack(Items.DIAMOND_LEGGINGS),
            new ItemStack(Items.DIAMOND_BOOTS),
            new ItemStack(Items.DIAMOND_SWORD),
            new ItemStack(Items.DIAMOND_PICKAXE),
            new ItemStack(Items.DIAMOND_AXE),
            new ItemStack(Items.DIAMOND_SHOVEL),
            new ItemStack(Items.DIAMOND_HOE)
        };

        for (ItemStack stack : set) {
            // Puts it in the inventory, or drops it at the player's feet if full
            player.getInventory().offerOrDrop(stack);
        }

        player.sendMessage(Text.literal("You received a full diamond set!"), true);
    }
}
