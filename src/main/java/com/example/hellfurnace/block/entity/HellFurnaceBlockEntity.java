package com.example.hellfurnace.block.entity;

import com.example.hellfurnace.HellFurnaceMod;
import com.example.hellfurnace.block.HellFurnaceBlock;
import com.example.hellfurnace.screen.HellFurnaceScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SmeltingRecipe;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class HellFurnaceBlockEntity extends BlockEntity implements ImplementedInventory, NamedScreenHandlerFactory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(2, ItemStack.EMPTY);

    public HellFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(HellFurnaceMod.HELL_FURNACE_BLOCK_ENTITY, pos, state);
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("container.hellfurnace.hell_furnace");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new HellFurnaceScreenHandler(syncId, playerInventory, this);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, inventory, registryLookup);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Inventories.readNbt(nbt, inventory, registryLookup);
    }

    public static void tick(World world, BlockPos pos, BlockState state, HellFurnaceBlockEntity entity) {
        if (world.isClient) return;

        if (state.get(HellFurnaceBlock.LIT)) {
            ItemStack input = entity.getStack(0);
            if (!input.isEmpty()) {
                Optional<RecipeEntry<SmeltingRecipe>> recipe = world.getRecipeManager()
                        .getFirstMatch(RecipeType.SMELTING, new SingleStackRecipeInput(input), world);

                if (recipe.isPresent()) {
                    ItemStack output = recipe.get().value().getResult(world.getRegistryManager());
                    if (entity.canAcceptOutput(output)) {
                        entity.smelt(output);
                        entity.markDirty();
                    }
                }
            }
        }
    }

    private boolean canAcceptOutput(ItemStack output) {
        ItemStack currentOutput = getStack(1);
        if (currentOutput.isEmpty()) return true;
        if (!ItemStack.areItemsEqual(currentOutput, output)) return false;
        return currentOutput.getCount() < currentOutput.getMaxCount();
    }

    private void smelt(ItemStack output) {
        ItemStack input = getStack(0);
        input.decrement(1);
        ItemStack currentOutput = getStack(1);
        if (currentOutput.isEmpty()) {
            setStack(1, output.copy());
        } else {
            currentOutput.increment(1);
        }
    }
}
