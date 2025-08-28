package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\f\u0012\u0006\b\u0001\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/g;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.AnnotationRangeSaver.2 extends Lambda implements l {
    public static final SaversKt.AnnotationRangeSaver.2 INSTANCE;

    static {
        SaversKt.AnnotationRangeSaver.2.INSTANCE = new SaversKt.AnnotationRangeSaver.2();
    }

    public SaversKt.AnnotationRangeSaver.2() {
        super(1);
    }

    public final g invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        String s = null;
        AnnotationType annotationType0 = object1 == null ? null : ((AnnotationType)object1);
        A.checkNotNull(annotationType0);
        Object object2 = ((List)object0).get(2);
        Integer integer0 = object2 == null ? null : ((Integer)object2);
        A.checkNotNull(integer0);
        int v = integer0.intValue();
        Object object3 = ((List)object0).get(3);
        Integer integer1 = object3 == null ? null : ((Integer)object3);
        A.checkNotNull(integer1);
        int v1 = integer1.intValue();
        Object object4 = ((List)object0).get(4);
        String s1 = object4 == null ? null : ((String)object4);
        A.checkNotNull(s1);
        switch(O.$EnumSwitchMapping$0[annotationType0.ordinal()]) {
            case 1: {
                Object object5 = ((List)object0).get(1);
                i i0 = Q.getParagraphStyleSaver();
                if((!A.areEqual(object5, Boolean.FALSE) || i0 instanceof v) && object5 != null) {
                    s = (C)i0.restore(object5);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 2: {
                Object object6 = ((List)object0).get(1);
                i i1 = Q.getSpanStyleSaver();
                if((!A.areEqual(object6, Boolean.FALSE) || i1 instanceof v) && object6 != null) {
                    s = (S)i1.restore(object6);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 3: {
                Object object7 = ((List)object0).get(1);
                i i2 = Q.d;
                if((!A.areEqual(object7, Boolean.FALSE) || i2 instanceof v) && object7 != null) {
                    s = (p0)i2.restore(object7);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 4: {
                Object object8 = ((List)object0).get(1);
                i i3 = Q.e;
                if((!A.areEqual(object8, Boolean.FALSE) || i3 instanceof v) && object8 != null) {
                    s = (o0)i3.restore(object8);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 5: {
                Object object9 = ((List)object0).get(1);
                i i4 = Q.f;
                if((!A.areEqual(object9, Boolean.FALSE) || i4 instanceof v) && object9 != null) {
                    s = (q)i4.restore(object9);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 6: {
                Object object10 = ((List)object0).get(1);
                i i5 = Q.g;
                if((!A.areEqual(object10, Boolean.FALSE) || i5 instanceof v) && object10 != null) {
                    s = (p)i5.restore(object10);
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            case 7: {
                Object object11 = ((List)object0).get(1);
                if(object11 != null) {
                    s = (String)object11;
                }
                A.checkNotNull(s);
                return new g(s, v, v1, s1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

