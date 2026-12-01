package alexthw.not_enough_glyphs.common.spellbinder;

import alexthw.not_enough_glyphs.init.Registry;
import com.hollingsworth.arsnouveau.api.registry.SpellCasterRegistry;
import com.hollingsworth.arsnouveau.api.spell.Spell;
import net.minecraft.core.component.DataComponents;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemAccessItemHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class BinderInventory extends ItemAccessItemHandler {
    public BinderInventory(ItemAccess access) {
        super(access, DataComponents.CONTAINER, 25);
    }

    @Override
    protected ItemResource update(ItemResource accessResource, int index, ItemResource newResource, int amount) {
        var updatedContainer = super.update(accessResource, index, newResource, amount);
        var caster = accessResource.get(Registry.SPELL_BINDER_CASTER.get());
        if (caster == null || updatedContainer == null) {
            return updatedContainer;
        }
        var parchment = SpellCasterRegistry.from(newResource.toStack(amount));
        Spell spell = parchment == null ? new Spell() : parchment.getSpell();
        return updatedContainer.with(Registry.SPELL_BINDER_CASTER.get(), caster.setSpell(spell, index));
    }

    void setFromMenu(int index, ItemResource resource, int amount) {
        var current = itemAccess.getResource();
        if (!current.is(validItem) || itemAccess.getAmount() != 1) {
            return;
        }
        var updated = update(current, index, resource, amount);
        try (var transaction = Transaction.openRoot()) {
            if (itemAccess.exchange(updated, 1, transaction) == 1) {
                transaction.commit();
            }
        }
    }
}
