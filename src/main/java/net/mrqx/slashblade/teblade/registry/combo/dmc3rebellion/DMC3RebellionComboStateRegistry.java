package net.mrqx.slashblade.teblade.registry.combo.dmc3rebellion;

import mods.flammpfeil.slashblade.ability.StunManager;
import mods.flammpfeil.slashblade.capability.inputstate.CapabilityInputState;
import mods.flammpfeil.slashblade.capability.inputstate.IInputState;
import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.event.handler.FallHandler;
import mods.flammpfeil.slashblade.registry.combo.BladePoseSpace;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.registry.combo.motion.RootMotionSettings;
import mods.flammpfeil.slashblade.slasharts.Drive;
import mods.flammpfeil.slashblade.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.mrqx.sbr_core.registry.MrqxComboStateRegistry;
import net.mrqx.sbr_core.utils.InputStream;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.playeranim.PlayerAnimationRegistryHandler;
import net.mrqx.slashblade.teblade.registry.combo.TEBladeComboStateRegistry;
import net.mrqx.truepower.event.handler.ComboModifyHandler;
import net.mrqx.truepower.mixin.AccessorServerPlayer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumSet;
import java.util.function.Function;

/**
 * R ：右键
 * <p>
 * L ：左键
 * <p>
 * WASD ：移动键（+锁定）
 * <p>
 * , ：停顿
 * <p>
 * ~ ：此前同此 Combo 的基础
 * <p>
 * - ：长按
 *
 * @see TEBladeComboStateRegistry
 * @see mods.flammpfeil.slashblade.registry.ComboStateRegistry
 */
public final class DMC3RebellionComboStateRegistry {
    public static final DeferredRegister<ComboState> COMBO_STATE = TEBladeComboStateRegistry.COMBO_STATE;
    
    //<editor-fold desc="———————————————————— ID ————————————————————">
    public static final String REBELLION_ID = "dmc3/rebellion";
    public static final String REBELLION_PREFIX = REBELLION_ID + "_";
    public static final String COMBO_PREFIX = REBELLION_PREFIX + "combo_";
    public static final String LOOP_SUFFIX = "_loop";
    public static final String LOOP2_SUFFIX = LOOP_SUFFIX + "2";
    public static final String LOOP3_SUFFIX = LOOP_SUFFIX + "3";
    public static final String END_SUFFIX = "_end";
    public static final String END2_SUFFIX = END_SUFFIX + "2";
    public static final String END3_SUFFIX = END_SUFFIX + "3";
    
    public static final String COMBO_A_PREFIX = COMBO_PREFIX + "a";
    
    public static final String COMBO_A1_ID = COMBO_A_PREFIX + "1";
    public static final String COMBO_A1_END_ID = COMBO_A1_ID + END_SUFFIX;
    public static final String COMBO_A1_END2_ID = COMBO_A1_ID + END2_SUFFIX;
    public static final String COMBO_A1_END3_ID = COMBO_A1_ID + END3_SUFFIX;
    
    public static final String COMBO_A2_ID = COMBO_A_PREFIX + "2";
    public static final String COMBO_A2_END_ID = COMBO_A2_ID + END_SUFFIX;
    public static final String COMBO_A2_END2_ID = COMBO_A2_ID + END2_SUFFIX;
    
    public static final String COMBO_A3_ID = COMBO_A_PREFIX + "3";
    public static final String COMBO_A3_END_ID = COMBO_A3_ID + END_SUFFIX;
    
    public static final String COMBO_B_PREFIX = COMBO_PREFIX + "b";
    
    public static final String COMBO_B2_ID = COMBO_B_PREFIX + "2";
    public static final String COMBO_B2_END_ID = COMBO_B2_ID + END_SUFFIX;
    public static final String COMBO_B2_END2_ID = COMBO_B2_ID + END2_SUFFIX;
    
    public static final String COMBO_B3_ID = COMBO_B_PREFIX + "3";
    public static final String COMBO_B3_END_ID = COMBO_B3_ID + END_SUFFIX;
    
    public static final String AERIAL_RAVE_PREFIX = REBELLION_PREFIX + "aerial_rave_";
    
    public static final String AERIAL_RAVE_1_ID = AERIAL_RAVE_PREFIX + "1";
    public static final String AERIAL_RAVE_1_END_ID = AERIAL_RAVE_1_ID + END_SUFFIX;
    public static final String AERIAL_RAVE_1_END2_ID = AERIAL_RAVE_1_ID + END2_SUFFIX;
    
    public static final String AERIAL_RAVE_2_ID = AERIAL_RAVE_PREFIX + "2";
    public static final String AERIAL_RAVE_2_END_ID = AERIAL_RAVE_2_ID + END_SUFFIX;
    public static final String AERIAL_RAVE_2_END2_ID = AERIAL_RAVE_2_ID + END2_SUFFIX;
    
    public static final String AERIAL_RAVE_3_ID = AERIAL_RAVE_PREFIX + "3";
    public static final String AERIAL_RAVE_3_END_ID = AERIAL_RAVE_3_ID + END_SUFFIX;
    public static final String AERIAL_RAVE_3_END2_ID = AERIAL_RAVE_3_ID + END2_SUFFIX;
    
