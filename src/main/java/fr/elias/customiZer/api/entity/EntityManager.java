package fr.elias.customiZer.api.entity;

import org.bukkit.Location;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Owner-thread service. Instance IDs are the persistent living base UUIDs. */
public interface EntityManager {
    Set<String> definitions();

    Optional<CustomEntity> find(UUID id);

    /** Synchronous spawn: caller must own the location (Paper server thread or Folia region). */
    CustomEntity spawn(String definitionId, Location location);

    /** Dispatch a spawn to its location owner and return only its detached persistent ID. */
    default java.util.concurrent.CompletionStage<UUID> spawnAsync(String definitionId,Location location){
        return java.util.concurrent.CompletableFuture.failedFuture(new UnsupportedOperationException("Owner-routed spawning unavailable"));
    }

    /** Dispatch an action to the current loaded generation. Do not retain the entity or block the owner.
     * False means the generation is unavailable or retired before admission. Continuations
     * need not execute on the actor owner.
     */
    default java.util.concurrent.CompletionStage<Boolean> withEntity(UUID id,java.util.function.Consumer<CustomEntity> action){
        return java.util.concurrent.CompletableFuture.failedFuture(new UnsupportedOperationException("Owner-routed entity access unavailable"));
    }
}
