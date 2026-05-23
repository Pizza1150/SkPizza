package me.pizza.skpizza.elements.mythicmobs.expressions;

import ch.njol.skript.expressions.base.SimplePropertyExpression;
import io.lumine.mythic.bukkit.MythicBukkit;

import org.bukkit.entity.Entity;
import org.jspecify.annotations.Nullable;

public class ExprMythicMobId extends SimplePropertyExpression<Entity, String> {

    static {
        register(ExprMythicMobId.class, String.class, "mythic[ ]mob id", "entities");
    }

    @Override
    public @Nullable String convert(Entity entity) {
        return MythicBukkit.inst().getAPIHelper().getMythicMobInstance(entity).getMobType();
    }

    @Override
    public Class<? extends String> getReturnType() {
        return String.class;
    }

    @Override
    protected String getPropertyName() {
        return "mythicmob id";
    }
}