    public static final String AERIAL_RAVE_4_ID = AERIAL_RAVE_PREFIX + "4";
    public static final String AERIAL_RAVE_4_END_ID = AERIAL_RAVE_4_ID + END_SUFFIX;
    
    public static final String STINGER_ID = REBELLION_PREFIX + "stinger";
    public static final String STINGER_LOOP_ID = STINGER_ID + LOOP_SUFFIX;
    public static final String STINGER_END_ID = STINGER_ID + END_SUFFIX;
    public static final String STINGER_END2_ID = STINGER_ID + END2_SUFFIX;
    public static final String STINGER_END3_ID = STINGER_ID + END3_SUFFIX;
    
    public static final String MILLION_STABS_ID = REBELLION_PREFIX + "million_stabs";
    public static final String MILLION_STABS_START_ID = MILLION_STABS_ID + "_start";
    public static final String MILLION_STABS_LOOP_ID = MILLION_STABS_ID + LOOP_SUFFIX;
    public static final String MILLION_STABS_END_ID = MILLION_STABS_ID + END_SUFFIX;
    public static final String MILLION_STABS_END2_ID = MILLION_STABS_ID + END2_SUFFIX;
    
    public static final String HIGH_TIME_ID = REBELLION_PREFIX + "high_time";
    public static final String HIGH_TIME_END_ID = HIGH_TIME_ID + END_SUFFIX;
    
    public static final String HIGH_TIME_JUMP_ID = HIGH_TIME_ID + "_jump";
    public static final String HIGH_TIME_JUMP_END_ID = HIGH_TIME_JUMP_ID + END_SUFFIX;
    
    public static final String HELM_BREAKER_ID = REBELLION_PREFIX + "helm_breaker";
    public static final String HELM_BREAKER_END_ID = HELM_BREAKER_ID + END_SUFFIX;
    public static final String HELM_BREAKER_END2_ID = HELM_BREAKER_ID + END2_SUFFIX;
    
    public static final String PROP_SHREDDER_ID = REBELLION_PREFIX + "prop_shredder";
    public static final String PROP_SHREDDER_END_ID = PROP_SHREDDER_ID + END_SUFFIX;
    public static final String PROP_SHREDDER_END2_ID = PROP_SHREDDER_ID + END2_SUFFIX;
    
    public static final String PROP_SHREDDER_2_ID = PROP_SHREDDER_ID + "_2";
    public static final String PROP_SHREDDER_2_END_ID = PROP_SHREDDER_2_ID + END_SUFFIX;
    
    public static final String DRIVE_ID = REBELLION_PREFIX + "drive";
    public static final String DRIVE_LOOP_ID = DRIVE_ID + LOOP_SUFFIX;
    public static final String DRIVE_END_ID = DRIVE_ID + END_SUFFIX;
    public static final String DRIVE_END2_ID = DRIVE_ID + END2_SUFFIX;
    
    public static final String DANCE_MACABRE = REBELLION_PREFIX + "dance_macabre";
    public static final String DANCE_MACABRE_PREFIX = DANCE_MACABRE + "_";
    public static final String DANCE_MACABRE_START_ID = DANCE_MACABRE_PREFIX + "start";
    public static final String DANCE_MACABRE_END_ID = DANCE_MACABRE + END_SUFFIX;
    public static final String DANCE_MACABRE_1_ID = DANCE_MACABRE_PREFIX + "1";
    public static final String DANCE_MACABRE_2_ID = DANCE_MACABRE_PREFIX + "2";
    public static final String DANCE_MACABRE_3_ID = DANCE_MACABRE_PREFIX + "3";
    public static final String DANCE_MACABRE_4_ID = DANCE_MACABRE_PREFIX + "4";
    public static final String DANCE_MACABRE_5_ID = DANCE_MACABRE_PREFIX + "5";
    public static final String DANCE_MACABRE_6_ID = DANCE_MACABRE_PREFIX + "6";
    public static final String DANCE_MACABRE_MILLION_STABS_ID = DANCE_MACABRE_PREFIX + "million_stabs";
    public static final String DANCE_MACABRE_MILLION_STABS_START_ID = DANCE_MACABRE_MILLION_STABS_ID + "_start";
    public static final String DANCE_MACABRE_MILLION_STABS_LOOP_ID = DANCE_MACABRE_MILLION_STABS_ID + LOOP_SUFFIX;
    
    public static final String CRAZY_DANCE_ID = REBELLION_PREFIX + "crazy_dance";
    public static final String CRAZY_DANCE_LOOP_ID = CRAZY_DANCE_ID + LOOP_SUFFIX;
    public static final String CRAZY_DANCE_END_ID = CRAZY_DANCE_ID + END_SUFFIX;
    
    public static final ResourceLocation REBELLION_MOTION_LOC = TEBlade.vmdLocBlade(REBELLION_ID);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Key ————————————————————">
    private static final String DRIVE_CHARGE_TICK_KEY = TEBlade.MODID + ".dmc3_rebellion.drive_charge_tick";
    private static final String DRIVE_CHARGE_LEVEL_KEY = TEBlade.MODID + ".dmc3_rebellion.drive_charge_level";
    private static final String MILLION_STABS_MASH_KEY = TEBlade.MODID + ".dmc3_rebellion.million_stabs_mash";
    
