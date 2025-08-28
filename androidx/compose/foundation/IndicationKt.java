package androidx.compose.foundation;

import U7.l;
import U7.q;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class IndicationKt {
    public static final Z0 a;

    static {
        IndicationKt.a = CompositionLocalKt.staticCompositionLocalOf(IndicationKt.LocalIndication.1.INSTANCE);
    }

    public static final Z0 getLocalIndication() {
        return IndicationKt.a;
    }

    public static final w indication(w w0, m m0, U u0) {
        if(u0 == null) {
            return w0;
        }
        if(u0 instanceof Y) {
            return w0.then(new IndicationModifierElement(m0, ((Y)u0)));
        }
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l(m0, u0) {
            final U $indication$inlined;
            final m $interactionSource$inlined;

            {
                this.$interactionSource$inlined = m0;
                this.$indication$inlined = u0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("indication");
                n00.getProperties().set("interactionSource", this.$interactionSource$inlined);
                n00.getProperties().set("indication", this.$indication$inlined);
            }
        }, new q(u0, m0) {
            final U $indication;
            final m $interactionSource;

            {
                this.$indication = u0;
                this.$interactionSource = m0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xEAE6CFBB);
                V v1 = this.$indication.rememberUpdatedInstance(this.$interactionSource, ((s)o0), 0);
                boolean z = ((s)o0).changed(v1);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new W(v1);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (W)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(u0, m0) {
            final U $indication;
            final m $interactionSource;

            {
                this.$indication = u0;
                this.$interactionSource = m0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xEAE6CFBB);
                V v1 = this.$indication.rememberUpdatedInstance(this.$interactionSource, ((s)o0), 0);
                boolean z = ((s)o0).changed(v1);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new W(v1);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (W)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }
}

