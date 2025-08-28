package androidx.compose.ui.text;

import U7.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;

public abstract class u {
    public static final int findParagraphByIndex(List list0, int v) {
        int v5;
        int v1 = ((x)s0.last(list0)).getEndIndex();
        if(v > ((x)s0.last(list0)).getEndIndex()) {
            throw new IllegalArgumentException(("Index " + v + " should be less or equal than last line\'s end " + v1).toString());
        }
        int v2 = list0.size() - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            x x0 = (x)list0.get(v4);
            if(x0.getStartIndex() > v) {
                v5 = 1;
            }
            else {
                v5 = x0.getEndIndex() > v ? 0 : -1;
            }
            if(v5 < 0) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -(v3 + 1);
    }

    public static final int findParagraphByLineIndex(List list0, int v) {
        int v4;
        int v1 = list0.size() - 1;
        int v2 = 0;
        while(v2 <= v1) {
            int v3 = v2 + v1 >>> 1;
            x x0 = (x)list0.get(v3);
            if(x0.getStartLineIndex() > v) {
                v4 = 1;
            }
            else {
                v4 = x0.getEndLineIndex() > v ? 0 : -1;
            }
            if(v4 < 0) {
                v2 = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v1 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v2 + 1);
    }

    public static final int findParagraphByY(List list0, float f) {
        int v3;
        if(Float.compare(f, 0.0f) <= 0) {
            return 0;
        }
        if(f >= ((x)s0.last(list0)).getBottom()) {
            return h0.getLastIndex(list0);
        }
        int v = list0.size() - 1;
        int v1 = 0;
        while(v1 <= v) {
            int v2 = v1 + v >>> 1;
            x x0 = (x)list0.get(v2);
            if(x0.getTop() > f) {
                v3 = 1;
            }
            else {
                v3 = x0.getBottom() <= f ? -1 : 0;
            }
            if(v3 < 0) {
                v1 = v2 + 1;
                continue;
            }
            if(v3 > 0) {
                v = v2 - 1;
                continue;
            }
            return v2;
        }
        return -(v1 + 1);
    }

    public static final void findParagraphsByRange-Sb-Bc2M(List list0, long v, l l0) {
        int v1 = u.findParagraphByIndex(list0, androidx.compose.ui.text.h0.getMin-impl(v));
        int v2 = list0.size();
        while(v1 < v2) {
            x x0 = (x)list0.get(v1);
            if(x0.getStartIndex() >= androidx.compose.ui.text.h0.getMax-impl(v)) {
                break;
            }
            if(x0.getStartIndex() != x0.getEndIndex()) {
                l0.invoke(x0);
            }
            ++v1;
        }
    }
}