    private static final InputStream.TimeLineKeyInput LEFT_CLICK_INPUT_KEY = new InputStream.TimeLineKeyInput(3, 0,
        InputCommand.L_CLICK, EnumSet.noneOf(InputCommand.class), InputStream.InputType.START);
    private static final InputStream.TimeLineKeyInput RIGHT_CLICK_INPUT_KEY = new InputStream.TimeLineKeyInput(3, 0,
        InputCommand.R_CLICK, EnumSet.noneOf(InputCommand.class), InputStream.InputType.START);
    //</editor-fold>
    
    public static final DeferredHolder<ComboState, ComboState> REBELLION_STANDBY = COMBO_STATE.register(REBELLION_PREFIX + "standby",
        ComboState.Builder.newInstance().startAndEnd(0, 1).loop().timeout(1000).motionLoc(REBELLION_MOTION_LOC)
            .enableLeftClickCombo()
            .next(DMC3RebellionComboCommands::processComboCommand)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            ::build);
    
    public static ResourceLocation currentSeqOrNone(LivingEntity entity) {
        return BladeStateAccess.of(entity.getMainHandItem())
            .map(ISlashBladeState::getComboSeq)
            .orElse(MrqxComboStateRegistry.NONE_COMBO);
    }
    
    public static boolean isLeftClickTrigger(LivingEntity entity) {
        EnumSet<InputCommand> commands = entity.getData(CapabilityInputState.INPUT_STATE.get()).getCommands(entity);
        return DMC3RebellionComboCommands.isLeftClickTrigger(commands);
    }
    
    public static boolean isRightClickTrigger(LivingEntity entity) {
        EnumSet<InputCommand> commands = entity.getData(CapabilityInputState.INPUT_STATE.get()).getCommands(entity);
        return commands.contains(InputCommand.R_CLICK)
            || (!commands.contains(InputCommand.L_CLICK) && commands.contains(InputCommand.R_DOWN));
    }
    
    public static Function<LivingEntity, ResourceLocation> leftClickNext(Function<LivingEntity, ResourceLocation> target) {
        return entity -> isLeftClickTrigger(entity) ? target.apply(entity) : currentSeqOrNone(entity);
    }
    
    public static Function<LivingEntity, ResourceLocation> rightClickNext(Function<LivingEntity, ResourceLocation> target) {
        return entity -> isRightClickTrigger(entity) ? target.apply(entity) : currentSeqOrNone(entity);
    }
    
    public static Function<LivingEntity, ResourceLocation> leftClickNextFromFrame(int timeoutFrame, Function<LivingEntity, ResourceLocation> target) {
        return ComboState.TimeoutNext.buildFromFrame(timeoutFrame, leftClickNext(target));
    }
    
    public static Function<LivingEntity, ResourceLocation> rightClickNextFromFrame(int timeoutFrame, Function<LivingEntity, ResourceLocation> target) {
        return ComboState.TimeoutNext.buildFromFrame(timeoutFrame, rightClickNext(target));
    }
    
    public static final Function<LivingEntity, ResourceLocation> MILLION_STABS_COMBO_NEXT = rightClickNext(entity -> {
        long elapsed = ComboState.getElapsed(entity);
        if (elapsed < 5) {
            return TEBlade.prefix(MILLION_STABS_START_ID);
        } else if (elapsed > 15) {
            return MrqxComboStateRegistry.NONE_COMBO;
        }
        return currentSeqOrNone(entity);
    });
    
    public static boolean isHoldingRight(LivingEntity entity) {
        return entity.getData(CapabilityInputState.INPUT_STATE.get()).getCommands(entity).contains(InputCommand.R_DOWN);
    }
    
    public static boolean isLeftClickPressed(LivingEntity entity) {
        return !entity.level().isClientSide()
            && InputStream.getOrCreateInputStream(entity).checkInputWithTimeLineKeyInput(LEFT_CLICK_INPUT_KEY);
    }
    
    public static boolean isRightClickPressed(LivingEntity entity) {
        return !entity.level().isClientSide()
            && InputStream.getOrCreateInputStream(entity).checkInputWithTimeLineKeyInput(RIGHT_CLICK_INPUT_KEY);
    }
    
    private static RootMotionSettings rebellionRootMotion(double visualOriginFrame) {
        return RootMotionSettings.horizontal()
            .motionLoc(PlayerAnimationRegistryHandler.REBELLION_VMD)
            .visualOriginFrame(visualOriginFrame)
            .build();
    }
    
