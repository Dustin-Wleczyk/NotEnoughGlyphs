package alexthw.not_enough_glyphs.common.spellbinder;

import alexthw.not_enough_glyphs.init.Registry;
import com.hollingsworth.arsnouveau.api.registry.SpellCasterRegistry;
import com.hollingsworth.arsnouveau.api.spell.AbstractCaster;
import com.hollingsworth.arsnouveau.common.items.CasterTome;
import com.hollingsworth.arsnouveau.common.items.SpellParchment;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

public class SpellBinderContainer extends AbstractContainerMenu {
    private final BinderInventory inventory;
    public final ItemStack binder;

    public SpellBinderContainer(int windowId, Inventory playerInv, ItemStack backpack) {
        this(Registry.SPELL_HOLDER.get(), windowId, playerInv, (BinderInventory) ItemAccess.forStack(backpack).getCapability(Capabilities.Item.ITEM), backpack);
    }

    public SpellBinderContainer(MenuType<? extends SpellBinderContainer> containerType, int windowId, Inventory playerInv, BinderInventory inventory, ItemStack binder) {
        super(containerType, windowId);
        this.binder = binder;
        this.inventory = inventory;

        // each page have 10 slots are 5 rows of 2 slots
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 2; ++j) {
                int index = i * 2 + j;
                addSlot(this.makeSlot(inventory, -8 + i * 23, (j % 2 == 0 ? -5 : +14) + j * 20, index));
            }
        }

        // slots from 10 to 20 are in the second page, 5 rows of 3 slots
        int pageoffset = 10;
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 3; ++j) {
                int index = pageoffset + i * 3 + j;
                addSlot(this.makeSlot(inventory, -3 + i * 20, switch (j) {
                    default -> +2;
                    case 1 -> +9;
                    case 2 -> +16;
                } + (pageoffset + j) * 12, index));
            }
        }

        // player inventory
        int offset = offset();
        for (int l = 0; l < 3; ++l) {
            for (int j1 = 0; j1 < 9; ++j1) {
                this.addSlot(new Slot(playerInv, j1 + (l + 1) * 9, 8 + j1 * 18, offset + 84 + l * 18));
            }
        }
        // player hotbar
        for (int i1 = 0; i1 < 9; ++i1) {
            this.addSlot(new Slot(playerInv, i1, 8 + i1 * 18, offset + 142));
        }
    }

    @NotNull
    protected Slot makeSlot(BinderInventory inventory, int y, int x, int index) {
        return new ResourceHandlerSlot(inventory, inventory::setFromMenu, index, x, y) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.getItem() instanceof SpellParchment || stack.getItem() instanceof CasterTome;
            }

            @Override
            public int getMaxStackSize(@NotNull ItemStack stack) {
                if (stack.getItem() instanceof SpellParchment) {
                    AbstractCaster<?> parchmentCaster = SpellCasterRegistry.from(stack);
                    if (parchmentCaster != null && parchmentCaster.getSpell().isEmpty()) {
                        return super.getMaxStackSize(stack);
                    }
                }
                return 1;
            }

        };
    }

    @Override
    public void removed(Player playerIn) {
        playerIn.level().playSound(null, playerIn.blockPosition(), SoundEvents.ARMOR_EQUIP_LEATHER.value(), SoundSource.PLAYERS, 1, 1);
        super.removed(playerIn);
    }

    public int offset() {
        return 50;
    }

    @Override
    public boolean stillValid(@NotNull Player playerIn) {
        return playerIn.getItemInHand(InteractionHand.MAIN_HAND) == binder
                || playerIn.getItemInHand(InteractionHand.OFF_HAND) == binder;
    }

    @Nonnull
    @Override
    public ItemStack quickMoveStack(@NotNull Player playerIn, int index) {
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack itemstack = slot.getItem();
            copy = itemstack.copy();
            if (index < this.inventory.size()) {
                if (!this.moveItemStackTo(itemstack, this.inventory.size(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack, 0, this.inventory.size(), false)) {
                return ItemStack.EMPTY;
            }

            if (itemstack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return copy;
    }

}
