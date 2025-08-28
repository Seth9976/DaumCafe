package androidx.compose.ui.platform;

import O.l;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.view.View;
import androidx.collection.Q;
import androidx.collection.v;
import androidx.collection.w;
import androidx.compose.ui.layout.T;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.a;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public abstract class p1 {
    public static final l a;

    static {
        p1.a = new l(0.0f, 0.0f, 10.0f, 10.0f);
    }

    public static final void a(Region region0, SemanticsNode semanticsNode0, Q q0, SemanticsNode semanticsNode1, Region region1) {
        l l1;
        if(region0.isEmpty() && semanticsNode1.getId() != semanticsNode0.getId() || (!semanticsNode1.getLayoutNode$ui_release().isPlaced() || !semanticsNode1.getLayoutNode$ui_release().isAttached()) && !semanticsNode1.isFake$ui_release()) {
            return;
        }
        l l0 = semanticsNode1.getTouchBoundsInRoot();
        int v = Math.round(l0.getLeft());
        int v1 = Math.round(l0.getTop());
        int v2 = Math.round(l0.getRight());
        int v3 = Math.round(l0.getBottom());
        region1.set(v, v1, v2, v3);
        int v4 = semanticsNode1.getId() == semanticsNode0.getId() ? -1 : semanticsNode1.getId();
        if(region1.op(region0, Region.Op.INTERSECT)) {
            q0.set(v4, new o1(semanticsNode1, region1.getBounds()));
            List list0 = semanticsNode1.getReplacedChildren$ui_release();
            for(int v5 = list0.size() - 1; -1 < v5; --v5) {
                p1.a(region0, semanticsNode0, q0, ((SemanticsNode)list0.get(v5)), region1);
            }
            if(p1.isImportantForAccessibility(semanticsNode1)) {
                region0.op(v, v1, v2, v3, Region.Op.DIFFERENCE);
            }
        }
        else {
            if(semanticsNode1.isFake$ui_release()) {
                SemanticsNode semanticsNode2 = semanticsNode1.getParent();
                if(semanticsNode2 == null) {
                    l1 = p1.a;
                }
                else {
                    T t0 = semanticsNode2.getLayoutInfo();
                    l1 = t0 == null || !((LayoutNode)t0).isPlaced() ? p1.a : semanticsNode2.getBoundsInRoot();
                }
                q0.set(v4, new o1(semanticsNode1, new Rect(Math.round(l1.getLeft()), Math.round(l1.getTop()), Math.round(l1.getRight()), Math.round(l1.getBottom()))));
                return;
            }
            if(v4 == -1) {
                q0.set(-1, new o1(semanticsNode1, region1.getBounds()));
            }
        }
    }

    public static final m1 findById(List list0, int v) {
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((m1)list0.get(v2)).getSemanticsNodeId() == v) {
                return (m1)list0.get(v2);
            }
        }
        return null;
    }

    public static final v getAllUncoveredSemanticsNodesToIntObjectMap(t t0) {
        SemanticsNode semanticsNode0 = t0.getUnmergedRootSemanticsNode();
        v v0 = w.mutableIntObjectMapOf();
        if(semanticsNode0.getLayoutNode$ui_release().isPlaced() && semanticsNode0.getLayoutNode$ui_release().isAttached()) {
            l l0 = semanticsNode0.getBoundsInRoot();
            p1.a(new Region(Math.round(l0.getLeft()), Math.round(l0.getTop()), Math.round(l0.getRight()), Math.round(l0.getBottom())), semanticsNode0, ((Q)v0), semanticsNode0, new Region());
        }
        return v0;
    }

    public static final l getDefaultFakeNodeBounds() {
        return p1.a;
    }

    @SuppressLint({"PrimitiveInCollection"})
    public static final Float getScrollViewportLength(o o0) {
        ArrayList arrayList0 = new ArrayList();
        a a0 = (a)SemanticsConfigurationKt.getOrNull(o0, n.INSTANCE.getGetScrollViewportLength());
        if(a0 != null) {
            U7.l l0 = (U7.l)a0.getAction();
            return l0 == null || !((Boolean)l0.invoke(arrayList0)).booleanValue() ? null : ((Float)arrayList0.get(0));
        }
        return null;
    }

    public static final a0 getTextLayoutResult(o o0) {
        ArrayList arrayList0 = new ArrayList();
        a a0 = (a)SemanticsConfigurationKt.getOrNull(o0, n.INSTANCE.getGetTextLayoutResult());
        if(a0 != null) {
            U7.l l0 = (U7.l)a0.getAction();
            return l0 == null || !((Boolean)l0.invoke(arrayList0)).booleanValue() ? null : ((a0)arrayList0.get(0));
        }
        return null;
    }

    // 去混淆评级： 低(30)
    public static final boolean isImportantForAccessibility(SemanticsNode semanticsNode0) {
        return p1.isVisible(semanticsNode0) && (semanticsNode0.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants() || semanticsNode0.getUnmergedConfig$ui_release().containsImportantForAccessibility$ui_release());
    }

    // 去混淆评级： 低(20)
    public static final boolean isVisible(SemanticsNode semanticsNode0) {
        return !semanticsNode0.isTransparent$ui_release() && !semanticsNode0.getUnmergedConfig$ui_release().contains(u.INSTANCE.getInvisibleToUser());
    }

    public static final View semanticsIdToView(o0 o00, int v) {
        Object object0 = null;
        for(Object object1: o00.getLayoutNodeToHolder().entrySet()) {
            if(((LayoutNode)((Map.Entry)object1).getKey()).getSemanticsId() == v) {
                object0 = object1;
                break;
            }
        }
        return ((Map.Entry)object0) != null ? ((AndroidViewHolder)((Map.Entry)object0).getValue()) : null;
    }

    public static final String toLegacyClassName-V4PA4sw(int v) {
        k k0 = androidx.compose.ui.semantics.l.Companion;
        if(androidx.compose.ui.semantics.l.equals-impl0(v, k0.getButton-o7Vup1c())) {
            return "android.widget.Button";
        }
        if(androidx.compose.ui.semantics.l.equals-impl0(v, k0.getCheckbox-o7Vup1c())) {
            return "android.widget.CheckBox";
        }
        if(androidx.compose.ui.semantics.l.equals-impl0(v, k0.getRadioButton-o7Vup1c())) {
            return "android.widget.RadioButton";
        }
        if(androidx.compose.ui.semantics.l.equals-impl0(v, k0.getImage-o7Vup1c())) {
            return "android.widget.ImageView";
        }
        return androidx.compose.ui.semantics.l.equals-impl0(v, k0.getDropdownList-o7Vup1c()) ? "android.widget.Spinner" : null;
    }
}

