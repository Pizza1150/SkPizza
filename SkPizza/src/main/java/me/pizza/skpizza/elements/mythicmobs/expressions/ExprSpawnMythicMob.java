package me.pizza.skpizza.elements.mythicmobs.expressions;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.ExpressionType;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import io.lumine.mythic.api.exceptions.InvalidMobTypeException;
import io.lumine.mythic.bukkit.MythicBukkit;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;

public class ExprSpawnMythicMob extends SimpleExpression<Entity> {

    static {
        Skript.registerExpression(ExprSpawnMythicMob.class, Entity.class, ExpressionType.COMBINED,
                "spawn mythic[ ]mob %string% at %location% [with level %number%]");
    }

    private Expression<String> mobTypeExpr;
    private Expression<Location> locationExpr;
    private Expression<Number> levelExpr;

    @Override
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        mobTypeExpr = (Expression<String>) exprs[0];
        locationExpr = (Expression<Location>) exprs[1];
        levelExpr = (Expression<Number>) exprs[2];

        return true;
    }

    @Override
    @Nullable
    protected Entity[] get(Event event) {
        String mobType = mobTypeExpr.getSingle(event);
        Location location = locationExpr.getSingle(event);

        if (mobType == null || location == null) return null;

        int level = levelExpr.getSingle(event).intValue();

        if (level < 1) level = 1;

        try {
            return new Entity[]{MythicBukkit.inst().getAPIHelper().spawnMythicMob(mobType, location, level)};
        } catch (InvalidMobTypeException e) {
            return null;
        }
    }

    @Override
    public boolean isSingle() {
        return true;
    }

    @Override
    public Class<? extends Entity> getReturnType() {
        return Entity.class;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return "spawn mythicmob " + mobTypeExpr.toString(event, debug) +
                " at " + locationExpr.toString(event, debug) +
                (levelExpr != null ? " with level " + levelExpr.toString(event, debug) : "");
    }
}