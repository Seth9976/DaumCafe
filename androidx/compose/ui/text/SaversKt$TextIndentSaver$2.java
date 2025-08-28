package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.text.style.J;
import g0.D;
import g0.E;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/style/J;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/style/J;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextIndentSaver.2 extends Lambda implements l {
    public static final SaversKt.TextIndentSaver.2 INSTANCE;

    static {
        SaversKt.TextIndentSaver.2.INSTANCE = new SaversKt.TextIndentSaver.2();
    }

    public SaversKt.TextIndentSaver.2() {
        super(1);
    }

    public final J invoke(Object object0) {
        E e1;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        D d0 = E.Companion;
        i i0 = Q.getSaver(d0);
        E e0 = null;
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            e1 = null;
        }
        else if(object1 != null) {
            e1 = (E)i0.restore(object1);
        }
        else {
            e1 = null;
        }
        A.checkNotNull(e1);
        long v = e1.unbox-impl();
        Object object2 = ((List)object0).get(1);
        i i1 = Q.getSaver(d0);
        if((!A.areEqual(object2, Boolean.FALSE) || i1 instanceof v) && object2 != null) {
            e0 = (E)i1.restore(object2);
        }
        A.checkNotNull(e0);
        return new J(v, e0.unbox-impl(), null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

