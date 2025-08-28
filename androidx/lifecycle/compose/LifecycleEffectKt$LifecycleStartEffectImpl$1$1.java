package androidx.lifecycle.compose;

import U7.l;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LifecycleEffectKt.LifecycleStartEffectImpl.1.1 extends Lambda implements l {
    final l $effects;
    final F $lifecycleOwner;
    final n $scope;

    public LifecycleEffectKt.LifecycleStartEffectImpl.1.1(F f0, n n0, l l0) {
        this.$lifecycleOwner = f0;
        this.$scope = n0;
        this.$effects = l0;
        super(1);
    }

    public final Y invoke(a0 a00) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        e e0 = new e(this.$scope, ref$ObjectRef0, this.$effects, 1);
        this.$lifecycleOwner.getLifecycle().addObserver(e0);
        return new i(this.$lifecycleOwner, e0, ref$ObjectRef0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }

    private static final void invoke$lambda$1(n n0, Ref.ObjectRef ref$ObjectRef0, l l0, F f0, Lifecycle.Event lifecycle$Event0) {
        switch(h.$EnumSwitchMapping$0[lifecycle$Event0.ordinal()]) {
            case 1: {
                ref$ObjectRef0.element = l0.invoke(n0);
                return;
            }
            case 2: {
                o o0 = (o)ref$ObjectRef0.element;
                if(o0 != null) {
                    ((m)o0).runStopOrDisposeEffect();
                }
                ref$ObjectRef0.element = null;
            }
        }
    }
}

