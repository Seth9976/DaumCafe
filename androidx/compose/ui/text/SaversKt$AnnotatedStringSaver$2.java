package androidx.compose.ui.text;

import U7.l;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/i;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.AnnotatedStringSaver.2 extends Lambda implements l {
    public static final SaversKt.AnnotatedStringSaver.2 INSTANCE;

    static {
        SaversKt.AnnotatedStringSaver.2.INSTANCE = new SaversKt.AnnotatedStringSaver.2();
    }

    public SaversKt.AnnotatedStringSaver.2() {
        super(1);
    }

    public final i invoke(Object object0) {
        List list4;
        List list3;
        List list2;
        List list1;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(1);
        androidx.compose.runtime.saveable.i i0 = Q.b;
        List list0 = null;
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            list1 = null;
        }
        else if(object1 != null) {
            list1 = (List)i0.restore(object1);
        }
        else {
            list1 = null;
        }
        Object object2 = ((List)object0).get(2);
        androidx.compose.runtime.saveable.i i1 = Q.b;
        if(A.areEqual(object2, Boolean.FALSE) && !(i1 instanceof v)) {
            list2 = null;
        }
        else if(object2 != null) {
            list2 = (List)i1.restore(object2);
        }
        else {
            list2 = null;
        }
        Object object3 = ((List)object0).get(0);
        String s = object3 == null ? null : ((String)object3);
        A.checkNotNull(s);
        if(list1 == null) {
            list3 = null;
        }
        else {
            Collection collection0 = list1;
            if(collection0.isEmpty()) {
                collection0 = null;
            }
            list3 = (List)collection0;
        }
        if(list2 == null) {
            list4 = null;
        }
        else {
            Collection collection1 = list2;
            if(collection1.isEmpty()) {
                collection1 = null;
            }
            list4 = (List)collection1;
        }
        Object object4 = ((List)object0).get(3);
        androidx.compose.runtime.saveable.i i2 = Q.b;
        if((!A.areEqual(object4, Boolean.FALSE) || i2 instanceof v) && object4 != null) {
            list0 = (List)i2.restore(object4);
        }
        return new i(s, list3, list4, list0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

