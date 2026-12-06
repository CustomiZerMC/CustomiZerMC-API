package fr.elias.customiZer.api.event;

import fr.elias.customiZer.api.entity.CustomEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Fired before a container captures a creature; protection plugins can veto the operation. */
public final class CustomEntityCaptureEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final CustomEntity entity;
    private final Player player;
    private final String containerProfile;
    private boolean cancelled;

    public CustomEntityCaptureEvent(CustomEntity entity, Player player, String containerProfile) {
        this.entity = entity;
        this.player = player;
        this.containerProfile = containerProfile;
    }
    public CustomEntity getEntity() { return entity; }
    public Player getPlayer() { return player; }
    public String getContainerProfile() { return containerProfile; }
    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
