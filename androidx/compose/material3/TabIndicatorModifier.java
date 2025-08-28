package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.runtime.a2;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0012\u0010\u0006\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001A\u00020\u0010*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001C\u0010\u0016\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\tHÆ\u0003¢\u0006\u0004\b\u001A\u0010\u001BJ:\u0010\u001C\u001A\u00020\u00002\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\tHÆ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001F\u001A\u00020\u001EHÖ\u0001¢\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u001A\u0010$\u001A\u00020\t2\b\u0010#\u001A\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R#\u0010\u0006\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006¢\u0006\f\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010\u0017R\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001A\u0004\b+\u0010\u0019R\u0017\u0010\n\u001A\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001A\u0004\b.\u0010\u001B¨\u0006/"}, d2 = {"Landroidx/compose/material3/TabIndicatorModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/material3/TabIndicatorOffsetNode;", "Landroidx/compose/runtime/a2;", "", "Landroidx/compose/material3/A2;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "<init>", "(Landroidx/compose/runtime/a2;IZ)V", "create", "()Landroidx/compose/material3/TabIndicatorOffsetNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/material3/TabIndicatorOffsetNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/runtime/a2;", "component2", "()I", "component3", "()Z", "copy", "(Landroidx/compose/runtime/a2;IZ)Landroidx/compose/material3/TabIndicatorModifier;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/runtime/a2;", "getTabPositionsState", "d", "I", "getSelectedTabIndex", "e", "Z", "getFollowContentSize", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TabIndicatorModifier extends r0 {
    public static final int $stable;
    public final a2 c;
    public final int d;
    public final boolean e;

    public TabIndicatorModifier(a2 a20, int v, boolean z) {
        super();
        this.c = a20;
        this.d = v;
        this.e = z;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final a2 component1() {
        return this.c;
    }

    public final int component2() {
        return this.d;
    }

    public final boolean component3() {
        return this.e;
    }

    public final TabIndicatorModifier copy(a2 a20, int v, boolean z) {
        return new TabIndicatorModifier(a20, v, z);
    }

    public static TabIndicatorModifier copy$default(TabIndicatorModifier tabIndicatorModifier0, a2 a20, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            a20 = tabIndicatorModifier0.c;
        }
        if((v1 & 2) != 0) {
            v = tabIndicatorModifier0.d;
        }
        if((v1 & 4) != 0) {
            z = tabIndicatorModifier0.e;
        }
        return tabIndicatorModifier0.copy(a20, v, z);
    }

    public TabIndicatorOffsetNode create() {
        return new TabIndicatorOffsetNode(this.c, this.d, this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TabIndicatorModifier)) {
            return false;
        }
        if(!A.areEqual(this.c, ((TabIndicatorModifier)object0).c)) {
            return false;
        }
        return this.d == ((TabIndicatorModifier)object0).d ? this.e == ((TabIndicatorModifier)object0).e : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final boolean getFollowContentSize() {
        return this.e;
    }

    public final int getSelectedTabIndex() {
        return this.d;
    }

    public final a2 getTabPositionsState() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.c(this.d, this.c.hashCode() * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TabIndicatorModifier(tabPositionsState=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", selectedTabIndex=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", followContentSize=");
        return e.s(stringBuilder0, this.e, ')');
    }

    public void update(TabIndicatorOffsetNode tabIndicatorOffsetNode0) {
        tabIndicatorOffsetNode0.setTabPositionsState(this.c);
        tabIndicatorOffsetNode0.setSelectedTabIndex(this.d);
        tabIndicatorOffsetNode0.setFollowContentSize(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((TabIndicatorOffsetNode)v0));
    }
}

