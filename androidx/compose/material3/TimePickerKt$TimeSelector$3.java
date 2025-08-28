package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimeSelector.3 extends Lambda implements p {
    final long $contentColor;
    final int $selection;
    final L2 $state;
    final int $value;

    public TimePickerKt.TimeSelector.3(int v, L2 l20, int v1, long v2) {
        this.$selection = v;
        this.$state = l20;
        this.$value = v1;
        this.$contentColor = v2;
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
        boolean z = this.$state.is24hour();
        String s = TimePickerKt.numberContentDescription-dSwYdS4(this.$selection, z, this.$value, o0, 0);
        int v1 = this.$value;
        long v2 = this.$contentColor;
        t t0 = w.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
        int v3 = k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w0 = n.materializeModifier(((s)o0), t0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p0 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v3)) {
            z.w(v3, ((s)o1), v3, p0);
        }
        Updater.set-impl(((s)o1), w0, f1.getSetModifier());
        boolean z1 = ((s)o0).changed(s);
        Object object0 = ((s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = new l() {
                final String $valueContentDescription;

                {
                    this.$valueContentDescription = s;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.semantics.w w0) {
                    SemanticsPropertiesKt.setContentDescription(w0, this.$valueContentDescription);
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        w w1 = q.semantics$default(t0, false, ((l)object0), 1, null);
        TextKt.Text--4IGK_g(androidx.compose.material3.s.toLocalString$default(v1, 2, 0, false, 6, null), w1, v2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o0), 0, 0, 0x1FFF8);
        ((s)o0).endNode();
    }
}

