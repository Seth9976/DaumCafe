package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Map;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class State.Chain extends Enum {
    private static final State.Chain[] $VALUES;
    public static final enum State.Chain PACKED;
    public static final enum State.Chain SPREAD;
    public static final enum State.Chain SPREAD_INSIDE;
    public static Map chainMap;
    public static Map valueMap;

    private static State.Chain[] $values() [...] // Inlined contents

    static {
        State.Chain.SPREAD = new State.Chain("SPREAD", 0);
        State.Chain.SPREAD_INSIDE = new State.Chain("SPREAD_INSIDE", 1);
        State.Chain.PACKED = new State.Chain("PACKED", 2);
        State.Chain.$VALUES = new State.Chain[]{State.Chain.SPREAD, State.Chain.SPREAD_INSIDE, State.Chain.PACKED};
        State.Chain.chainMap = new HashMap();
        State.Chain.valueMap = new HashMap();
        State.Chain.chainMap.put("packed", State.Chain.PACKED);
        State.Chain.chainMap.put("spread_inside", State.Chain.SPREAD_INSIDE);
        State.Chain.chainMap.put("spread", State.Chain.SPREAD);
        State.Chain.valueMap.put("packed", 2);
        State.Chain.valueMap.put("spread_inside", 1);
        State.Chain.valueMap.put("spread", 0);
    }

    private State.Chain(String s, int v) {
        super(s, v);
    }

    // 去混淆评级： 低(20)
    public static State.Chain getChainByString(String s) {
        return State.Chain.chainMap.containsKey(s) ? ((State.Chain)State.Chain.chainMap.get(s)) : null;
    }

    // 去混淆评级： 低(20)
    public static int getValueByString(String s) {
        return State.Chain.valueMap.containsKey(s) ? ((int)(((Integer)State.Chain.valueMap.get(s)))) : -1;
    }

    public static State.Chain valueOf(String s) {
        return (State.Chain)Enum.valueOf(State.Chain.class, s);
    }

    public static State.Chain[] values() {
        return (State.Chain[])State.Chain.$VALUES.clone();
    }
}

