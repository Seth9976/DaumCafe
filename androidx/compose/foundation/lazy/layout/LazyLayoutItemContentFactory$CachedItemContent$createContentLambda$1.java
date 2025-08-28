package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.1 extends Lambda implements p {
    public LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.1(H h0, G g0) {
        H.this = h0;
        G.this = g0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        Object object0 = H.this.getItemProvider().invoke();
        int v1 = G.this.getIndex();
        if(v1 >= ((J)object0).getItemCount() || !A.areEqual(((J)object0).getKey(v1), G.this.getKey())) {
            v1 = ((J)object0).getIndex(G.this.getKey());
            if(v1 != -1) {
                G.this.c = v1;
            }
        }
        if(v1 == -1) {
            ((s)o0).startReplaceGroup(0xD8A50C51);
        }
        else {
            ((s)o0).startReplaceGroup(-660479623);
            I.access$SkippableItem-JVlU9Rs(((J)object0), H.this.a, v1, u0.constructor-impl(G.this.getKey()), ((s)o0), 0);
        }
        ((s)o0).endReplaceGroup();
        Object object1 = G.this.getKey();
        boolean z = ((s)o0).changedInstance(G.this);
        G g0 = G.this;
        Object object2 = ((s)o0).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new l() {
                {
                    G.this = g0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    return new F(G.this);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.DisposableEffect(object1, ((l)object2), ((s)o0), 0);
    }
}

