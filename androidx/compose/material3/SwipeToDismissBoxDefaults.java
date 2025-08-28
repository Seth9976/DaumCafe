package androidx.compose.material3;

import U7.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;

public final class SwipeToDismissBoxDefaults {
    public static final int $stable;
    public static final SwipeToDismissBoxDefaults INSTANCE;

    static {
        SwipeToDismissBoxDefaults.INSTANCE = new SwipeToDismissBoxDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final l getPositionalThreshold(o o0, int v) {
        ((s)o0).startReplaceGroup(0x91887C00);
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = ((s)o0).changed(e0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new l() {
                final e $this_with;

                {
                    this.$this_with = e0;
                    super(1);
                }

                public final Float invoke(float f) {
                    return this.$this_with.toPx-0680j_4(56.0f);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).floatValue());
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        return (l)object0;
    }
}

