package me.pizza.skpizza.elements.mmoitems.expressions;

import ch.njol.skript.Skript;
import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.ExpressionType;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import net.Indyuce.mmoitems.MMOItems;

import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

public class ExprMMOItem extends SimpleExpression<ItemType> {

    static {
        Skript.registerExpression(ExprMMOItem.class, ItemType.class, ExpressionType.COMBINED,
                "mmoitem [with] type %string% [with] id %string%");
    }

    private Expression<String> typeExpr;
    private Expression<String> idExpr;

    @Override
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        typeExpr = (Expression<String>) exprs[0];
        idExpr = (Expression<String>) exprs[1];

        return true;
    }

    @Override
    @Nullable
    protected ItemType[] get(Event event) {
        String typeStr = typeExpr.getSingle(event);
        String idStr = idExpr.getSingle(event);

        if (typeStr != null && idStr != null) {
            ItemStack item = MMOItems.plugin.getItem(typeStr.toUpperCase(), idStr.toUpperCase());
            if (item != null) {
                return new ItemType[]{new ItemType(item)};
            }
        }
        return null;
    }

    @Override
    public boolean isSingle() {
        return true;
    }

    @Override
    public Class<? extends ItemType> getReturnType() {
        return ItemType.class;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return "mmoitem type " + typeExpr.toString(event, debug) + " id " + idExpr.toString(event, debug);
    }
}