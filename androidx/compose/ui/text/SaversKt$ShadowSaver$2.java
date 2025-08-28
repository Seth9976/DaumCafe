package androidx.compose.ui.text;

import O.i;
import U7.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/graphics/u1;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/u1;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.ShadowSaver.2 extends Lambda implements l {
    public static final SaversKt.ShadowSaver.2 INSTANCE;

    static {
        SaversKt.ShadowSaver.2.INSTANCE = new SaversKt.ShadowSaver.2();
    }

    public SaversKt.ShadowSaver.2() {
        super(1);
    }

    public final u1 invoke(Object object0) {
        i i2;
        b0 b00;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        androidx.compose.runtime.saveable.i i0 = Q.getSaver(b0.Companion);
        Float float0 = null;
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            b00 = null;
        }
        else if(object1 != null) {
            b00 = (b0)i0.restore(object1);
        }
        else {
            b00 = null;
        }
        A.checkNotNull(b00);
        long v = b00.unbox-impl();
        Object object2 = ((List)object0).get(1);
        androidx.compose.runtime.saveable.i i1 = Q.getSaver(i.Companion);
        if(A.areEqual(object2, Boolean.FALSE) && !(i1 instanceof v)) {
            i2 = null;
        }
        else if(object2 != null) {
            i2 = (i)i1.restore(object2);
        }
        else {
            i2 = null;
        }
        A.checkNotNull(i2);
        long v1 = i2.unbox-impl();
        Object object3 = ((List)object0).get(2);
        if(object3 != null) {
            float0 = (Float)object3;
        }
        A.checkNotNull(float0);
        return new u1(v, v1, float0.floatValue(), null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

