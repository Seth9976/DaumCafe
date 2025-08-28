package androidx.compose.material3;

import G.f0;
import T.d;
import U7.a;
import U7.l;
import U7.p;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.text.D;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.B;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimeInputImpl.1.1 extends Lambda implements p {
    final F2 $colors;
    final D0 $hourValue$delegate;
    final D0 $minuteValue$delegate;
    final L2 $state;

    public TimePickerKt.TimeInputImpl.1.1(D0 d00, L2 l20, F2 f20, D0 d01) {
        this.$hourValue$delegate = d00;
        this.$state = l20;
        this.$colors = f20;
        this.$minuteValue$delegate = d01;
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
        D0 d00 = this.$hourValue$delegate;
        L2 l20 = this.$state;
        F2 f20 = this.$colors;
        D0 d01 = this.$minuteValue$delegate;
        t t0 = w.Companion;
        n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), o0, 0);
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        s s0 = (s)o0;
        F f0 = s0.getCurrentCompositionLocalMap();
        w w0 = n.materializeModifier(s0, t0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w0, f1.getSetModifier());
        boolean z = s0.changed(d00);
        boolean z1 = s0.changedInstance(l20);
        Object object0 = s0.rememberedValue();
        if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new l(d00) {
                final D0 $hourValue$delegate;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$hourValue$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke-ZmokQxo(((d)object0).unbox-impl());
                }

                public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                    int v = T.g.getUtf16CodePoint-ZmokQxo(keyEvent0);
                    if(0x30 <= v && v < 58 && h0.getStart-impl(TimePickerKt.access$TimeInputImpl$lambda$6(this.$hourValue$delegate).getSelection-d9O1mEE()) == 2 && TimePickerKt.access$TimeInputImpl$lambda$6(this.$hourValue$delegate).getText().length() == 2) {
                        int v1 = K2.Companion.getMinute-yecRtBI();
                        this.$state.setSelection-6_8s6DQ(v1);
                    }
                    return false;
                }
            };
            s0.updateRememberedValue(object0);
        }
        w w1 = androidx.compose.ui.input.key.a.onKeyEvent(t0, ((l)object0));
        Y y0 = TimePickerKt.access$TimeInputImpl$lambda$6(d00);
        boolean z2 = s0.changedInstance(l20);
        boolean z3 = s0.changed(d00);
        Object object1 = s0.rememberedValue();
        if((z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new l(d00) {
                final D0 $hourValue$delegate;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$hourValue$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Y)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Y y0) {
                    Y y1 = TimePickerKt.access$TimeInputImpl$lambda$6(this.$hourValue$delegate);
                    int v = this.$state.is24hour() ? 23 : 12;
                    TimePickerKt.access$timeInputOnChange-z7XvuPQ(K2.Companion.getHour-yecRtBI(), this.$state, y0, y1, v, new l() {
                        final D0 $hourValue$delegate;

                        {
                            this.$hourValue$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Y)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Y y0) {
                            TimePickerKt.access$TimeInputImpl$lambda$7(this.$hourValue$delegate, y0);
                        }
                    });
                }
            };
            s0.updateRememberedValue(object1);
        }
        J2 j20 = K2.Companion;
        int v2 = j20.getHour-yecRtBI();
        androidx.compose.ui.text.input.s s1 = androidx.compose.ui.text.input.t.Companion;
        B b0 = C.Companion;
        D d0 = new D(0, null, b0.getNumber-PjHm6EE(), s1.getNext-eUduSuo(), null, null, null, 0x73, null);
        boolean z4 = s0.changedInstance(l20);
        Object object2 = s0.rememberedValue();
        if(z4 || object2 == o.Companion.getEmpty()) {
            object2 = new l() {
                final L2 $state;

                {
                    this.$state = l20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.foundation.text.z)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.text.z z0) {
                    int v = K2.Companion.getMinute-yecRtBI();
                    this.$state.setSelection-6_8s6DQ(v);
                }
            };
            s0.updateRememberedValue(object2);
        }
        TimePickerKt.access$TimePickerTextField-1vLObsk(w1, y0, ((l)object1), l20, v2, d0, new androidx.compose.foundation.text.B(null, null, ((l)object2), null, null, null, 59, null), f20, s0, 0x6000, 0);
        TimePickerKt.access$DisplaySeparator(SizeKt.size-VpY3zN4(t0, TimePickerKt.access$getDisplaySeparatorWidth$p(), f0.INSTANCE.getPeriodSelectorContainerHeight-D9Ej5fM()), s0, 6);
        boolean z5 = s0.changed(d01);
        boolean z6 = s0.changedInstance(l20);
        Object object3 = s0.rememberedValue();
        if((z5 | z6) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new l(d01) {
                final D0 $minuteValue$delegate;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$minuteValue$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke-ZmokQxo(((d)object0).unbox-impl());
                }

                public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                    boolean z = T.g.getUtf16CodePoint-ZmokQxo(keyEvent0) == 0 && h0.getStart-impl(TimePickerKt.access$TimeInputImpl$lambda$9(this.$minuteValue$delegate).getSelection-d9O1mEE()) == 0;
                    if(z) {
                        this.$state.setSelection-6_8s6DQ(K2.Companion.getHour-yecRtBI());
                    }
                    return Boolean.valueOf(z);
                }
            };
            s0.updateRememberedValue(object3);
        }
        w w2 = androidx.compose.ui.input.key.a.onPreviewKeyEvent(t0, ((l)object3));
        Y y1 = TimePickerKt.access$TimeInputImpl$lambda$9(d01);
        boolean z7 = s0.changedInstance(l20);
        boolean z8 = s0.changed(d01);
        Object object4 = s0.rememberedValue();
        if((z7 | z8) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new l(d01) {
                final D0 $minuteValue$delegate;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$minuteValue$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Y)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Y y0) {
                    int v = K2.Companion.getMinute-yecRtBI();
                    Y y1 = TimePickerKt.access$TimeInputImpl$lambda$9(this.$minuteValue$delegate);
                    androidx.compose.material3.TimePickerKt.TimeInputImpl.1.1.1.5.1.1 timePickerKt$TimeInputImpl$1$1$1$5$1$10 = new l() {
                        final D0 $minuteValue$delegate;

                        {
                            this.$minuteValue$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Y)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Y y0) {
                            TimePickerKt.access$TimeInputImpl$lambda$10(this.$minuteValue$delegate, y0);
                        }
                    };
                    TimePickerKt.access$timeInputOnChange-z7XvuPQ(v, this.$state, y0, y1, 59, timePickerKt$TimeInputImpl$1$1$1$5$1$10);
                }
            };
            s0.updateRememberedValue(object4);
        }
        int v3 = j20.getMinute-yecRtBI();
        D d1 = new D(0, null, b0.getNumber-PjHm6EE(), s1.getDone-eUduSuo(), null, null, null, 0x73, null);
        boolean z9 = s0.changedInstance(l20);
        Object object5 = s0.rememberedValue();
        if(z9 || object5 == o.Companion.getEmpty()) {
            object5 = new l() {
                final L2 $state;

                {
                    this.$state = l20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.foundation.text.z)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.text.z z0) {
                    int v = K2.Companion.getMinute-yecRtBI();
                    this.$state.setSelection-6_8s6DQ(v);
                }
            };
            s0.updateRememberedValue(object5);
        }
        TimePickerKt.access$TimePickerTextField-1vLObsk(w2, y1, ((l)object4), l20, v3, d1, new androidx.compose.foundation.text.B(null, null, ((l)object5), null, null, null, 59, null), f20, s0, 0x6000, 0);
        s0.endNode();
    }
}

