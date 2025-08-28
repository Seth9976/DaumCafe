package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.MonthsNavigation.1.1 extends Lambda implements p {
    final boolean $nextAvailable;
    final a $onNextClicked;
    final a $onPreviousClicked;
    final a $onYearPickerButtonClicked;
    final boolean $previousAvailable;
    final String $yearPickerText;
    final boolean $yearPickerVisible;

    public DatePickerKt.MonthsNavigation.1.1(a a0, boolean z, String s, a a1, boolean z1, a a2, boolean z2) {
        this.$onYearPickerButtonClicked = a0;
        this.$yearPickerVisible = z;
        this.$yearPickerText = s;
        this.$onPreviousClicked = a1;
        this.$previousAvailable = z1;
        this.$onNextClicked = a2;
        this.$nextAvailable = z2;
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
        androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(1377272806, true, new p() {
            final String $yearPickerText;

            {
                this.$yearPickerText = s;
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
                String s = this.$yearPickerText;
                t t0 = w.Companion;
                boolean z = ((s)o0).changed(s);
                String s1 = this.$yearPickerText;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l() {
                        final String $yearPickerText;

                        {
                            this.$yearPickerText = s;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                            SemanticsPropertiesKt.setLiveRegion-hR3wRGc(w0, h.Companion.getPolite-0phEisY());
                            SemanticsPropertiesKt.setContentDescription(w0, this.$yearPickerText);
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                TextKt.Text--4IGK_g(s, q.semantics$default(t0, false, ((l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o0), 0, 0, 0x1FFFC);
            }
        }, o0, 54);
        DatePickerKt.access$YearPickerMenuButton(this.$onYearPickerButtonClicked, this.$yearPickerVisible, null, a0, o0, 0xC00, 4);
        if(!this.$yearPickerVisible) {
            a a1 = this.$onPreviousClicked;
            boolean z = this.$previousAvailable;
            a a2 = this.$onNextClicked;
            boolean z1 = this.$nextAvailable;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), o0, 0);
            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
            F f0 = ((s)o0).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o0), w.Companion);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((s)o0).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o0).startReusableNode();
            if(((s)o0).getInserting()) {
                ((s)o0).createNode(a3);
            }
            else {
                ((s)o0).useNode();
            }
            o o1 = Updater.constructor-impl(((s)o0));
            p p0 = z.e(f1, o1, n00, o1, f0);
            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                z.w(v1, ((s)o1), v1, p0);
            }
            Updater.set-impl(((s)o1), w0, f1.getSetModifier());
            IconButtonKt.IconButton(a1, null, z, null, null, M.INSTANCE.getLambda-3$material3_release(), ((s)o0), 0x30000, 26);
            IconButtonKt.IconButton(a2, null, z1, null, null, M.INSTANCE.getLambda-4$material3_release(), ((s)o0), 0x30000, 26);
            ((s)o0).endNode();
        }
    }
}

