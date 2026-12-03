package net.mrqx.slashblade.teblade.registry.combo.dmc3rebellion;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import mods.flammpfeil.slashblade.util.InputCommand;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.sbr_core.utils.InputStream;
import net.mrqx.truepower.util.TruePowerInputTimeLines;

import java.util.EnumSet;
import java.util.LinkedList;
import java.util.SequencedMap;
import java.util.function.Function;

/**
 * @see TruePowerInputTimeLines
 */
public final class DMC3RebellionInputTimeLines {
    public static final SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, ResourceLocation> LEFT_INPUTS = new Object2ObjectLinkedOpenHashMap<>();
    public static final SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, ResourceLocation> RIGHT_INPUTS = new Object2ObjectLinkedOpenHashMap<>();
    public static final SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, ResourceLocation> PRE_INPUTS = new Object2ObjectLinkedOpenHashMap<>();
    
    public static final LinkedList<InputStream.TimeLineKeyInput> DANCE_MACABRE_INPUT_TIME_LINE = new LinkedList<>();
    public static final LinkedList<InputStream.TimeLineKeyInput> STINGER_INPUT_TIME_LINE = new LinkedList<>();
    public static final LinkedList<InputStream.TimeLineKeyInput> HIGH_TIME_INPUT_TIME_LINE = new LinkedList<>();
    
    private static final SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, LinkedList<InputStream.TimeLineKeyInput>> CACHED_LEFT_PRE_INPUT_TIME_LINE = new Object2ObjectLinkedOpenHashMap<>();
    private static final SequencedMap<LinkedList<InputStream.TimeLineKeyInput>, LinkedList<InputStream.TimeLineKeyInput>> CACHED_RIGHT_PRE_INPUT_TIME_LINE = new Object2ObjectLinkedOpenHashMap<>();
    
    public static final InputStream.TimeLineKeyInput PRE_LEFT_CLICK_INPUT_KEY = new InputStream.TimeLineKeyInput(4, -2,
        InputCommand.L_CLICK, EnumSet.noneOf(InputCommand.class), InputStream.InputType.START);
    public static final InputStream.TimeLineKeyInput PRE_RIGHT_CLICK_INPUT_KEY = new InputStream.TimeLineKeyInput(4, -2,
        InputCommand.R_CLICK, EnumSet.noneOf(InputCommand.class), InputStream.InputType.START);
    
    public static final Function<LinkedList<InputStream.TimeLineKeyInput>, LinkedList<InputStream.TimeLineKeyInput>> LEFT_PRE_INPUT_TIME_LINE_CONVERTER = original -> {
        LinkedList<InputStream.TimeLineKeyInput> preInputTimeLine = new LinkedList<>(original);
        preInputTimeLine.addFirst(PRE_LEFT_CLICK_INPUT_KEY);
        CACHED_LEFT_PRE_INPUT_TIME_LINE.put(original, preInputTimeLine);
        return preInputTimeLine;
    };
    
    public static final Function<LinkedList<InputStream.TimeLineKeyInput>, LinkedList<InputStream.TimeLineKeyInput>> RIGHT_PRE_INPUT_TIME_LINE_CONVERTER = original -> {
        LinkedList<InputStream.TimeLineKeyInput> preInputTimeLine = new LinkedList<>(original);
        preInputTimeLine.addFirst(PRE_RIGHT_CLICK_INPUT_KEY);
        CACHED_RIGHT_PRE_INPUT_TIME_LINE.put(original, preInputTimeLine);
        return preInputTimeLine;
    };
    
    static {
        DANCE_MACABRE_INPUT_TIME_LINE.add(new InputStream.TimeLineKeyInput(4, -2,
            InputCommand.BACK, EnumSet.of(InputCommand.ON_GROUND), null));
        
        STINGER_INPUT_TIME_LINE.add(new InputStream.TimeLineKeyInput(4, -2,
            InputCommand.FORWARD, EnumSet.of(InputCommand.ON_GROUND), null));
        
        HIGH_TIME_INPUT_TIME_LINE.add(new InputStream.TimeLineKeyInput(4, -2,
            InputCommand.BACK, EnumSet.of(InputCommand.ON_GROUND), null));
        
        LEFT_INPUTS.put(DANCE_MACABRE_INPUT_TIME_LINE, DMC3RebellionComboStateRegistry.DANCE_MACABRE_START.getId());
        RIGHT_INPUTS.put(STINGER_INPUT_TIME_LINE, DMC3RebellionComboStateRegistry.STINGER.getId());
        RIGHT_INPUTS.put(HIGH_TIME_INPUT_TIME_LINE, DMC3RebellionComboStateRegistry.HIGH_TIME.getId());
        
        LEFT_INPUTS.forEach((timeLine, id) ->
            PRE_INPUTS.put(getLeftPreInputTimeLine(timeLine), id));
        RIGHT_INPUTS.forEach((timeLine, id) ->
            PRE_INPUTS.put(getRightPreInputTimeLine(timeLine), id));
    }
    
    public static LinkedList<InputStream.TimeLineKeyInput> getLeftPreInputTimeLine(LinkedList<InputStream.TimeLineKeyInput> original) {
        return CACHED_LEFT_PRE_INPUT_TIME_LINE.getOrDefault(original, LEFT_PRE_INPUT_TIME_LINE_CONVERTER.apply(original));
    }
    
    public static LinkedList<InputStream.TimeLineKeyInput> getRightPreInputTimeLine(LinkedList<InputStream.TimeLineKeyInput> original) {
        return CACHED_RIGHT_PRE_INPUT_TIME_LINE.getOrDefault(original, RIGHT_PRE_INPUT_TIME_LINE_CONVERTER.apply(original));
    }
}
