package androidx.compose.foundation.text;

import O.l;
import U7.a;
import U7.q;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.e;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;

public abstract class TextFieldScrollKt {
    public static final l access$getCursorRectInScroller(e e0, int v, i0 i00, a0 a00, boolean z, int v1) {
        l l0;
        if(a00 == null) {
            l0 = l.Companion.getZero();
        }
        else {
            l0 = a00.getCursorRect(i00.getOffsetMapping().originalToTransformed(v));
            if(l0 == null) {
                l0 = l.Companion.getZero();
            }
        }
        int v2 = e0.roundToPx-0680j_4(TextFieldCursorKt.getDefaultCursorThickness());
        float f = z ? ((float)v1) - l0.getLeft() - ((float)v2) : l0.getLeft();
        return z ? l.copy$default(l0, f, 0.0f, ((float)v1) - l0.getLeft(), 0.0f, 10, null) : l.copy$default(l0, f, 0.0f, l0.getLeft() + ((float)v2), 0.0f, 10, null);
    }

    public static final w textFieldScroll(w w0, androidx.compose.foundation.text.a0 a00, Y y0, k0 k00, a a0) {
        VerticalScrollLayoutModifier verticalScrollLayoutModifier0;
        Orientation orientation0 = a00.getOrientation();
        int v = a00.getOffsetToFollow-5zc-tL8(y0.getSelection-d9O1mEE());
        a00.setPreviousSelection-5zc-tL8(y0.getSelection-d9O1mEE());
        i0 i00 = t0.filterWithValidation(k00, y0.getAnnotatedString());
        switch(X.$EnumSwitchMapping$0[orientation0.ordinal()]) {
            case 1: {
                verticalScrollLayoutModifier0 = new VerticalScrollLayoutModifier(a00, v, i00, a0);
                return f.clipToBounds(w0).then(verticalScrollLayoutModifier0);
            }
            case 2: {
                verticalScrollLayoutModifier0 = new HorizontalScrollLayoutModifier(a00, v, i00, a0);
                return f.clipToBounds(w0).then(verticalScrollLayoutModifier0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    // 去混淆评级： 低(20)
    public static final w textFieldScrollable(w w0, androidx.compose.foundation.text.a0 a00, o o0, boolean z) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new U7.l(a00, o0, z) {
            final boolean $enabled$inlined;
            final o $interactionSource$inlined;
            final androidx.compose.foundation.text.a0 $scrollerPosition$inlined;

            {
                this.$scrollerPosition$inlined = a00;
                this.$interactionSource$inlined = o0;
                this.$enabled$inlined = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("textFieldScrollable");
                n00.getProperties().set("scrollerPosition", this.$scrollerPosition$inlined);
                n00.getProperties().set("interactionSource", this.$interactionSource$inlined);
                n00.getProperties().set("enabled", Boolean.valueOf(this.$enabled$inlined));
            }
        }, new q(a00, z, o0) {
            final boolean $enabled;
            final o $interactionSource;
            final androidx.compose.foundation.text.a0 $scrollerPosition;

            {
                this.$scrollerPosition = a00;
                this.$enabled = z;
                this.$interactionSource = o0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0x3001DC2A);
                boolean z = ((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                boolean z1 = this.$scrollerPosition.getOrientation() == Orientation.Vertical || !z;
                boolean z2 = ((s)o0).changed(this.$scrollerPosition);
                androidx.compose.foundation.text.a0 a00 = this.$scrollerPosition;
                Object object0 = ((s)o0).rememberedValue();
                if(z2 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = new U7.l() {
                        final androidx.compose.foundation.text.a0 $scrollerPosition;

                        {
                            this.$scrollerPosition = a00;
                            super(1);
                        }

                        public final Float invoke(float f) {
                            float f1 = this.$scrollerPosition.getOffset() + f;
                            if(f1 > this.$scrollerPosition.getMaximum()) {
                                f = this.$scrollerPosition.getMaximum() - this.$scrollerPosition.getOffset();
                            }
                            else if(f1 < 0.0f) {
                                f = -this.$scrollerPosition.getOffset();
                            }
                            float f2 = this.$scrollerPosition.getOffset();
                            this.$scrollerPosition.setOffset(f2 + f);
                            return f;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((Number)object0).floatValue());
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                S s0 = ScrollableStateKt.rememberScrollableState(((U7.l)object0), ((s)o0), 0);
                boolean z3 = ((s)o0).changed(s0);
                boolean z4 = ((s)o0).changed(this.$scrollerPosition);
                androidx.compose.foundation.text.a0 a01 = this.$scrollerPosition;
                Object object1 = ((s)o0).rememberedValue();
                if((z3 | z4) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object1 = new androidx.compose.foundation.text.Y(s0, a01);
                    ((s)o0).updateRememberedValue(object1);
                }
                Orientation orientation0 = this.$scrollerPosition.getOrientation();
                boolean z5 = this.$enabled && this.$scrollerPosition.getMaximum() != 0.0f;
                w w1 = Q.scrollable$default(w.Companion, ((androidx.compose.foundation.text.Y)object1), orientation0, z5, z1, null, this.$interactionSource, 16, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(a00, z, o0) {
            final boolean $enabled;
            final o $interactionSource;
            final androidx.compose.foundation.text.a0 $scrollerPosition;

            {
                this.$scrollerPosition = a00;
                this.$enabled = z;
                this.$interactionSource = o0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0x3001DC2A);
                boolean z = ((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                boolean z1 = this.$scrollerPosition.getOrientation() == Orientation.Vertical || !z;
                boolean z2 = ((s)o0).changed(this.$scrollerPosition);
                androidx.compose.foundation.text.a0 a00 = this.$scrollerPosition;
                Object object0 = ((s)o0).rememberedValue();
                if(z2 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = new U7.l() {
                        final androidx.compose.foundation.text.a0 $scrollerPosition;

                        {
                            this.$scrollerPosition = a00;
                            super(1);
                        }

                        public final Float invoke(float f) {
                            float f1 = this.$scrollerPosition.getOffset() + f;
                            if(f1 > this.$scrollerPosition.getMaximum()) {
                                f = this.$scrollerPosition.getMaximum() - this.$scrollerPosition.getOffset();
                            }
                            else if(f1 < 0.0f) {
                                f = -this.$scrollerPosition.getOffset();
                            }
                            float f2 = this.$scrollerPosition.getOffset();
                            this.$scrollerPosition.setOffset(f2 + f);
                            return f;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((Number)object0).floatValue());
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                S s0 = ScrollableStateKt.rememberScrollableState(((U7.l)object0), ((s)o0), 0);
                boolean z3 = ((s)o0).changed(s0);
                boolean z4 = ((s)o0).changed(this.$scrollerPosition);
                androidx.compose.foundation.text.a0 a01 = this.$scrollerPosition;
                Object object1 = ((s)o0).rememberedValue();
                if((z3 | z4) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object1 = new androidx.compose.foundation.text.Y(s0, a01);
                    ((s)o0).updateRememberedValue(object1);
                }
                Orientation orientation0 = this.$scrollerPosition.getOrientation();
                boolean z5 = this.$enabled && this.$scrollerPosition.getMaximum() != 0.0f;
                w w1 = Q.scrollable$default(w.Companion, ((androidx.compose.foundation.text.Y)object1), orientation0, z5, z1, null, this.$interactionSource, 16, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w textFieldScrollable$default(w w0, androidx.compose.foundation.text.a0 a00, o o0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            o0 = null;
        }
        if((v & 4) != 0) {
            z = true;
        }
        return TextFieldScrollKt.textFieldScrollable(w0, a00, o0, z);
    }
}

