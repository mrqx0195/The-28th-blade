package net.mrqx.slashblade.teblade.registry.combo.dmc3rebellion;

import mods.flammpfeil.slashblade.capability.inputstate.CapabilityInputState;
import mods.flammpfeil.slashblade.capability.inputstate.IInputState;
import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.util.InputCommand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.sbr_core.utils.InputStream;
import net.mrqx.sbr_core.utils.JustSlashArtManager;
import net.mrqx.truepower.combo.ComboCommandsHandler;
import net.mrqx.truepower.config.TruePowerCommonConfig;

import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SequencedMap;

/**
 * @see ComboCommandsHandler
 */
@SuppressWarnings("unused")
public final class DMC3RebellionComboCommands {
    public static boolean isLeftClickTrigger(EnumSet<InputCommand> commands) {
        return commands.contains(InputCommand.L_CLICK)
            || (!commands.contains(InputCommand.R_CLICK) && commands.contains(InputCommand.L_DOWN));
    }
    
    public static ResourceLocation processComboCommand(LivingEntity livingEntity) {
        IInputState inputState = livingEntity.getData(CapabilityInputState.INPUT_STATE.get());
        EnumSet<InputCommand> commands = inputState.getCommands(livingEntity);
        boolean isLeftClick = isLeftClickTrigger(commands);
        ResourceLocation defaultCombo = defaultCombo(livingEntity, commands, isLeftClick);
        ResourceLocation comboSeq = BladeStateAccess.of(livingEntity.getMainHandItem())
            .map(ISlashBladeState::getComboSeq)
            .orElse(ComboStateRegistry.NONE.getId());
        String comboPath = comboSeq.getPath();
        
        if (List.of(
            DMC3RebellionComboStateRegistry.MILLION_STABS_ID,
            DMC3RebellionComboStateRegistry.MILLION_STABS_LOOP_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_START_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_1_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_2_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_3_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_4_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_5_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_6_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_MILLION_STABS_START_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_MILLION_STABS_ID,
            DMC3RebellionComboStateRegistry.DANCE_MACABRE_MILLION_STABS_LOOP_ID,
            DMC3RebellionComboStateRegistry.CRAZY_DANCE_ID,
            DMC3RebellionComboStateRegistry.CRAZY_DANCE_LOOP_ID
        ).contains(comboPath)) {
            return comboSeq;
        }
        
        if (BladeStateAccess.of(livingEntity.getMainHandItem()).isEmpty()
            || livingEntity.level().isClientSide
            || (TruePowerCommonConfig.BLADE_ARTS_NEED_SHIFT.get() && !commands.contains(InputCommand.SNEAK))) {
            return defaultCombo;
        }
        ResourceLocation id;
        InputStream inputStream = InputStream.getOrCreateInputStream(livingEntity);
        SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, ResourceLocation> activeInputs = isLeftClick
            ? DMC3RebellionInputTimeLines.LEFT_INPUTS
            : DMC3RebellionInputTimeLines.RIGHT_INPUTS;
        id = activeInputs.entrySet().stream()
            .filter(entry -> inputStream.checkTimeLineInput(entry.getKey()))
            .findFirst()
            .map(Map.Entry::getValue)
            .orElse(defaultCombo);
        if (!Objects.equals(id, defaultCombo)) {
            JustSlashArtManager.resetJustCount(livingEntity);
        } else if (!isLeftClick && inputStream.checkInputWithTimeLineKeyInput(ComboCommandsHandler.SUPER_SLASH_ARTS_SPRINT_INPUT_KEY)) {
            ResourceLocation ssa = ComboCommandsHandler.tryReleaseSSA(livingEntity);
            if (ssa != null && !ssa.equals(ComboStateRegistry.NONE.getId())) {
                ComboCommandsHandler.prepareDoSSA(livingEntity);
                id = ssa;
            } else {
                id = ComboStateRegistry.NONE.getId();
            }
        }
        return id;
    }
    
    public static ResourceLocation defaultCombo(LivingEntity livingEntity, EnumSet<InputCommand> commands, boolean isLeftClick) {
        return livingEntity.onGround()
            ? defaultGroundCombo(livingEntity, commands, isLeftClick)
            : defaultAerialCombo(livingEntity, commands, isLeftClick);
    }
    
    public static ResourceLocation defaultGroundCombo(LivingEntity livingEntity, EnumSet<InputCommand> commands, boolean isLeftClick) {
        if (isLeftClick) {
            if ((!TruePowerCommonConfig.BLADE_ARTS_NEED_SHIFT.get() || commands.contains(InputCommand.SNEAK))
                && commands.contains(InputCommand.BACK)) {
                return DMC3RebellionComboStateRegistry.DANCE_MACABRE_START.getId();
            }
            return DMC3RebellionComboStateRegistry.PROP_SHREDDER.getId();
        }
        if (!TruePowerCommonConfig.BLADE_ARTS_NEED_SHIFT.get() || commands.contains(InputCommand.SNEAK)) {
            if (commands.contains(InputCommand.BACK)) {
                return DMC3RebellionComboStateRegistry.HIGH_TIME.getId();
            }
            if (commands.contains(InputCommand.FORWARD)) {
                return DMC3RebellionComboStateRegistry.STINGER.getId();
            }
        }
        return DMC3RebellionComboStateRegistry.COMBO_A1.getId();
    }
    
    public static ResourceLocation defaultAerialCombo(LivingEntity livingEntity, EnumSet<InputCommand> commands, boolean isLeftClick) {
        return isLeftClick
            ? DMC3RebellionComboStateRegistry.AERIAL_RAVE_1.getId()
            : DMC3RebellionComboStateRegistry.HELM_BREAKER.getId();
    }
}
