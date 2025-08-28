package androidx.compose.ui.node;

import androidx.compose.ui.layout.K;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public abstract class q0 {
    public static final boolean a(LayoutNode layoutNode0) {
        switch(p0.$EnumSwitchMapping$0[layoutNode0.getLayoutState$ui_release().ordinal()]) {
            case 1: 
            case 2: {
                return true;
            }
            case 3: 
            case 4: {
                return false;
            }
            case 5: {
                LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
                if(layoutNode1 == null) {
                    throw new IllegalArgumentException("no parent for idle node");
                }
                return q0.a(layoutNode1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final List getChildrenOfVirtualChildren(K k0) {
        A.checkNotNull(k0, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        LayoutNode layoutNode0 = ((o0)k0).getLayoutNode();
        boolean z = q0.a(layoutNode0);
        List list0 = layoutNode0.getFoldedChildren$ui_release();
        List list1 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            LayoutNode layoutNode1 = (LayoutNode)list0.get(v1);
            list1.add((z ? layoutNode1.getChildLookaheadMeasurables$ui_release() : layoutNode1.getChildMeasurables$ui_release()));
        }
        return list1;
    }
}

