package androidx.compose.foundation.layout;

import U7.l;
import android.view.View;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.K1;
import java.util.WeakHashMap;
import kotlin.jvm.internal.s;
import x0.f;

public final class WindowInsetsHolder.Companion {
    public WindowInsetsHolder.Companion(s s0) {
        super();
    }

    public static final i access$systemInsets(WindowInsetsHolder.Companion windowInsetsHolder$Companion0, K1 k10, int v, String s) {
        windowInsetsHolder$Companion0.getClass();
        i i0 = new i(v, s);
        if(k10 != null) {
            i0.update$foundation_layout_release(k10, v);
        }
        return i0;
    }

    public static final m1 access$valueInsetsIgnoringVisibility(WindowInsetsHolder.Companion windowInsetsHolder$Companion0, K1 k10, int v, String s) {
        windowInsetsHolder$Companion0.getClass();
        if(k10 != null) {
            f f0 = k10.getInsetsIgnoringVisibility(v);
            return f0 == null ? w1.ValueInsets(f.NONE, s) : w1.ValueInsets(f0, s);
        }
        return w1.ValueInsets(f.NONE, s);
    }

    public final s1 current(o o0, int v) {
        s1 s10;
        View view0 = (View)((androidx.compose.runtime.s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView());
        WeakHashMap weakHashMap0 = s1.access$getViewMap$cp();
        __monitor_enter(weakHashMap0);
        try {
            WeakHashMap weakHashMap1 = s1.access$getViewMap$cp();
            Object object0 = weakHashMap1.get(view0);
            if(object0 == null) {
                object0 = new s1(null, view0, null);
                weakHashMap1.put(view0, object0);
            }
            s10 = (s1)object0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(weakHashMap0);
            throw throwable0;
        }
        __monitor_exit(weakHashMap0);
        boolean z = ((androidx.compose.runtime.s)o0).changedInstance(s10);
        boolean z1 = ((androidx.compose.runtime.s)o0).changedInstance(view0);
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new l(view0) {
                final s1 $insets;
                final View $view;

                {
                    this.$insets = s10;
                    this.$view = view0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    this.$insets.incrementAccessors(this.$view);
                    return new r1(this.$insets, this.$view);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        EffectsKt.DisposableEffect(s10, ((l)object1), ((androidx.compose.runtime.s)o0), 0);
        return s10;
    }

    public final void setUseTestInsets(boolean z) {
        s1.access$setTestInsets$cp(z);
    }
}

