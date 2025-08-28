package kotlin.text;

import java.util.Map;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final CharDirectionality valueOf(int v) {
        CharDirectionality charDirectionality0 = (CharDirectionality)((Map)CharDirectionality.directionalityMap$delegate.getValue()).get(v);
        if(charDirectionality0 == null) {
            throw new IllegalArgumentException("Directionality #" + v + " is not defined.");
        }
        return charDirectionality0;
    }
}

