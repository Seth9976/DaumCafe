package androidx.compose.ui.node;

import O.i;
import O.j;
import U7.l;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.c;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class AlignmentLines {
    public static final int $stable = 8;
    public final a a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public a h;
    public final HashMap i;

    public AlignmentLines(a a0, s s0) {
        super();
        this.a = a0;
        this.b = true;
        this.i = new HashMap();
    }

    public abstract long a(NodeCoordinator arg1, long arg2);

    public static final void access$addAlignmentLine(AlignmentLines alignmentLines0, b b0, int v, NodeCoordinator nodeCoordinator0) {
        alignmentLines0.getClass();
        long v1 = j.Offset(v, v);
        while(true) {
            v1 = alignmentLines0.a(nodeCoordinator0, v1);
            nodeCoordinator0 = nodeCoordinator0.getWrappedBy$ui_release();
            A.checkNotNull(nodeCoordinator0);
            if(A.areEqual(nodeCoordinator0, alignmentLines0.a.getInnerCoordinator())) {
                break;
            }
            if(alignmentLines0.b(nodeCoordinator0).containsKey(b0)) {
                float f = (float)alignmentLines0.c(nodeCoordinator0, b0);
                v1 = j.Offset(f, f);
            }
        }
        int v2 = Math.round((b0 instanceof I ? i.getY-impl(v1) : i.getX-impl(v1)));
        HashMap hashMap0 = alignmentLines0.i;
        if(hashMap0.containsKey(b0)) {
            v2 = c.merge(b0, ((Number)G0.getValue(hashMap0, b0)).intValue(), v2);
        }
        hashMap0.put(b0, v2);
    }

    public abstract Map b(NodeCoordinator arg1);

    public abstract int c(NodeCoordinator arg1, b arg2);

    public final a getAlignmentLinesOwner() {
        return this.a;
    }

    public final boolean getDirty$ui_release() {
        return this.b;
    }

    public final Map getLastCalculation() {
        return this.i;
    }

    public final boolean getPreviousUsedDuringParentLayout$ui_release() {
        return this.e;
    }

    // 去混淆评级： 低(40)
    public final boolean getQueried$ui_release() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean getRequired$ui_release() {
        this.recalculateQueryOwner();
        return this.h != null;
    }

    public final boolean getUsedByModifierLayout$ui_release() {
        return this.g;
    }

    public final boolean getUsedByModifierMeasurement$ui_release() {
        return this.f;
    }

    public final boolean getUsedDuringParentLayout$ui_release() {
        return this.d;
    }

    public final boolean getUsedDuringParentMeasurement$ui_release() {
        return this.c;
    }

    public final void onAlignmentsChanged() {
        this.b = true;
        a a0 = this.a;
        a a1 = a0.getParentAlignmentLinesOwner();
        if(a1 == null) {
            return;
        }
        if(this.c) {
            a1.requestMeasure();
        }
        else if(this.e || this.d) {
            a1.requestLayout();
        }
        if(this.f) {
            a0.requestMeasure();
        }
        if(this.g) {
            a0.requestLayout();
        }
        a1.getAlignmentLines().onAlignmentsChanged();
    }

    public final void recalculate() {
        this.i.clear();
        androidx.compose.ui.node.AlignmentLines.recalculate.1 alignmentLines$recalculate$10 = new l() {
            {
                AlignmentLines.this = alignmentLines0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                if(!a0.isPlaced()) {
                    return;
                }
                if(a0.getAlignmentLines().getDirty$ui_release()) {
                    a0.layoutChildren();
                }
                Map map0 = a0.getAlignmentLines().i;
                AlignmentLines alignmentLines0 = AlignmentLines.this;
                for(Object object0: map0.entrySet()) {
                    AlignmentLines.access$addAlignmentLine(alignmentLines0, ((b)((Map.Entry)object0).getKey()), ((Number)((Map.Entry)object0).getValue()).intValue(), a0.getInnerCoordinator());
                }
                NodeCoordinator nodeCoordinator0 = a0.getInnerCoordinator().getWrappedBy$ui_release();
                A.checkNotNull(nodeCoordinator0);
                while(!A.areEqual(nodeCoordinator0, AlignmentLines.this.getAlignmentLinesOwner().getInnerCoordinator())) {
                    Iterable iterable0 = AlignmentLines.this.b(nodeCoordinator0).keySet();
                    AlignmentLines alignmentLines1 = AlignmentLines.this;
                    for(Object object1: iterable0) {
                        AlignmentLines.access$addAlignmentLine(alignmentLines1, ((b)object1), alignmentLines1.c(nodeCoordinator0, ((b)object1)), nodeCoordinator0);
                    }
                    nodeCoordinator0 = nodeCoordinator0.getWrappedBy$ui_release();
                    A.checkNotNull(nodeCoordinator0);
                }
            }
        };
        this.a.forEachChildAlignmentLinesOwner(alignmentLines$recalculate$10);
        Map map0 = this.b(this.a.getInnerCoordinator());
        this.i.putAll(map0);
        this.b = false;
    }

    public final void recalculateQueryOwner() {
        a a0 = this.a;
        if(this.getQueried$ui_release()) {
            this.h = a0;
        }
        else {
            a a1 = a0.getParentAlignmentLinesOwner();
            if(a1 == null) {
                return;
            }
            a0 = a1.getAlignmentLines().h;
            if(a0 != null && a0.getAlignmentLines().getQueried$ui_release()) {
                this.h = a0;
                return;
            }
            a a2 = this.h;
            if(a2 != null && !a2.getAlignmentLines().getQueried$ui_release()) {
                a a3 = a2.getParentAlignmentLinesOwner();
                if(a3 != null) {
                    AlignmentLines alignmentLines0 = a3.getAlignmentLines();
                    if(alignmentLines0 != null) {
                        alignmentLines0.recalculateQueryOwner();
                    }
                }
                a a4 = a2.getParentAlignmentLinesOwner();
                if(a4 == null) {
                    a0 = null;
                }
                else {
                    AlignmentLines alignmentLines1 = a4.getAlignmentLines();
                    a0 = alignmentLines1 == null ? null : alignmentLines1.h;
                }
                this.h = a0;
            }
        }
    }

    public final void reset$ui_release() {
        this.b = true;
        this.c = false;
        this.e = false;
        this.d = false;
        this.f = false;
        this.g = false;
        this.h = null;
    }

    public final void setDirty$ui_release(boolean z) {
        this.b = z;
    }

    public final void setPreviousUsedDuringParentLayout$ui_release(boolean z) {
        this.e = z;
    }

    public final void setUsedByModifierLayout$ui_release(boolean z) {
        this.g = z;
    }

    public final void setUsedByModifierMeasurement$ui_release(boolean z) {
        this.f = z;
    }

    public final void setUsedDuringParentLayout$ui_release(boolean z) {
        this.d = z;
    }

    public final void setUsedDuringParentMeasurement$ui_release(boolean z) {
        this.c = z;
    }
}

