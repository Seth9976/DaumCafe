package androidx.compose.ui;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.M;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/w;", "acc", "Landroidx/compose/ui/u;", "element", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/ui/u;)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposedModifierKt.materializeImpl.result.1 extends Lambda implements p {
    final o $this_materializeImpl;

    public ComposedModifierKt.materializeImpl.result.1(o o0) {
        this.$this_materializeImpl = o0;
        super(2);
    }

    public final w invoke(w w0, u u0) {
        if(u0 instanceof m) {
            q q0 = ((m)u0).getFactory();
            A.checkNotNull(q0, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
            w w1 = (w)((q)M.beforeCheckcastToFunctionOfArity(q0, 3)).invoke(w.Companion, this.$this_materializeImpl, 0);
            u0 = n.access$materializeImpl(this.$this_materializeImpl, w1);
        }
        return w0.then(u0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((w)object0), ((u)object1));
    }
}

