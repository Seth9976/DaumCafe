package androidx.compose.ui.node;

import U7.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

public final class DepthSortedSet {
    public static final int $stable = 8;
    public final boolean a;
    public final l b;
    public final TreeSet c;

    public DepthSortedSet(boolean z) {
        super();
        this.a = z;
        this.b = n.lazy(LazyThreadSafetyMode.NONE, androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2.INSTANCE);
        this.c = new TreeSet(new androidx.compose.ui.node.n());  // 初始化器: Ljava/lang/Object;-><init>()V

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/node/LayoutNode;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2 extends Lambda implements a {
            public static final androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2 INSTANCE;

            static {
                androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2.INSTANCE = new androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2();
            }

            public androidx.compose.ui.node.DepthSortedSet.mapOfOriginalDepth.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                return new LinkedHashMap();
            }
        }

    }

    public final void add(LayoutNode layoutNode0) {
        if(!layoutNode0.isAttached()) {
            W.a.throwIllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        if(this.a) {
            l l0 = this.b;
            Integer integer0 = (Integer)((Map)l0.getValue()).get(layoutNode0);
            if(integer0 == null) {
                ((Map)l0.getValue()).put(layoutNode0, layoutNode0.getDepth$ui_release());
            }
            else if(((int)integer0) != layoutNode0.getDepth$ui_release()) {
                W.a.throwIllegalStateException("invalid node depth");
            }
        }
        this.c.add(layoutNode0);
    }

    public final boolean contains(LayoutNode layoutNode0) {
        boolean z = this.c.contains(layoutNode0);
        if(this.a && z != ((Map)this.b.getValue()).containsKey(layoutNode0)) {
            W.a.throwIllegalStateException("inconsistency in TreeSet");
        }
        return z;
    }

    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !this.isEmpty();
    }

    public final LayoutNode pop() {
        LayoutNode layoutNode0 = (LayoutNode)this.c.first();
        this.remove(layoutNode0);
        return layoutNode0;
    }

    public final void popEach(U7.l l0) {
        while(!this.isEmpty()) {
            l0.invoke(this.pop());
        }
    }

    public final boolean remove(LayoutNode layoutNode0) {
        if(!layoutNode0.isAttached()) {
            W.a.throwIllegalStateException("DepthSortedSet.remove called on an unattached node");
        }
        boolean z = this.c.remove(layoutNode0);
        if(this.a && !A.areEqual(((Integer)((Map)this.b.getValue()).remove(layoutNode0)), (z ? layoutNode0.getDepth$ui_release() : null))) {
            W.a.throwIllegalStateException("invalid node depth");
        }
        return z;
    }

    @Override
    public String toString() {
        return this.c.toString();
    }
}

