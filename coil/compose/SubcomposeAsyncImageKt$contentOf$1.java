package coil.compose;

import U7.q;
import U7.r;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcoil/compose/s;", "Lkotlin/L;", "invoke", "(Lcoil/compose/s;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SubcomposeAsyncImageKt.contentOf.1 extends Lambda implements q {
    final r $error;
    final r $loading;
    final r $success;

    public SubcomposeAsyncImageKt.contentOf.1(r r0, r r1, r r2) {
        this.$loading = r0;
        this.$success = r1;
        this.$error = r2;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((s)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(s s0, o o0, int v) {
        int v1 = (v & 14) == 0 ? (((androidx.compose.runtime.s)o0).changed(s0) ? 4 : 2) | v : v;
        if((v1 & 91) == 18 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return;
        }
        f f0 = ((coil.compose.q)s0).getPainter().getState();
        int v2 = 0;
        int v3 = 1;
        if(f0 instanceof d) {
            ((androidx.compose.runtime.s)o0).startReplaceableGroup(-418307549);
            r r0 = this.$loading;
            if(r0 == null) {
                v2 = 1;
            }
            else {
                r0.invoke(((coil.compose.q)s0), f0, ((androidx.compose.runtime.s)o0), ((int)(v1 & 14 | 0x40)));
            }
            ((androidx.compose.runtime.s)o0).endReplaceableGroup();
            v3 = v2;
        }
        else if(f0 instanceof e) {
            ((androidx.compose.runtime.s)o0).startReplaceableGroup(0xE7112281);
            r r1 = this.$success;
            if(r1 == null) {
                v2 = 1;
            }
            else {
                r1.invoke(((coil.compose.q)s0), f0, ((androidx.compose.runtime.s)o0), ((int)(v1 & 14 | 0x40)));
            }
            ((androidx.compose.runtime.s)o0).endReplaceableGroup();
            v3 = v2;
        }
        else if(f0 instanceof c) {
            ((androidx.compose.runtime.s)o0).startReplaceableGroup(-418307363);
            r r2 = this.$error;
            if(r2 == null) {
                v2 = 1;
            }
            else {
                r2.invoke(((coil.compose.q)s0), f0, ((androidx.compose.runtime.s)o0), ((int)(v1 & 14 | 0x40)));
            }
            ((androidx.compose.runtime.s)o0).endReplaceableGroup();
            v3 = v2;
        }
        else {
            if(f0 instanceof b) {
                ((androidx.compose.runtime.s)o0).startReplaceableGroup(-418307275);
            }
            else {
                ((androidx.compose.runtime.s)o0).startReplaceableGroup(0xE7112371);
            }
            ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        }
        if(v3 != 0) {
            SubcomposeAsyncImageKt.SubcomposeAsyncImageContent(((coil.compose.q)s0), null, null, null, null, null, 0.0f, null, o0, v1 & 14, 0x7F);
        }
    }
}

