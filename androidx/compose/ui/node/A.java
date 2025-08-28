package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import java.util.Map;

public interface a extends m0 {
    Map calculateAlignmentLines();

    void forEachChildAlignmentLinesOwner(l arg1);

    AlignmentLines getAlignmentLines();

    NodeCoordinator getInnerCoordinator();

    a getParentAlignmentLinesOwner();

    @Override  // androidx.compose.ui.layout.m0
    Object getParentData();

    boolean isPlaced();

    void layoutChildren();

    @Override  // androidx.compose.ui.layout.m0
    int maxIntrinsicHeight(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    int maxIntrinsicWidth(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    N0 measure-BRTryo0(long arg1);

    @Override  // androidx.compose.ui.layout.m0
    int minIntrinsicHeight(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    int minIntrinsicWidth(int arg1);

    void requestLayout();

    void requestMeasure();
}

