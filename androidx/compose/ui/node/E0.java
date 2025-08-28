package androidx.compose.ui.node;

import java.util.List;
import kotlin.jvm.internal.A;

public final class e0 {
    public static final int $stable = 8;
    public final LayoutNode a;
    public final o b;
    public final List c;

    public e0(LayoutNode layoutNode0, o o0, List list0) {
        super();
        this.a = layoutNode0;
        this.b = o0;
        this.c = list0;
    }

    public final boolean a(LayoutNode layoutNode0) {
        LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
        Object object0 = null;
        LayoutNode.LayoutState layoutNode$LayoutState0 = layoutNode1 == null ? null : layoutNode1.getLayoutState$ui_release();
        List list0 = this.c;
        o o0 = this.b;
        if(layoutNode0.isPlaced() || layoutNode0.getPlaceOrder$ui_release() != 0x7FFFFFFF && layoutNode1 != null && layoutNode1.isPlaced()) {
            if(layoutNode0.getMeasurePending$ui_release()) {
                int v = list0.size();
                for(int v1 = 0; true; ++v1) {
                    Object object1 = null;
                    if(v1 >= v) {
                        break;
                    }
                    Object object2 = list0.get(v1);
                    if(A.areEqual(((l0)object2).getNode(), layoutNode0) && !((l0)object2).isLookahead()) {
                        object1 = object2;
                        break;
                    }
                }
                if(object1 != null) {
                    return true;
                }
            }
            if(layoutNode0.getMeasurePending$ui_release()) {
                return o0.contains(layoutNode0) || layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LookaheadMeasuring || layoutNode1 != null && layoutNode1.getMeasurePending$ui_release() || layoutNode1 != null && layoutNode1.getLookaheadMeasurePending$ui_release() || layoutNode$LayoutState0 == LayoutNode.LayoutState.Measuring;
            }
            if(layoutNode0.getLayoutPending$ui_release()) {
                return o0.contains(layoutNode0) || layoutNode1 == null || layoutNode1.getMeasurePending$ui_release() || layoutNode1.getLayoutPending$ui_release() || layoutNode$LayoutState0 == LayoutNode.LayoutState.Measuring || layoutNode$LayoutState0 == LayoutNode.LayoutState.LayingOut;
            }
        }
        if(A.areEqual(layoutNode0.isPlacedInLookahead(), Boolean.TRUE)) {
            if(layoutNode0.getLookaheadMeasurePending$ui_release()) {
                int v2 = list0.size();
                for(int v3 = 0; v3 < v2; ++v3) {
                    Object object3 = list0.get(v3);
                    if(A.areEqual(((l0)object3).getNode(), layoutNode0) && ((l0)object3).isLookahead()) {
                        object0 = object3;
                        break;
                    }
                }
                if(object0 != null) {
                    return true;
                }
            }
            return layoutNode0.getLookaheadMeasurePending$ui_release() ? o0.contains(layoutNode0, true) || layoutNode1 != null && layoutNode1.getLookaheadMeasurePending$ui_release() || layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadMeasuring || layoutNode1 != null && layoutNode1.getMeasurePending$ui_release() && A.areEqual(layoutNode0.getLookaheadRoot$ui_release(), layoutNode0) : !layoutNode0.getLookaheadLayoutPending$ui_release() || (o0.contains(layoutNode0, true) || layoutNode1 == null || layoutNode1.getLookaheadMeasurePending$ui_release() || layoutNode1.getLookaheadLayoutPending$ui_release() || layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadMeasuring || layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadLayingOut || layoutNode1.getLayoutPending$ui_release() && A.areEqual(layoutNode0.getLookaheadRoot$ui_release(), layoutNode0));
        }
        return true;
    }

    public final void assertConsistent() {
        LayoutNode layoutNode0 = this.a;
        if(this.b(layoutNode0)) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("Tree state:");
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        e0.c(this, stringBuilder0, layoutNode0, 0);
        System.out.println(stringBuilder0.toString());
        throw new IllegalStateException("Inconsistency found!");
    }

    public final boolean b(LayoutNode layoutNode0) {
        if(!this.a(layoutNode0)) {
            return false;
        }
        List list0 = layoutNode0.getChildren$ui_release();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!this.b(((LayoutNode)list0.get(v1)))) {
                return false;
            }
        }
        return true;
    }

    public static final void c(e0 e00, StringBuilder stringBuilder0, LayoutNode layoutNode0, int v) {
        e00.getClass();
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append(layoutNode0);
        stringBuilder1.append("[" + layoutNode0.getLayoutState$ui_release() + ']');
        if(!layoutNode0.isPlaced()) {
            stringBuilder1.append("[!isPlaced]");
        }
        stringBuilder1.append("[measuredByParent=" + layoutNode0.getMeasuredByParent$ui_release() + ']');
        if(!e00.a(layoutNode0)) {
            stringBuilder1.append("[INCONSISTENT]");
        }
        String s = stringBuilder1.toString();
        if(s.length() > 0) {
            for(int v2 = 0; v2 < v; ++v2) {
                stringBuilder0.append("..");
            }
            stringBuilder0.append(s);
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
            ++v;
        }
        List list0 = layoutNode0.getChildren$ui_release();
        int v3 = list0.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            e0.c(e00, stringBuilder0, ((LayoutNode)list0.get(v1)), v);
        }
    }
}

