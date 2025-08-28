package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

public abstract class z {
    public static final c findMemberWithMaxVisibility(Collection collection0) {
        A.checkNotNullParameter(collection0, "descriptors");
        collection0.isEmpty();
        c c0 = null;
        for(Object object0: collection0) {
            c c1 = (c)object0;
            if(c0 == null) {
                c0 = c1;
            }
            else {
                Integer integer0 = F.compare(c0.getVisibility(), c1.getVisibility());
                if(integer0 != null && ((int)integer0) < 0) {
                    c0 = c1;
                }
            }
        }
        A.checkNotNull(c0);
        return c0;
    }
}

