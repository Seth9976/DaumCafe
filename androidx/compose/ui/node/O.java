package androidx.compose.ui.node;

import U7.p;

public final class o {
    public static final int $stable = 8;
    public final DepthSortedSet a;
    public final DepthSortedSet b;

    public o(boolean z) {
        super();
        this.a = new DepthSortedSet(z);
        this.b = new DepthSortedSet(z);
    }

    public final void add(LayoutNode layoutNode0, boolean z) {
        DepthSortedSet depthSortedSet0 = this.b;
        DepthSortedSet depthSortedSet1 = this.a;
        if(z) {
            depthSortedSet1.add(layoutNode0);
            depthSortedSet0.add(layoutNode0);
            return;
        }
        if(!depthSortedSet1.contains(layoutNode0)) {
            depthSortedSet0.add(layoutNode0);
        }
    }

    // 去混淆评级： 低(20)
    public final boolean contains(LayoutNode layoutNode0) {
        return this.a.contains(layoutNode0) || this.b.contains(layoutNode0);
    }

    public final boolean contains(LayoutNode layoutNode0, boolean z) {
        boolean z1 = this.a.contains(layoutNode0);
        return z ? z1 : z1 || this.b.contains(layoutNode0);
    }

    // 去混淆评级： 低(20)
    public final boolean isEmpty() {
        return this.b.isEmpty() && this.a.isEmpty();
    }

    // 去混淆评级： 低(20)
    public final boolean isEmpty(boolean z) {
        return z ? this.a.isEmpty() : this.b.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !this.isEmpty();
    }

    public final LayoutNode pop() {
        return this.a.isEmpty() ? this.b.pop() : this.a.pop();
    }

    public final void popEach(p p0) {
        while(this.isNotEmpty()) {
            boolean z = this.a.isEmpty();
            p0.invoke((z ? this.b : this.a).pop(), Boolean.valueOf(!z));
        }
    }

    public final boolean remove(LayoutNode layoutNode0) {
        boolean z = this.a.remove(layoutNode0);
        return this.b.remove(layoutNode0) || z;
    }

    // 去混淆评级： 低(20)
    public final boolean remove(LayoutNode layoutNode0, boolean z) {
        return z ? this.a.remove(layoutNode0) : this.b.remove(layoutNode0);
    }
}