    //<editor-fold desc="———————————————————— Combo A ————————————————————">
    /*
        在地面：
        R R R
        
        ~,R → Combo B
    */
    public static final DeferredHolder<ComboState, ComboState> COMBO_A1 = COMBO_STATE.register(COMBO_A1_ID,
        ComboState.Builder.newInstance().startAndEnd(21, 38).priority(100).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(rightClickNextFromFrame(10, entity -> TEBlade.prefix(COMBO_A2_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A1_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(7), entity -> AttackManager.doSlash(entity, 100, false, false, 0.8))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A1_END = COMBO_STATE.register(COMBO_A1_END_ID,
        ComboState.Builder.newInstance().startAndEnd(38, 44).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(21)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(rightClickNext(entity -> TEBlade.prefix(COMBO_B2_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A1_END2_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A1_END2 = COMBO_STATE.register(COMBO_A1_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(44, 62).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(21)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A1_END3_ID))::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A1_END3 = COMBO_STATE.register(COMBO_A1_END3_ID,
        ComboState.Builder.newInstance().startAndEnd(62, 68).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(21)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A2 = COMBO_STATE.register(COMBO_A2_ID,
        ComboState.Builder.newInstance().startAndEnd(69, 85).priority(100).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(rightClickNextFromFrame(10, entity -> TEBlade.prefix(COMBO_A3_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(6), entity -> AttackManager.doSlash(entity, -40, false, false, 0.8))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A2_END = COMBO_STATE.register(COMBO_A2_END_ID,
        ComboState.Builder.newInstance().startAndEnd(85, 111).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(69)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A2_END2_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A2_END2 = COMBO_STATE.register(COMBO_A2_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(111, 121).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(69)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A3 = COMBO_STATE.register(COMBO_A3_ID,
        ComboState.Builder.newInstance().startAndEnd(122, 169).priority(100).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(ComboState.TimeoutNext.buildFromFrame(19, MrqxComboStateRegistry.NONE_COMBO_FUNCTION))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A3_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(6), entity -> AttackManager.doSlash(entity, 40, Vec3.ZERO, false, false, 1.3, KnockBacks.smash))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_A3_END = COMBO_STATE.register(COMBO_A3_END_ID,
        ComboState.Builder.newInstance().startAndEnd(169, 178).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(122)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Combo B ————————————————————">
    /*
        在地面：
        R,R R
        
            ~RR... → Million Stabs
    */
    public static final DeferredHolder<ComboState, ComboState> COMBO_B2 = COMBO_STATE.register(COMBO_B2_ID,
        ComboState.Builder.newInstance().startAndEnd(179, 214).priority(100).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(rightClickNextFromFrame(25, entity -> TEBlade.prefix(COMBO_B3_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_B2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(7), entity -> AttackManager.doSlash(entity, -5, false, false, 0.6))
                .put((int) TimeValueHelper.getTicksFromFrames(14), entity -> AttackManager.doSlash(entity, -10, false, false, 0.5))
                .put((int) TimeValueHelper.getTicksFromFrames(23), entity -> AttackManager.doSlash(entity, 15, false, false, 0.8))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_B2_END = COMBO_STATE.register(COMBO_B2_END_ID,
        ComboState.Builder.newInstance().startAndEnd(214, 232).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(179)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_B2_END2_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_B2_END2 = COMBO_STATE.register(COMBO_B2_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(232, 239).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(179)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_B3 = COMBO_STATE.register(COMBO_B3_ID,
        ComboState.Builder.newInstance().startAndEnd(240, 279).priority(100).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MILLION_STABS_COMBO_NEXT)
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_B3_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> AttackManager.doSlash(entity, -45, Vec3.ZERO, false, false, 1.3, KnockBacks.smash))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> COMBO_B3_END = COMBO_STATE.register(COMBO_B3_END_ID,
        ComboState.Builder.newInstance().startAndEnd(279, 296).priority(100).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(240)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Aerial Rave ————————————————————">
    /*
        在空中：
        L L L L
    */
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_1 = COMBO_STATE.register(AERIAL_RAVE_1_ID,
        ComboState.Builder.newInstance().startAndEnd(492, 506).priority(80).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY).aerial()
            .next(leftClickNextFromFrame(10, entity -> TEBlade.prefix(AERIAL_RAVE_2_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_1_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(5), entity -> AttackManager.doSlash(entity, 100, false, false, 0.6))
                .build())
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_1_END = COMBO_STATE.register(AERIAL_RAVE_1_END_ID,
        ComboState.Builder.newInstance().startAndEnd(506, 512).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(492)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_1_END2_ID))
            .addTickAction(FallHandler::fallDecrease)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_1_END2 = COMBO_STATE.register(AERIAL_RAVE_1_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(512, 520).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(492)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_2 = COMBO_STATE.register(AERIAL_RAVE_2_ID,
        ComboState.Builder.newInstance().startAndEnd(521, 533).priority(80).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY).aerial()
            .next(leftClickNextFromFrame(5, entity -> TEBlade.prefix(AERIAL_RAVE_3_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(4), entity -> AttackManager.doSlash(entity, -20, false, false, 0.6))
                .build())
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_2_END = COMBO_STATE.register(AERIAL_RAVE_2_END_ID,
        ComboState.Builder.newInstance().startAndEnd(533, 540).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(521)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_2_END2_ID))
            .addTickAction(FallHandler::fallDecrease)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_2_END2 = COMBO_STATE.register(AERIAL_RAVE_2_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(540, 549).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(521)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_3 = COMBO_STATE.register(AERIAL_RAVE_3_ID,
        ComboState.Builder.newInstance().startAndEnd(550, 564).priority(80).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY).aerial()
            .next(leftClickNextFromFrame(6, entity -> TEBlade.prefix(AERIAL_RAVE_4_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_3_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(5), entity -> AttackManager.doSlash(entity, 210, false, false, 0.6))
                .build())
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_3_END = COMBO_STATE.register(AERIAL_RAVE_3_END_ID,
        ComboState.Builder.newInstance().startAndEnd(564, 570).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(550)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_3_END2_ID))
            .addTickAction(FallHandler::fallDecrease)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_3_END2 = COMBO_STATE.register(AERIAL_RAVE_3_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(570, 578).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(550)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_4 = COMBO_STATE.register(AERIAL_RAVE_4_ID,
        ComboState.Builder.newInstance().startAndEnd(579, 598).priority(80).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(6, MrqxComboStateRegistry.NONE_COMBO_FUNCTION))
            .nextOfTimeout(entity -> TEBlade.prefix(AERIAL_RAVE_4_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(5), entity -> AttackManager.doSlash(entity, 15, false, false, 0.9))
                .build())
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> AERIAL_RAVE_4_END = COMBO_STATE.register(AERIAL_RAVE_4_END_ID,
        ComboState.Builder.newInstance().startAndEnd(598, 607).priority(80).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(579)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Stinger / Million Stabs ————————————————————">
    /*
        在地面：
        W+R
          ~RR... → Million Stabs（跳过 start）
    */
    public static final DeferredHolder<ComboState, ComboState> STINGER = COMBO_STATE.register(STINGER_ID,
        ComboState.Builder.newInstance().startAndEnd(387, 392).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(STINGER_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(STINGER_LOOP_ID))::build);
    
    public static final DeferredHolder<ComboState, ComboState> STINGER_LOOP = COMBO_STATE.register(STINGER_LOOP_ID,
        ComboState.Builder.newInstance().startAndEnd(393, 397).loop().timeout(170).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(STINGER_LOOP_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(STINGER_END_ID))
            .addTickAction(entity -> {
                ComboModifyHandler.step(entity, 1);
                // 打桩大约 10 判
                AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.13f, true, true, true);
            })
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> STINGER_END = COMBO_STATE.register(STINGER_END_ID,
        ComboState.Builder.newInstance().startAndEnd(398, 401).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MILLION_STABS_COMBO_NEXT)
            .nextOfTimeout(entity -> TEBlade.prefix(STINGER_END2_ID))
            .clickAction(entity -> {
                if (entity.onGround()) {
                    entity.setDeltaMovement(entity.getDeltaMovement().multiply(0, 1, 0));
                }
                AttackManager.areaAttack(entity, KnockBacks.smash.action, 1f, true, true, false);
            })
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> STINGER_END2 = COMBO_STATE.register(STINGER_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(401, 429).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(398)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(STINGER_END3_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> STINGER_END3 = COMBO_STATE.register(STINGER_END3_ID,
        ComboState.Builder.newInstance().startAndEnd(429, 438).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(398)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> MILLION_STABS_START = COMBO_STATE.register(MILLION_STABS_START_ID,
        ComboState.Builder.newInstance().startAndEnd(297, 301).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(MILLION_STABS_START_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(MILLION_STABS_ID))::build);
    
    public static final DeferredHolder<ComboState, ComboState> MILLION_STABS = COMBO_STATE.register(MILLION_STABS_ID,
        ComboState.Builder.newInstance().startAndEnd(301, 319).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(297)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(rightClickNextFromFrame(10, entity -> TEBlade.prefix(MILLION_STABS_LOOP_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(MILLION_STABS_LOOP_ID))
            .addClickAction(entity -> entity.getPersistentData().putInt(MILLION_STABS_MASH_KEY, 0))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(4), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(10), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(14), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> MILLION_STABS_LOOP = COMBO_STATE.register(MILLION_STABS_LOOP_ID,
        ComboState.Builder.newInstance().startAndEnd(319, 331).loop().priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(297)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(ComboState.TimeoutNext.buildFromFrame(5, entity -> TEBlade.prefix(MILLION_STABS_LOOP_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(MILLION_STABS_END_ID))
            // 连打计数：每一次左键都让本段重来一次，不连打则由 nextOfTimeout 收尾
            .addTickAction(entity -> {
                if (!isRightClickPressed(entity) || ComboState.getElapsed(entity) < 4) {
                    return;
                }
                CompoundTag persistentData = entity.getPersistentData();
                persistentData.putInt(MILLION_STABS_MASH_KEY, persistentData.getInt(MILLION_STABS_MASH_KEY) + 1);
                BladeStateAccess.of(entity.getMainHandItem())
                    .ifPresent(state -> state.updateComboSeq(entity, TEBlade.prefix(MILLION_STABS_LOOP_ID)));
            })
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(0), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(4), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(8), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> MILLION_STABS_END = COMBO_STATE.register(MILLION_STABS_END_ID,
        ComboState.Builder.newInstance().startAndEnd(332, 378).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(MILLION_STABS_END_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(MILLION_STABS_END2_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> AttackManager.areaAttack(entity, KnockBacks.smash.action, 1.5f, true, true, false))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> MILLION_STABS_END2 = COMBO_STATE.register(MILLION_STABS_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(378, 386).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(332)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— High Time (Jump) ————————————————————">
    /*
        在地面：
        S+R
        
          ~-- → High Time Jump
    */
    public static final DeferredHolder<ComboState, ComboState> HIGH_TIME = COMBO_STATE.register(HIGH_TIME_ID,
        ComboState.Builder.newInstance().startAndEnd(439, 462).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(HIGH_TIME_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(HIGH_TIME_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(10), entity -> AttackManager.doSlash(entity, 267, Vec3.ZERO, false, false, 0.8, KnockBacks.toss))
                .put((int) TimeValueHelper.getTicksFromFrames(10) + 1, entity ->
                    BladeStateAccess.of(entity.getMainHandItem()).ifPresent(state -> {
                        IInputState inputState = entity.getData(CapabilityInputState.INPUT_STATE.get());
                        EnumSet<InputCommand> commands = inputState.getCommands(entity);
                        
                        if (commands.contains(InputCommand.R_DOWN)) {
                            state.updateComboSeq(entity, TEBlade.prefix(HIGH_TIME_JUMP_ID));
                        }
                    })
                )
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> HIGH_TIME_END = COMBO_STATE.register(HIGH_TIME_END_ID,
        ComboState.Builder.newInstance().startAndEnd(462, 466).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(439)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    // ————————————————————
    public static final DeferredHolder<ComboState, ComboState> HIGH_TIME_JUMP = COMBO_STATE.register(HIGH_TIME_JUMP_ID,
        ComboState.Builder.newInstance().startAndEnd(467, 484).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(HIGH_TIME_JUMP_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(HIGH_TIME_JUMP_END_ID))
            .clickAction(entity -> {
                Vec3 motion = entity.getDeltaMovement();
                entity.setDeltaMovement(motion.x, 0.8, motion.z);
                entity.setOnGround(false);
                entity.hasImpulse = true;
            })
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> HIGH_TIME_JUMP_END = COMBO_STATE.register(HIGH_TIME_JUMP_END_ID,
        ComboState.Builder.newInstance().startAndEnd(484, 491).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(467)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Helm Breaker ————————————————————">
    /*
        在空中：
        R
    */
    public static final DeferredHolder<ComboState, ComboState> HELM_BREAKER = COMBO_STATE.register(HELM_BREAKER_ID,
        ComboState.Builder.newInstance().startAndEnd(608, 618).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(HELM_BREAKER_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(HELM_BREAKER_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(8), entity -> {
                    Level level = entity.level();
                    BlockPos.MutableBlockPos pos = entity.blockPosition().mutable();
                    while (level.getBlockState(pos).isAir() && level.getMinBuildHeight() <= pos.getY()) {
                        pos.move(Direction.DOWN);
                    }
                    double d = entity.getY() - pos.getY();
                    double reach = TargetSelector.getResolvedReach(entity);
                    AABB aabb = TargetSelector.getResolvedAxisAligned(entity.getBoundingBox(), entity.getLookAngle(), reach);
                    aabb.setMinY(pos.getY() - reach);
                    
                    for (Entity e : TargetSelector.getTargettableEntitiesWithinAABB(level, entity, aabb, reach)) {
                        if (e instanceof LivingEntity living) {
                            KnockBacks.meteor.action.accept(living);
                        }
                        AttackManager.doMeleeAttack(entity, e, true, true, (float) Math.clamp(0.6 * d, 0.6, 2));
                    }
                    
                    entity.setPos(entity.getX(), pos.getY() + 1, entity.getZ());
                    entity.move(MoverType.SELF, new Vec3(0, -1, 0));
                    entity.hurtMarked = true;
                    entity.refreshDimensions();
                    entity.setOnGround(true);
                    if (entity instanceof AccessorServerPlayer serverPlayer) {
                        serverPlayer.setIsChangingDimension(true);
                    }
                })
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> HELM_BREAKER_END = COMBO_STATE.register(HELM_BREAKER_END_ID,
        ComboState.Builder.newInstance().startAndEnd(618, 642).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(608)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(HELM_BREAKER_END2_ID))
            .clickAction(entity -> AttackManager.areaAttack(entity, KnockBacks.meteor.action, 0.7f, true, true, true))
            .addHitEffect(StunManager::setStun)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> HELM_BREAKER_END2 = COMBO_STATE.register(HELM_BREAKER_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(642, 649).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(608)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Prop Shredder ————————————————————">
    /*
        在地面：
        L L
    */
    public static final DeferredHolder<ComboState, ComboState> PROP_SHREDDER = COMBO_STATE.register(PROP_SHREDDER_ID,
        ComboState.Builder.newInstance().startAndEnd(650, 673).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(15, entity -> TEBlade.prefix(PROP_SHREDDER_2_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(PROP_SHREDDER_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(9), entity -> AttackManager.doSlash(entity, -90, Vec3.ZERO, false, false, 0.2, KnockBacks.toss))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> PROP_SHREDDER_END = COMBO_STATE.register(PROP_SHREDDER_END_ID,
        ComboState.Builder.newInstance().startAndEnd(710, 718).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(entity -> TEBlade.prefix(PROP_SHREDDER_END2_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> PROP_SHREDDER_END2 = COMBO_STATE.register(PROP_SHREDDER_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(718, 725).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(710)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    
    public static final DeferredHolder<ComboState, ComboState> PROP_SHREDDER_2 = COMBO_STATE.register(PROP_SHREDDER_2_ID,
        ComboState.Builder.newInstance().startAndEnd(674, 702).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(PROP_SHREDDER_2_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(PROP_SHREDDER_2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put(0, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(1, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(2, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(3, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(4, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(5, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(6, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(7, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(8, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(9, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(10, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(11, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(12, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(13, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(14, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(15, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .put(16, entity -> AttackManager.doSlash(entity, 90, false, false, 0.1))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> PROP_SHREDDER_2_END = COMBO_STATE.register(PROP_SHREDDER_2_END_ID,
        ComboState.Builder.newInstance().startAndEnd(702, 709).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(674)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Dance Macabre / Crazy Dance ————————————————————">
    /*
        在地面：
        S+L LLL...
    */
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_START = COMBO_STATE.register(DANCE_MACABRE_START_ID,
        ComboState.Builder.newInstance().startAndEnd(1077, 1098).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(15, entity -> TEBlade.prefix(DANCE_MACABRE_1_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(DANCE_MACABRE_END_ID))
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_END = COMBO_STATE.register(DANCE_MACABRE_END_ID,
        ComboState.Builder.newInstance().startAndEnd(1098, 1106).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(1077)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    // ————————————————————
    // A1 A2 A1 B2 B3 A3 MS (CD)
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_1 = COMBO_STATE.register(DANCE_MACABRE_1_ID,
        ComboState.Builder.newInstance().startAndEnd(21, 38).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(8, entity -> TEBlade.prefix(DANCE_MACABRE_2_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A1_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(7), entity -> AttackManager.doSlash(entity, 100, false, false, 0.5))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_2 = COMBO_STATE.register(DANCE_MACABRE_2_ID,
        ComboState.Builder.newInstance().startAndEnd(69, 85).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(8, entity -> TEBlade.prefix(DANCE_MACABRE_3_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(6), entity -> AttackManager.doSlash(entity, -40, false, false, 0.5))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_3 = COMBO_STATE.register(DANCE_MACABRE_3_ID,
        ComboState.Builder.newInstance().startAndEnd(21, 38).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(8, entity -> TEBlade.prefix(DANCE_MACABRE_4_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A1_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(7), entity -> AttackManager.doSlash(entity, 100, false, false, 0.5))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_4 = COMBO_STATE.register(DANCE_MACABRE_4_ID,
        ComboState.Builder.newInstance().startAndEnd(179, 214).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(25, entity -> TEBlade.prefix(DANCE_MACABRE_5_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_B2_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(7), entity -> AttackManager.doSlash(entity, -5, false, false, 0.25))
                .put((int) TimeValueHelper.getTicksFromFrames(14), entity -> AttackManager.doSlash(entity, -10, false, false, 0.25))
                .put((int) TimeValueHelper.getTicksFromFrames(23), entity -> AttackManager.doSlash(entity, 15, false, false, 0.25))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_5 = COMBO_STATE.register(DANCE_MACABRE_5_ID,
        ComboState.Builder.newInstance().startAndEnd(240, 279).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(15, entity -> TEBlade.prefix(DANCE_MACABRE_6_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_B3_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> AttackManager.doSlash(entity, -45, false, false, 0.5))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_6 = COMBO_STATE.register(DANCE_MACABRE_6_ID,
        ComboState.Builder.newInstance().startAndEnd(122, 169).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(15, entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_START_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(COMBO_A3_END_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(6), entity -> AttackManager.doSlash(entity, 40, false, false, 0.5))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_MILLION_STABS_START = COMBO_STATE.register(DANCE_MACABRE_MILLION_STABS_START_ID,
        ComboState.Builder.newInstance().startAndEnd(297, 301).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_START_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_ID))::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_MILLION_STABS = COMBO_STATE.register(DANCE_MACABRE_MILLION_STABS_ID,
        ComboState.Builder.newInstance().startAndEnd(301, 319).priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(297)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(leftClickNextFromFrame(10, entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_LOOP_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_LOOP_ID))
            .addClickAction(entity -> entity.getPersistentData().putInt(MILLION_STABS_MASH_KEY, 0))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(4), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(10), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(14), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DANCE_MACABRE_MILLION_STABS_LOOP = COMBO_STATE.register(DANCE_MACABRE_MILLION_STABS_LOOP_ID,
        ComboState.Builder.newInstance().startAndEnd(319, 331).loop().priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(297)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(ComboState.TimeoutNext.buildFromFrame(5, entity -> TEBlade.prefix(DANCE_MACABRE_MILLION_STABS_LOOP_ID)))
            .nextOfTimeout(entity -> TEBlade.prefix(MILLION_STABS_END_ID))
            .addTickAction(entity -> {
                if (!isLeftClickPressed(entity) || ComboState.getElapsed(entity) < 4) {
                    return;
                }
                CompoundTag persistentData = entity.getPersistentData();
                int count = persistentData.getInt(MILLION_STABS_MASH_KEY);
                persistentData.putInt(MILLION_STABS_MASH_KEY, count + 1);
                BladeStateAccess.of(entity.getMainHandItem())
                    .ifPresent(state -> state.updateComboSeq(entity, TEBlade.prefix(count >= 5 ? CRAZY_DANCE_ID : DANCE_MACABRE_MILLION_STABS_LOOP_ID)));
            })
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(0), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(4), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(8), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    
    // ————————————————————
    
    public static final DeferredHolder<ComboState, ComboState> CRAZY_DANCE = COMBO_STATE.register(CRAZY_DANCE_ID,
        ComboState.Builder.newInstance().startAndEnd(993, 1013).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(CRAZY_DANCE_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(CRAZY_DANCE_LOOP_ID))::build);
    
    public static final DeferredHolder<ComboState, ComboState> CRAZY_DANCE_LOOP = COMBO_STATE.register(CRAZY_DANCE_LOOP_ID,
        ComboState.Builder.newInstance().startAndEnd(1013, 1027).loop().priority(70).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(993)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(CRAZY_DANCE_LOOP_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(CRAZY_DANCE_END_ID))
            .addTickAction(entity -> AttackManager.areaAttack(entity, KnockBacks.cancel.action, 0.1f, true, true, false))
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> CRAZY_DANCE_END = COMBO_STATE.register(CRAZY_DANCE_END_ID,
        ComboState.Builder.newInstance().startAndEnd(1028, 1076).priority(70).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(ComboState.TimeoutNext.buildFromFrame(20, entity -> MrqxComboStateRegistry.NONE_COMBO))
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(8), entity -> AttackManager.doSlash(entity, 185, Vec3.ZERO, false, false, 1.5, KnockBacks.smash))
                .build())
            .addHitEffect(StunManager::setStun)::build);
    //</editor-fold>
    
    //<editor-fold desc="———————————————————— Drive ————————————————————">
    /*
        作为 SA；
        普通释放从头开始，完美直接进 end
        （其实这应该是四代剑气……三代没有蓄力
    */
    public static final DeferredHolder<ComboState, ComboState> DRIVE = COMBO_STATE.register(DRIVE_ID,
        ComboState.Builder.newInstance().startAndEnd(842, 884).priority(50).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(DRIVE_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(DRIVE_LOOP_ID))
            .addClickAction(entity -> {
                CompoundTag persistentData = entity.getPersistentData();
                persistentData.putInt(DRIVE_CHARGE_TICK_KEY, 0);
                persistentData.putInt(DRIVE_CHARGE_LEVEL_KEY, 1);
            })
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DRIVE_LOOP = COMBO_STATE.register(DRIVE_LOOP_ID,
        ComboState.Builder.newInstance().startAndEnd(885, 927).loop().timeout(72000).priority(50).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(DRIVE_LOOP_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(DRIVE_END_ID))
            .addTickAction(entity -> {
                if (entity.level().isClientSide()) {
                    return;
                }
                CompoundTag persistentData = entity.getPersistentData();
                int chargeTick = persistentData.getInt(DRIVE_CHARGE_TICK_KEY) + 1;
                persistentData.putInt(DRIVE_CHARGE_TICK_KEY, chargeTick);
                persistentData.putInt(DRIVE_CHARGE_LEVEL_KEY, Math.clamp(1 + chargeTick / 12, 1, 3));
                if (!isHoldingRight(entity) && !entity.isUsingItem()) {
                    BladeStateAccess.of(entity.getMainHandItem()).ifPresent(state -> state.updateComboSeq(entity, TEBlade.prefix(DRIVE_END_ID)));
                }
            })
            .addTickAction(FallHandler::fallDecrease)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DRIVE_END = COMBO_STATE.register(DRIVE_END_ID,
        ComboState.Builder.newInstance().startAndEnd(928, 985).priority(50).motionLoc(REBELLION_MOTION_LOC).enableHorizontalRootMotion(PlayerAnimationRegistryHandler.REBELLION_VMD).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(entity -> TEBlade.prefix(DRIVE_END_ID))
            .nextOfTimeout(entity -> TEBlade.prefix(DRIVE_END2_ID))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(12) - 1, entity -> AttackManager.doSlash(entity, 215, false, false, 0.7))
                .put((int) TimeValueHelper.getTicksFromFrames(12), entity -> {
                    if (entity.level().isClientSide()) {
                        return;
                    }
                    CompoundTag persistentData = entity.getPersistentData();
                    int level = Math.clamp(persistentData.getInt(DRIVE_CHARGE_LEVEL_KEY), 1, 3);
                    float xRot = entity.getXRot();
                    entity.setXRot(0);
                    Drive.doSlash(entity, 90F, 200, Vec3.ZERO, false, new int[]{3, 5, 10}[level - 1], KnockBacks.smash, 1);
                    entity.setXRot(xRot);
                    persistentData.putInt(DRIVE_CHARGE_TICK_KEY, 0);
                    persistentData.putInt(DRIVE_CHARGE_LEVEL_KEY, 1);
                })
                .build())
            .addTickAction(FallHandler::fallDecrease)::build);
    
    public static final DeferredHolder<ComboState, ComboState> DRIVE_END2 = COMBO_STATE.register(DRIVE_END2_ID,
        ComboState.Builder.newInstance().startAndEnd(985, 992).priority(50).motionLoc(REBELLION_MOTION_LOC).rootMotion(rebellionRootMotion(928)).poseSpace(BladePoseSpace.PLAYER_BODY)
            .next(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)
            .nextOfTimeout(MrqxComboStateRegistry.NONE_COMBO_FUNCTION)::build);
    //</editor-fold>
    
    public static void init() {
        // trigger clinit
    }
}
