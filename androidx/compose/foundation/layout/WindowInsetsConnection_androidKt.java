package androidx.compose.foundation.layout;

import U7.l;
import U7.q;
import android.os.Build.VERSION;
import android.view.View;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class WindowInsetsConnection_androidKt {
    public static final float a;
    public static final double b;
    public static final double c;

    static {
        WindowInsetsConnection_androidKt.a = 0.015f;
        WindowInsetsConnection_androidKt.b = 2.358202;
        WindowInsetsConnection_androidKt.c = 1.358202;
    }

    public static final w imeNestedScroll(w w0) {
        if(Build.VERSION.SDK_INT < 30) {
            return w0;
        }
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("imeNestedScroll");
            }
        }, androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2.INSTANCE) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2 extends Lambda implements q {
            public static final androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2 INSTANCE;

            static {
                androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2.INSTANCE = new androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2();
            }

            public androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xE9F29258);
                w w1 = b.nestedScroll$default(w0, WindowInsetsConnection_androidKt.rememberWindowInsetsConnection-VRgvIgI(s1.Companion.current(((s)o0), 6).getIme(), v1.Companion.getBottom-JoeWqyM(), ((s)o0), 0x30), null, 2, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a rememberWindowInsetsConnection-VRgvIgI(i i0, int v, o o0, int v1) {
        ((s)o0).startReplaceGroup(-1011341039);
        if(Build.VERSION.SDK_INT < 30) {
            ((s)o0).endReplaceGroup();
            return d0.INSTANCE;
        }
        LayoutDirection layoutDirection0 = (LayoutDirection)((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection());
        h1 h10 = h1.Companion.chooseCalculator-ni1skBw(v, layoutDirection0);
        View view0 = (View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView());
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = (v1 & 14 ^ 6) > 4 && ((s)o0).changed(i0) || (v1 & 6) == 4;
        boolean z1 = ((s)o0).changed(view0);
        boolean z2 = ((s)o0).changed(h10);
        boolean z3 = ((s)o0).changed(e0);
        Object object0 = ((s)o0).rememberedValue();
        if((z | z1 | z2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new WindowInsetsNestedScrollConnection(i0, view0, h10, e0);
            ((s)o0).updateRememberedValue(object0);
        }
        boolean z4 = ((s)o0).changedInstance(((WindowInsetsNestedScrollConnection)object0));
        Object object1 = ((s)o0).rememberedValue();
        if(z4 || object1 == o.Companion.getEmpty()) {
            object1 = new l(((WindowInsetsNestedScrollConnection)object0)) {
                final WindowInsetsNestedScrollConnection $connection;

                {
                    this.$connection = windowInsetsNestedScrollConnection0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    return new q1(this.$connection);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.DisposableEffect(((WindowInsetsNestedScrollConnection)object0), ((l)object1), ((s)o0), 0);
        ((s)o0).endReplaceGroup();
        return (WindowInsetsNestedScrollConnection)object0;
    }
}

