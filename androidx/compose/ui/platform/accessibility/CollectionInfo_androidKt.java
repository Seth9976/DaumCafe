package androidx.compose.ui.platform.accessibility;

import G0.q;
import G0.r;
import O.i;
import O.j;
import U7.a;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.b;
import androidx.compose.ui.semantics.c;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

public abstract class CollectionInfo_androidKt {
    public static final boolean a(ArrayList arrayList0) {
        long v2;
        List list0;
        if(arrayList0.size() < 2) {
            return true;
        }
        if(arrayList0.size() == 0 || arrayList0.size() == 1) {
            list0 = h0.emptyList();
        }
        else {
            list0 = new ArrayList();
            Object object0 = arrayList0.get(0);
            int v = h0.getLastIndex(arrayList0);
            int v1 = 0;
            while(v1 < v) {
                ++v1;
                Object object1 = arrayList0.get(v1);
                ((ArrayList)list0).add(i.box-impl(j.Offset(Math.abs(i.getX-impl(((SemanticsNode)object0).getBoundsInRoot().getCenter-F1C5BW0()) - i.getX-impl(((SemanticsNode)object1).getBoundsInRoot().getCenter-F1C5BW0())), Math.abs(i.getY-impl(((SemanticsNode)object0).getBoundsInRoot().getCenter-F1C5BW0()) - i.getY-impl(((SemanticsNode)object1).getBoundsInRoot().getCenter-F1C5BW0())))));
                object0 = object1;
            }
        }
        if(list0.size() == 1) {
            v2 = ((i)s0.first(list0)).unbox-impl();
            return i.getY-impl(v2) < i.getX-impl(v2);
        }
        if(list0.isEmpty()) {
            throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
        }
        Object object2 = s0.first(list0);
        int v3 = h0.getLastIndex(list0);
        if(1 <= v3) {
            for(int v4 = 1; true; ++v4) {
                object2 = i.box-impl(i.plus-MK-Hz9U(((i)object2).unbox-impl(), ((i)list0.get(v4)).unbox-impl()));
                if(v4 == v3) {
                    break;
                }
            }
        }
        v2 = ((i)object2).unbox-impl();
        return i.getY-impl(v2) < i.getX-impl(v2);
    }

    public static final boolean hasCollectionInfo(SemanticsNode semanticsNode0) {
        return SemanticsConfigurationKt.getOrNull(semanticsNode0.getConfig(), u.INSTANCE.getCollectionInfo()) != null || SemanticsConfigurationKt.getOrNull(semanticsNode0.getConfig(), u.INSTANCE.getSelectableGroup()) != null;
    }

    public static final void setCollectionInfo(SemanticsNode semanticsNode0, G0.u u0) {
        o o0 = semanticsNode0.getConfig();
        u u1 = u.INSTANCE;
        b b0 = (b)SemanticsConfigurationKt.getOrNull(o0, u1.getCollectionInfo());
        if(b0 != null) {
            u0.setCollectionInfo(q.obtain(b0.getRowCount(), b0.getColumnCount(), false, 0));
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        if(SemanticsConfigurationKt.getOrNull(semanticsNode0.getConfig(), u1.getSelectableGroup()) != null) {
            List list0 = semanticsNode0.getReplacedChildren$ui_release();
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                SemanticsNode semanticsNode1 = (SemanticsNode)list0.get(v1);
                if(semanticsNode1.getConfig().contains(u.INSTANCE.getSelected())) {
                    arrayList0.add(semanticsNode1);
                }
            }
        }
        if(!arrayList0.isEmpty()) {
            boolean z = CollectionInfo_androidKt.a(arrayList0);
            int v2 = 1;
            int v3 = z ? 1 : arrayList0.size();
            if(z) {
                v2 = arrayList0.size();
            }
            u0.setCollectionInfo(q.obtain(v3, v2, false, 0));
        }
    }

    public static final void setCollectionItemInfo(SemanticsNode semanticsNode0, G0.u u0) {
        o o0 = semanticsNode0.getConfig();
        u u1 = u.INSTANCE;
        c c0 = (c)SemanticsConfigurationKt.getOrNull(o0, u1.getCollectionItemInfo());
        if(c0 != null) {
            u0.setCollectionItemInfo(r.obtain(c0.getRowIndex(), c0.getRowSpan(), c0.getColumnIndex(), c0.getColumnSpan(), false, ((Boolean)semanticsNode0.getConfig().getOrElse(u1.getSelected(), CollectionInfo_androidKt.toAccessibilityCollectionItemInfo.1.INSTANCE)).booleanValue()));
        }
        SemanticsNode semanticsNode1 = semanticsNode0.getParent();
        if(semanticsNode1 == null) {
            return;
        }
        if(SemanticsConfigurationKt.getOrNull(semanticsNode1.getConfig(), u1.getSelectableGroup()) != null) {
            b b0 = (b)SemanticsConfigurationKt.getOrNull(semanticsNode1.getConfig(), u1.getCollectionInfo());
            if(b0 != null && (b0.getRowCount() < 0 || b0.getColumnCount() < 0)) {
                return;
            }
            if(!semanticsNode0.getConfig().contains(u1.getSelected())) {
                return;
            }
            ArrayList arrayList0 = new ArrayList();
            List list0 = semanticsNode1.getReplacedChildren$ui_release();
            int v = list0.size();
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                SemanticsNode semanticsNode2 = (SemanticsNode)list0.get(v1);
                if(semanticsNode2.getConfig().contains(u.INSTANCE.getSelected())) {
                    arrayList0.add(semanticsNode2);
                    if(semanticsNode2.getLayoutNode$ui_release().getPlaceOrder$ui_release() < semanticsNode0.getLayoutNode$ui_release().getPlaceOrder$ui_release()) {
                        ++v2;
                    }
                }
            }
            if(!arrayList0.isEmpty()) {
                boolean z = CollectionInfo_androidKt.a(arrayList0);
                r r0 = r.obtain((z ? 0 : v2), 1, (z ? v2 : 0), 1, false, ((Boolean)semanticsNode0.getConfig().getOrElse(u.INSTANCE.getSelected(), androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1.INSTANCE)).booleanValue());
                if(r0 != null) {
                    u0.setCollectionItemInfo(r0);
                }
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1 extends Lambda implements a {
            public static final androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1 INSTANCE;

            static {
                androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1.INSTANCE = new androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1();
            }

            public androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo.itemInfo.1() {
                super(0);
            }

            public final Boolean invoke() {
                return false;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }
}

