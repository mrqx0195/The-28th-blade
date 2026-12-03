package net.mrqx.slashblade.teblade.event;

import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;

public abstract class OrbEvent extends LivingEvent implements ICancellableEvent {
    private final ItemStack orb;
    private final ItemStack blade;
    private final ISlashBladeState state;
    
    public OrbEvent(LivingEntity entity, ItemStack orb, ItemStack blade, ISlashBladeState state) {
        super(entity);
        this.orb = orb;
        this.blade = blade;
        this.state = state;
    }
    
    public ItemStack getOrb() {
        return this.orb;
    }
    
    public ItemStack getBlade() {
        return this.blade;
    }
    
    public ISlashBladeState getState() {
        return this.state;
    }
    
    public static class Red extends OrbEvent {
        private final ItemEntityPickupEvent.Pre originalEvent;
        private int killCountAddition;
        
        public Red(LivingEntity entity, ItemStack itemStack, ItemStack blade, ISlashBladeState state, int killCountAddition, ItemEntityPickupEvent.Pre originalEvent) {
            super(entity, itemStack, blade, state);
            this.killCountAddition = killCountAddition;
            this.originalEvent = originalEvent;
        }
        
        public int getKillCountAddition() {
            return this.killCountAddition;
        }
        
        public void setKillCountAddition(int killCountAddition) {
            this.killCountAddition = killCountAddition;
        }
        
        public ItemEntityPickupEvent.Pre getOriginalEvent() {
            return originalEvent;
        }
    }
    
    public static class Green extends OrbEvent {
        private final ItemEntityPickupEvent.Pre originalEvent;
        private int healthAddition;
        
        public Green(LivingEntity entity, ItemStack itemStack, ItemStack blade, ISlashBladeState state, int healthAddition, ItemEntityPickupEvent.Pre originalEvent) {
            super(entity, itemStack, blade, state);
            this.healthAddition = healthAddition;
            this.originalEvent = originalEvent;
        }
        
        public int getHealthAddition() {
            return this.healthAddition;
        }
        
        public void setHealthAddition(int healthAddition) {
            this.healthAddition = healthAddition;
        }
        
        public ItemEntityPickupEvent.Pre getOriginalEvent() {
            return originalEvent;
        }
    }
    
    public static class White extends OrbEvent {
        private final ItemEntityPickupEvent.Pre originalEvent;
        private long rankPointAddition;
        
        public White(LivingEntity entity, ItemStack itemStack, ItemStack blade, ISlashBladeState state, long rankPointAddition, ItemEntityPickupEvent.Pre originalEvent) {
            super(entity, itemStack, blade, state);
            this.rankPointAddition = rankPointAddition;
            this.originalEvent = originalEvent;
        }
        
        public long getRankPointAddition() {
            return this.rankPointAddition;
        }
        
        public void setRankPointAddition(long rankPointAddition) {
            this.rankPointAddition = rankPointAddition;
        }
        
        public ItemEntityPickupEvent.Pre getOriginalEvent() {
            return originalEvent;
        }
    }
    
    public static class Gold extends OrbEvent {
        private final LivingDeathEvent originalEvent;
        
        public Gold(LivingEntity entity, ItemStack itemStack, ItemStack blade, ISlashBladeState state, LivingDeathEvent originalEvent) {
            super(entity, itemStack, blade, state);
            this.originalEvent = originalEvent;
        }
        
        public LivingDeathEvent getOriginalEvent() {
            return this.originalEvent;
        }
    }
}
