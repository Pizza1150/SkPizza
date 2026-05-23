package me.pizza.skpizza.elements.mmoitems.expressions;

import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.expressions.base.SimplePropertyExpression;
import io.lumine.mythic.lib.api.item.NBTItem;

import org.jspecify.annotations.Nullable;

public class ExprMMOItemType extends SimplePropertyExpression<ItemType, String> {

    static {
        register(ExprMMOItemType.class, String.class, "mmoitem type", "itemtypes");
    }

    @Override
    public @Nullable String convert(ItemType item) {
        NBTItem nbt = NBTItem.get(item.getRandom());
        return (nbt.hasType()) ? nbt.getType() : null;
    }

    @Override
    public Class<? extends String> getReturnType() {
        return String.class;
    }

    @Override
    protected String getPropertyName() {
        return "mmoitem type";
    }
}
