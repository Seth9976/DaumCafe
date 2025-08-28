package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.collection.e;

public abstract class i {
    public static final int access$binarySearch(e e0, int v) {
        int v1 = e0.getSize() - 1;
        int v2 = 0;
        while(v2 < v1) {
            int v3 = (v1 - v2) / 2 + v2;
            int v4 = ((g)e0.getContent()[v3]).getStartIndex();
            if(v4 == v) {
                return v3;
            }
            if(v4 < v) {
                v2 = v3 + 1;
                if(v >= ((g)e0.getContent()[v2]).getStartIndex()) {
                    continue;
                }
                return v3;
            }
            v1 = v3 - 1;
        }
        return v2;
    }
}

