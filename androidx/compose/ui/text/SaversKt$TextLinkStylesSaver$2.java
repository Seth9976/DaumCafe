package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/b0;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/b0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextLinkStylesSaver.2 extends Lambda implements l {
    public static final SaversKt.TextLinkStylesSaver.2 INSTANCE;

    static {
        SaversKt.TextLinkStylesSaver.2.INSTANCE = new SaversKt.TextLinkStylesSaver.2();
    }

    public SaversKt.TextLinkStylesSaver.2() {
        super(1);
    }

    public final b0 invoke(Object object0) {
        S s3;
        S s2;
        S s1;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(0);
        i i0 = Q.getSpanStyleSaver();
        S s0 = null;
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            s1 = null;
        }
        else if(object1 != null) {
            s1 = (S)i0.restore(object1);
        }
        else {
            s1 = null;
        }
        Object object2 = ((List)object0).get(1);
        i i1 = Q.getSpanStyleSaver();
        if(A.areEqual(object2, Boolean.FALSE) && !(i1 instanceof v)) {
            s2 = null;
        }
        else if(object2 != null) {
            s2 = (S)i1.restore(object2);
        }
        else {
            s2 = null;
        }
        Object object3 = ((List)object0).get(2);
        i i2 = Q.getSpanStyleSaver();
        if(A.areEqual(object3, Boolean.FALSE) && !(i2 instanceof v)) {
            s3 = null;
        }
        else if(object3 != null) {
            s3 = (S)i2.restore(object3);
        }
        else {
            s3 = null;
        }
        Object object4 = ((List)object0).get(3);
        i i3 = Q.getSpanStyleSaver();
        if((!A.areEqual(object4, Boolean.FALSE) || i3 instanceof v) && object4 != null) {
            s0 = (S)i3.restore(object4);
        }
        return new b0(s1, s2, s3, s0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

