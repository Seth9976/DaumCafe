package O7;

import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final void a(int v) {
        if(v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
    }

    public static final int b(BaseContinuationImpl baseContinuationImpl0) {
        try {
            Field field0 = baseContinuationImpl0.getClass().getDeclaredField("label");
            field0.setAccessible(true);
            Object object0 = field0.get(baseContinuationImpl0);
            Integer integer0 = object0 instanceof Integer ? ((Integer)object0) : null;
            return integer0 == null ? -1 : ((int)integer0) - 1;
        }
        catch(Exception unused_ex) {
            return -1;
        }
    }

    public static final String[] getSpilledVariableFieldMapping(BaseContinuationImpl baseContinuationImpl0) {
        A.checkNotNullParameter(baseContinuationImpl0, "<this>");
        d d0 = (d)baseContinuationImpl0.getClass().getAnnotation(d.class);
        if(d0 == null) {
            return null;
        }
        e.a(d0.v());
        ArrayList arrayList0 = new ArrayList();
        int v = e.b(baseContinuationImpl0);
        int[] arr_v = d0.i();
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                arrayList0.add(d0.s()[v1]);
                arrayList0.add(d0.n()[v1]);
            }
        }
        return (String[])arrayList0.toArray(new String[0]);
    }

    public static final StackTraceElement getStackTraceElement(BaseContinuationImpl baseContinuationImpl0) {
        A.checkNotNullParameter(baseContinuationImpl0, "<this>");
        d d0 = (d)baseContinuationImpl0.getClass().getAnnotation(d.class);
        if(d0 == null) {
            return null;
        }
        e.a(d0.v());
        int v = e.b(baseContinuationImpl0);
        int v1 = v >= 0 ? d0.l()[v] : -1;
        String s = h.INSTANCE.getModuleName(baseContinuationImpl0);
        return s == null ? new StackTraceElement(d0.c(), d0.m(), d0.f(), v1) : new StackTraceElement(s + '/' + d0.c(), d0.m(), d0.f(), v1);
    }
}

