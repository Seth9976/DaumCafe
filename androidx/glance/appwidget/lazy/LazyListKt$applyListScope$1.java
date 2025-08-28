package androidx.glance.appwidget.lazy;

import U7.p;
import U7.q;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.layout.f;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyListKt.applyListScope.1 extends Lambda implements p {
    final f $alignment;
    final List $itemList;

    public LazyListKt.applyListScope.1(List list0, f f0) {
        this.$itemList = list0;
        this.$alignment = f0;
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
        f f0 = this.$alignment;
        int v1 = 0;
        for(Object object0: this.$itemList) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            Long long0 = (Long)((Pair)object0).component1();
            q q0 = (q)((Pair)object0).component2();
            if(long0 != null && ((long)long0) == 0x8000000000000000L) {
                long0 = null;
            }
            long v2 = long0 == null ? 0xC000000000000000L - ((long)v1) : ((long)long0);
            if(v2 == 0x8000000000000000L) {
                throw new IllegalStateException("Implicit list item ids exhausted.");
            }
            LazyListKt.access$LazyListItem(v2, f0, b.composableLambda(o0, 0xF63D8BBA, true, new p() {
                final q $composable;

                {
                    this.$composable = q0;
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
                    k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
                    this.$composable.invoke(k0, o0, 0);
                }
            }), o0, f.$stable << 3 | 0x180);
            ++v1;
        }
    }
}

