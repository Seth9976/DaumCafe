package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Map;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class State.Wrap extends Enum {
    private static final State.Wrap[] $VALUES;
    public static final enum State.Wrap ALIGNED;
    public static final enum State.Wrap CHAIN;
    public static final enum State.Wrap NONE;
    public static Map valueMap;
    public static Map wrapMap;

    private static State.Wrap[] $values() [...] // Inlined contents

    static {
        State.Wrap.NONE = new State.Wrap("NONE", 0);
        State.Wrap.CHAIN = new State.Wrap("CHAIN", 1);
        State.Wrap.ALIGNED = new State.Wrap("ALIGNED", 2);
        State.Wrap.$VALUES = new State.Wrap[]{State.Wrap.NONE, State.Wrap.CHAIN, State.Wrap.ALIGNED};
        State.Wrap.wrapMap = new HashMap();
        State.Wrap.valueMap = new HashMap();
        State.Wrap.wrapMap.put("none", State.Wrap.NONE);
        State.Wrap.wrapMap.put("chain", State.Wrap.CHAIN);
        State.Wrap.wrapMap.put("aligned", State.Wrap.ALIGNED);
        State.Wrap.valueMap.put("none", 0);
        State.Wrap.valueMap.put("chain", 3);
        State.Wrap.valueMap.put("aligned", 2);
    }

    private State.Wrap(String s, int v) {
        super(s, v);
    }

    // 去混淆评级： 低(20)
    public static State.Wrap getChainByString(String s) {
        return State.Wrap.wrapMap.containsKey(s) ? ((State.Wrap)State.Wrap.wrapMap.get(s)) : null;
    }

    // 去混淆评级： 低(20)
    public static int getValueByString(String s) {
        return State.Wrap.valueMap.containsKey(s) ? ((int)(((Integer)State.Wrap.valueMap.get(s)))) : -1;
    }

    public static State.Wrap valueOf(String s) {
        return (State.Wrap)Enum.valueOf(State.Wrap.class, s);
    }

    public static State.Wrap[] values() {
        return (State.Wrap[])State.Wrap.$VALUES.clone();
    }
}

