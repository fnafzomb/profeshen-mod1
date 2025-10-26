package me.zebuin.profeshen.content.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;

import static me.zebuin.profeshen.Profeshen.*;

public class ProfessionBlock extends Block {

    public static final MapCodec<ProfessionBlock> CODEC = simpleCodec(ProfessionBlock::new);

    // ТВОЯ РЕГИСТРАЦИЯ ОСТАЕТСЯ
    public static final DeferredBlock<Block> PROFESSION_BLOCK = BLOCKS.register(
            "profession_block", () -> new ProfessionBlock(BlockBehaviour.Properties.of()
                    .destroyTime(0.1f)
                    .explosionResistance(2.0f)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 14)
            ));

    public static final DeferredItem<BlockItem> PROFESSION_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("profession_block", PROFESSION_BLOCK);

    public ProfessionBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new MenuProvider() {
                @Override
                public Component getDisplayName() {
                    return Component.literal("");
                }

                @Override
                public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
                    return new ProfessionBlockMenu(containerId, playerInventory);
                }
            });
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
