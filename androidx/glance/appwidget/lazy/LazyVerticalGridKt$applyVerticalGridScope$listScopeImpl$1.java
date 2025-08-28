package androidx.glance.appwidget.lazy;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Pair;
import kotlin.t;

public final class LazyVerticalGridKt.applyVerticalGridScope.listScopeImpl.1 implements LazyVerticalGridScope {
    public final ArrayList a;

    public LazyVerticalGridKt.applyVerticalGridScope.listScopeImpl.1(ArrayList arrayList0) {
        super();
        this.a = arrayList0;
    }

    @Override  // androidx.glance.appwidget.lazy.LazyVerticalGridScope
    public void item(long v, q q0) {
        if(v != 0x8000000000000000L && v <= 0xC000000000000000L) {
            throw new IllegalArgumentException("You may not specify item ids less than -4611686018427387904 in a Glance\nwidget. These are reserved.");
        }
        Pair pair0 = t.to(v, q0);
        this.a.add(pair0);
    }

    @Override  // androidx.glance.appwidget.lazy.LazyVerticalGridScope
    public void items(int v, l l0, r r0) {
        for(int v1 = 0; v1 < v; ++v1) {
            this.item(((Number)l0.invoke(v1)).longValue(), b.composableLambdaInstance(104469668, true, new q(v1) {
                final int $index;
                final r $itemContent;

                {
                    this.$itemContent = r0;
                    this.$index = v;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((j)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(j j0, o o0, int v) {
                    if((v & 6) == 0) {
                        v |= (((s)o0).changed(j0) ? 4 : 2);
                    }
                    if((v & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    this.$itemContent.invoke(j0, this.$index, o0, ((int)(v & 14)));
                }
            }));
        }
    }
}

