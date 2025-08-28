package androidx.compose.foundation.gestures;

import U7.l;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class ScrollableStateKt {
    public static final S ScrollableState(l l0) {
        return new DefaultScrollableState(l0);
    }

    public static final S rememberScrollableState(l l0, o o0, int v) {
        a2 a20 = N1.rememberUpdatedState(l0, o0, v & 14);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = ScrollableStateKt.ScrollableState(new l(a20) {
                final a2 $lambdaState;

                {
                    this.$lambdaState = a20;
                    super(1);
                }

                public final Float invoke(float f) {
                    return (Float)((l)this.$lambdaState.getValue()).invoke(f);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).floatValue());
                }
            });
            ((s)o0).updateRememberedValue(object0);
        }
        return (S)object0;
    }
}

