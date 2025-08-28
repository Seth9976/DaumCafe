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
final class LifecycleEffectKt.LifecycleResumeEffectImpl.1.1 extends Lambda implements l {
    final l $effects;
    final F $lifecycleOwner;
    final androidx.lifecycle.compose.l $scope;

    public LifecycleEffectKt.LifecycleResumeEffectImpl.1.1(F f0, androidx.lifecycle.compose.l l0, l l1) {
        this.$lifecycleOwner = f0;
        this.$scope = l0;
        this.$effects = l1;
        super(1);
    }

    public final Y invoke(a0 a00) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        e e0 = new e(this.$scope, ref$ObjectRef0, this.$effects, 0);
        this.$lifecycleOwner.getLifecycle().addObserver(e0);
        return new g(this.$lifecycleOwner, e0, ref$ObjectRef0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }

    private static final void invoke$lambda$1(androidx.lifecycle.compose.l l0, Ref.ObjectRef ref$ObjectRef0, l l1, F f0, Lifecycle.Event lifecycle$Event0) {
        switch(f.$EnumSwitchMapping$0[lifecycle$Event0.ordinal()]) {
            case 1: {
                ref$ObjectRef0.element = l1.invoke(l0);
                return;
            }
            case 2: {
                j j0 = (j)ref$ObjectRef0.element;
                if(j0 != null) {
                    ((k)j0).runPauseOrOnDisposeEffect();
                }
                ref$ObjectRef0.element = null;
            }
        }
    }
}

