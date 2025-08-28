package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.text.style.B;
import androidx.compose.ui.text.style.J;
import androidx.compose.ui.text.style.x;
import g0.E;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/C;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/C;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.ParagraphStyleSaver.2 extends Lambda implements l {
    public static final SaversKt.ParagraphStyleSaver.2 INSTANCE;

    static {
        SaversKt.ParagraphStyleSaver.2.INSTANCE = new SaversKt.ParagraphStyleSaver.2();
    }

    public SaversKt.ParagraphStyleSaver.2() {
        super(1);
    }

    public final C invoke(Object object0) {
        E e0;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(0);
        x x0 = object1 == null ? null : ((x)object1);
        A.checkNotNull(x0);
        int v = x0.unbox-impl();
        Object object2 = ((List)object0).get(1);
        B b0 = object2 == null ? null : ((B)object2);
        A.checkNotNull(b0);
        int v1 = b0.unbox-impl();
        Object object3 = ((List)object0).get(2);
        i i0 = Q.getSaver(E.Companion);
        if(A.areEqual(object3, Boolean.FALSE) && !(i0 instanceof v)) {
            e0 = null;
        }
        else if(object3 != null) {
            e0 = (E)i0.restore(object3);
        }
        else {
            e0 = null;
        }
        A.checkNotNull(e0);
        long v2 = e0.unbox-impl();
        Object object4 = ((List)object0).get(3);
        i i1 = Q.getSaver(J.Companion);
        if(A.areEqual(object4, Boolean.FALSE) && !(i1 instanceof v)) {
            return new C(v, v1, v2, null, null, null, 0, 0, null, 0x1F0, null);
        }
        return object4 == null ? new C(v, v1, v2, null, null, null, 0, 0, null, 0x1F0, null) : new C(v, v1, v2, ((J)i1.restore(object4)), null, null, 0, 0, null, 0x1F0, null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

