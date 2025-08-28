package F8;

import B.e;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void checkElementIndex$kotlinx_collections_immutable(int v, int v1) {
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public static final void checkPositionIndex$kotlinx_collections_immutable(int v, int v1) {
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public static final void checkRangeIndexes$kotlinx_collections_immutable(int v, int v1, int v2) {
        if(v >= 0 && v1 <= v2) {
            if(v > v1) {
                throw new IllegalArgumentException("fromIndex: " + v + " > toIndex: " + v1);
            }
            return;
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "fromIndex: ", ", toIndex: ", ", size: ");
        stringBuilder0.append(v2);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final boolean orderedEquals$kotlinx_collections_immutable(Collection collection0, Collection collection1) {
        A.checkNotNullParameter(collection0, "c");
        A.checkNotNullParameter(collection1, "other");
        if(collection0.size() != collection1.size()) {
            return false;
        }
        Iterator iterator0 = collection1.iterator();
        for(Object object0: collection0) {
            Object object1 = iterator0.next();
            if(!A.areEqual(object0, object1)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final int orderedHashCode$kotlinx_collections_immutable(Collection collection0) {
        A.checkNotNullParameter(collection0, "c");
        int v = 1;
        for(Object object0: collection0) {
            v = v * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v;
    }
}

