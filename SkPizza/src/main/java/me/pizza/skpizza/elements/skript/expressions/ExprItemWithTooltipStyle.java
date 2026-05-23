package me.pizza.skpizza.elements.skript.expressions;

import ch.njol.skript.Skript;
import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.ExpressionType;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.NamespacedKey;
import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.Nullable;

public class ExprItemWithTooltipStyle extends SimpleExpression<ItemType> {

    static {
        Skript.registerExpression(ExprItemWithTooltipStyle.class, ItemType.class, ExpressionType.COMBINED,
                "%itemtypes% with [tooltip] style %string%");
    }

    private Expression<ItemType> itemsExpr;
    private Expression<String> styleExpr;

    @Override
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        itemsExpr = (Expression<ItemType>) exprs[0];
        styleExpr = (Expression<String>) exprs[1];

        return true;
    }

    @Override
    @Nullable
    protected ItemType[] get(Event event) {
        ItemType[] itemTypes = itemsExpr.getAll(event);
        String style = styleExpr.getSingle(event);

        if (itemTypes == null || itemTypes.length == 0) return null;

        List<ItemType> result = new ArrayList<>();

        for (ItemType type : itemTypes) {
            ItemType clone = type.clone();

            if (style == null) {
                result.add(clone);
                continue;
            }

            ItemMeta meta = clone.getItemMeta();
            NamespacedKey key = NamespacedKey.fromString(style.toLowerCase().trim());

            meta.setTooltipStyle(key);
            clone.setItemMeta(meta);

            result.add(clone);
        }

        return result.toArray(new ItemType[0]);
    }

    @Override
    public boolean isSingle() {
        return false;
    }

    @Override
    public Class<? extends ItemType> getReturnType() {
        return ItemType.class;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return itemsExpr.toString(event, debug) + " with tooltip style " + styleExpr.toString(event, debug);
    }
}