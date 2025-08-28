package androidx.compose.ui;

import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.b0;

public abstract class c {
    public static final boolean areObjectsOfSameType(Object object0, Object object1) {
        return object0.getClass() == object1.getClass();
    }

    public static final Object classKeyForObject(Object object0) {
        return object0.getClass();
    }

    public static final void tryPopulateReflectively(N0 n00, r0 r00) {
        List list0 = b0.sortedWith(r00.getClass().getDeclaredFields(), new b());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Field field0 = (Field)list0.get(v1);
            if(!field0.getDeclaringClass().isAssignableFrom(r0.class)) {
                try {
                    field0.setAccessible(true);
                    n00.getProperties().set(field0.getName(), field0.get(r00));
                }
                catch(SecurityException | IllegalAccessException unused_ex) {
                }
            }
        }
    }
}

