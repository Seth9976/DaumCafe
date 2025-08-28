package androidx.compose.foundation.selection;

import U7.a;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class SelectableKt {
    public static final w selectable-O2vRcR0(w w0, boolean z, o o0, U u0, boolean z1, l l0, a a0) {
        if(u0 instanceof Y) {
            return w0.then(new SelectableElement(z, o0, ((Y)u0), z1, l0, a0, null));
        }
        if(u0 == null) {
            return w0.then(new SelectableElement(z, o0, null, z1, l0, a0, null));
        }
        if(o0 != null) {
            return w0.then(IndicationKt.indication(w.Companion, o0, u0).then(new SelectableElement(z, o0, null, z1, l0, a0, null)));
        }
        androidx.compose.foundation.selection.SelectableKt.selectable-O2vRcR0..inlined.clickableWithIndicationIfNeeded.1 selectableKt$selectable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$10 = new q(u0, z, z1, l0, a0) {
            final boolean $enabled$inlined;
            final U $indication;
            final a $onClick$inlined;
            final l $role$inlined;
            final boolean $selected$inlined;

            {
                this.$indication = u0;
                this.$selected$inlined = z;
                this.$enabled$inlined = z1;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0xA50F4C47);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = IndicationKt.indication(w.Companion, ((o)object0), this.$indication).then(new SelectableElement(this.$selected$inlined, ((o)object0), null, this.$enabled$inlined, this.$role$inlined, this.$onClick$inlined, null));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        };
        return w0.then(androidx.compose.ui.n.composed$default(w.Companion, null, selectableKt$selectable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$10, 1, null));
    }

    public static w selectable-O2vRcR0$default(w w0, boolean z, o o0, U u0, boolean z1, l l0, a a0, int v, Object object0) {
        if((v & 8) != 0) {
            z1 = true;
        }
        if((v & 16) != 0) {
            l0 = null;
        }
        return SelectableKt.selectable-O2vRcR0(w0, z, o0, u0, z1, l0, a0);
    }

    // 去混淆评级： 低(20)
    public static final w selectable-XHw0xAI(w w0, boolean z, boolean z1, l l0, a a0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? androidx.compose.ui.n.composed(w0, new U7.l(z, z1, l0, a0) {
            final boolean $enabled$inlined;
            final a $onClick$inlined;
            final l $role$inlined;
            final boolean $selected$inlined;

            {
                this.$selected$inlined = z;
                this.$enabled$inlined = z1;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("selectable");
                w1 w10 = j0.k(this.$selected$inlined, n00.getProperties(), "selected", n00);
                j0.k(this.$enabled$inlined, w10, "enabled", n00).set("role", this.$role$inlined);
                n00.getProperties().set("onClick", this.$onClick$inlined);
            }
        }, new q(z, z1, l0, a0) {
            final boolean $enabled;
            final a $onClick;
            final l $role;
            final boolean $selected;

            {
                this.$selected = z;
                this.$enabled = z1;
                this.$role = l0;
                this.$onClick = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0x815D0778);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0xABD28DCE);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0xABD43393);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = SelectableKt.selectable-O2vRcR0(w.Companion, this.$selected, o1, ((U)object0), this.$enabled, this.$role, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }) : androidx.compose.ui.n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(z, z1, l0, a0) {
            final boolean $enabled;
            final a $onClick;
            final l $role;
            final boolean $selected;

            {
                this.$selected = z;
                this.$enabled = z1;
                this.$role = l0;
                this.$onClick = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0x815D0778);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0xABD28DCE);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0xABD43393);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = SelectableKt.selectable-O2vRcR0(w.Companion, this.$selected, o1, ((U)object0), this.$enabled, this.$role, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w selectable-XHw0xAI$default(w w0, boolean z, boolean z1, l l0, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            l0 = null;
        }
        return SelectableKt.selectable-XHw0xAI(w0, z, z1, l0, a0);
    }
}

