package androidx.compose.ui.scrollcapture;

import U7.l;
import U7.p;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.p1;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.u;
import g0.x;
import g0.y;
import java.util.List;

public abstract class g {
    public static final void a(SemanticsNode semanticsNode0, int v, l l0) {
        e e0 = new e(new SemanticsNode[16], 0);
        List list0 = semanticsNode0.getChildren$ui_release(false, false, false);
    alab1:
        while(true) {
            e0.addAll(e0.getSize(), list0);
            while(true) {
                if(!e0.isNotEmpty()) {
                    break alab1;
                }
                SemanticsNode semanticsNode1 = (SemanticsNode)a.g(e0, 1);
                if(p1.isVisible(semanticsNode1)) {
                    u u0 = u.INSTANCE;
                    if(!semanticsNode1.getUnmergedConfig$ui_release().contains(u0.getDisabled())) {
                        NodeCoordinator nodeCoordinator0 = semanticsNode1.findCoordinatorToGetBounds$ui_release();
                        if(nodeCoordinator0 == null) {
                            throw a.y("Expected semantics node to have a coordinator.");
                        }
                        x x0 = y.roundToIntRect(O.boundsInWindow(nodeCoordinator0));
                        if(!x0.isEmpty()) {
                            p p0 = g.getScrollCaptureScrollByAction(semanticsNode1);
                            m m0 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), u0.getVerticalScrollAxisRange());
                            if(p0 == null || m0 == null || ((Number)m0.getMaxValue().invoke()).floatValue() <= 0.0f) {
                                list0 = semanticsNode1.getChildren$ui_release(false, false, false);
                                break;
                            }
                            l0.invoke(new f(semanticsNode1, v + 1, x0, nodeCoordinator0));
                            g.a(semanticsNode1, v + 1, l0);
                        }
                    }
                }
            }
        }
    }

    public static final p getScrollCaptureScrollByAction(SemanticsNode semanticsNode0) {
        return (p)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n.INSTANCE.getScrollByOffset());
    }
}

