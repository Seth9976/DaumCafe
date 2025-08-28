package xd;

import kotlin.jvm.internal.A;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final int countOccurrences(String s, char c) {
        A.checkNotNullParameter(s, "string");
        int v = s.length();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            if(s.charAt(v1) == c) {
                ++v2;
            }
        }
        return v2;
    }
}

