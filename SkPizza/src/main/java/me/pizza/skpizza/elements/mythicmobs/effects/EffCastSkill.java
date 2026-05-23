package me.pizza.skpizza.elements.mythicmobs.effects;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import io.lumine.mythic.bukkit.MythicBukkit;

import java.util.List;

import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;

public class EffCastSkill extends Effect {

    static {
        Skript.registerEffect(EffCastSkill.class,
                "make %entity% cast [mythic] skill %string% [to %-entities%]");
    }

    private Expression<Entity> casterExpr;
    private Expression<String> skillExpr;
    private @Nullable Expression<Entity> targetsExpr;

    @Override
    public boolean init(Expression<?>[] expressions, int matchedPattern, Kleenean kleenean, SkriptParser.ParseResult parseResult) {
        casterExpr = (Expression<Entity>) expressions[0];
        skillExpr = (Expression<String>) expressions[1];
        targetsExpr = (Expression<Entity>) expressions[2];

        return true;
    }

    @Override
    protected void execute(Event event) {
        Entity caster = casterExpr.getSingle(event);
        String skill = skillExpr.getSingle(event);

        if (caster == null || skill == null) return;

        if (targetsExpr == null) {
            MythicBukkit.inst().getAPIHelper().castSkill(caster, skill);
        } else {
            List<Entity> targets = List.of(targetsExpr.getAll(event));
            if (targets.isEmpty()) return;

            MythicBukkit.inst().getAPIHelper().castSkill(caster, skill, caster, caster.getLocation(), targets, null, 1);
        }
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return "make " + casterExpr.toString(event, debug) + " cast mythic skill " + skillExpr.toString(event, debug) +
                (targetsExpr != null ? " to " + targetsExpr.toString(event, debug) : "");
    }
}
