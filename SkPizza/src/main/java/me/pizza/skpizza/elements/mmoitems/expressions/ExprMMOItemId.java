package me.pizza.skpizza.elements.mmoitems.expressions;

import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.expressions.base.SimplePropertyExpression;
import io.lumine.mythic.lib.api.item.NBTItem;

import org.jspecify.annotations.Nullable;

public class ExprMMOItemId extends SimplePropertyExpression<ItemType, String> {

    static {
        register(ExprMMOItemId.class, String.class, "mmoitem id", "itemtypes");
    }

    @Override
    public @Nullable String convert(ItemType item) {
        NBTItem nbt = NBTItem.get(item.getRandom());
        return (nbt.hasType()) ? nbt.getString("MMOITEMS_ITEM_ID") : null;
    }

    @Override
    public Class<? extends String> getReturnType() {
        return String.class;
    }

    @Override
    protected String getPropertyName() {
        return "mmoitem id";
    }
}
