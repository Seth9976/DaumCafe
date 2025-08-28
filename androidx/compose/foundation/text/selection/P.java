package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.A;

public final class p implements t {
    public final int a;

    public p(int v) {
        this.a = v;
        super();
    }

    @Override  // androidx.compose.foundation.text.selection.t
    public final o adjust(z z0) {
        n n3;
        n n2;
        n n1;
        n n0;
        switch(this.a) {
            case 0: {
                n n4 = z0.getStartInfo().anchorForOffset(z0.getStartInfo().getRawStartHandleOffset());
                n n5 = z0.getEndInfo().anchorForOffset(z0.getEndInfo().getRawEndHandleOffset());
                return z0.getCrossStatus() == CrossStatus.CROSSED ? new o(n4, n5, true) : new o(n4, n5, false);
            }
            case 1: {
                n n6 = z0.getStartInfo().anchorForOffset(z0.getStartInfo().getRawStartHandleOffset());
                n n7 = z0.getEndInfo().anchorForOffset(z0.getEndInfo().getRawEndHandleOffset());
                return z0.getCrossStatus() == CrossStatus.CROSSED ? u.ensureAtLeastOneChar(new o(n6, n7, true), z0) : u.ensureAtLeastOneChar(new o(n6, n7, false), z0);
            }
            case 2: {
                return u.access$adjustToBoundaries(z0, r.INSTANCE);
            }
            case 3: {
                return u.access$adjustToBoundaries(z0, q.INSTANCE);
            }
            default: {
                o o0 = z0.getPreviousSelection();
                if(o0 == null) {
                    return u.access$adjustToBoundaries(z0, r.INSTANCE);
                }
                if(z0.isStartHandle()) {
                    n0 = o0.getStart();
                    n1 = u.access$updateSelectionBoundary(z0, z0.getStartInfo(), n0);
                    n2 = o0.getEnd();
                    n3 = n1;
                }
                else {
                    n0 = o0.getEnd();
                    n1 = u.access$updateSelectionBoundary(z0, z0.getEndInfo(), n0);
                    n3 = o0.getStart();
                    n2 = n1;
                }
                if(!A.areEqual(n1, n0)) {
                    return z0.getCrossStatus() == CrossStatus.CROSSED || z0.getCrossStatus() == CrossStatus.COLLAPSED && n3.getOffset() > n2.getOffset() ? u.ensureAtLeastOneChar(new o(n3, n2, true), z0) : u.ensureAtLeastOneChar(new o(n3, n2, false), z0);
                }
                return o0;
            }
        }
    }
}

