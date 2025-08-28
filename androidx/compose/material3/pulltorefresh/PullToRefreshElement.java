package androidx.compose.material3.pulltorefresh;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u00062\u0006\u0010\u0011\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001A\u00020\u0006*\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u0018J\u0010\u0010\u001C\u001A\u00020\tH\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0016\u0010 \u001A\u00020\u000BH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJK\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\u000BH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010%\u001A\u00020$H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&J\u0010\u0010(\u001A\u00020\'H\u00D6\u0001\u00A2\u0006\u0004\b(\u0010)J\u001A\u0010,\u001A\u00020\u00032\b\u0010+\u001A\u0004\u0018\u00010*H\u00D6\u0003\u00A2\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b.\u0010/\u001A\u0004\b\u0004\u0010\u0018R\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006\u00A2\u0006\f\n\u0004\b0\u00101\u001A\u0004\b2\u0010\u001AR\u0017\u0010\b\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b3\u0010/\u001A\u0004\b4\u0010\u0018R\u0017\u0010\n\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b5\u00106\u001A\u0004\b7\u0010\u001DR\u001D\u0010\f\u001A\u00020\u000B8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010\u001F\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006;"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;", "", "isRefreshing", "Lkotlin/Function0;", "Lkotlin/L;", "onRefresh", "enabled", "Landroidx/compose/material3/pulltorefresh/b;", "state", "Lg0/j;", "threshold", "<init>", "(ZLU7/a;ZLandroidx/compose/material3/pulltorefresh/b;FLkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;", "node", "update", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Z", "component2", "()LU7/a;", "component3", "component4", "()Landroidx/compose/material3/pulltorefresh/b;", "component5-D9Ej5fM", "()F", "component5", "copy-M2VBTUQ", "(ZLU7/a;ZLandroidx/compose/material3/pulltorefresh/b;F)Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Z", "d", "LU7/a;", "getOnRefresh", "e", "getEnabled", "f", "Landroidx/compose/material3/pulltorefresh/b;", "getState", "g", "F", "getThreshold-D9Ej5fM", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PullToRefreshElement extends r0 {
    public static final int $stable;
    public final boolean c;
    public final a d;
    public final boolean e;
    public final b f;
    public final float g;

    public PullToRefreshElement(boolean z, a a0, boolean z1, b b0, float f, s s0) {
        super();
        this.c = z;
        this.d = a0;
        this.e = z1;
        this.f = b0;
        this.g = f;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final boolean component1() {
        return this.c;
    }

    public final a component2() {
        return this.d;
    }

    public final boolean component3() {
        return this.e;
    }

    public final b component4() {
        return this.f;
    }

    public final float component5-D9Ej5fM() {
        return this.g;
    }

    public final PullToRefreshElement copy-M2VBTUQ(boolean z, a a0, boolean z1, b b0, float f) {
        return new PullToRefreshElement(z, a0, z1, b0, f, null);
    }

    public static PullToRefreshElement copy-M2VBTUQ$default(PullToRefreshElement pullToRefreshElement0, boolean z, a a0, boolean z1, b b0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            z = pullToRefreshElement0.c;
        }
        if((v & 2) != 0) {
            a0 = pullToRefreshElement0.d;
        }
        if((v & 4) != 0) {
            z1 = pullToRefreshElement0.e;
        }
        if((v & 8) != 0) {
            b0 = pullToRefreshElement0.f;
        }
        if((v & 16) != 0) {
            f = pullToRefreshElement0.g;
        }
        return pullToRefreshElement0.copy-M2VBTUQ(z, a0, z1, b0, f);
    }

    public PullToRefreshModifierNode create() {
        return new PullToRefreshModifierNode(this.c, this.d, this.e, this.f, this.g, null);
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
        if(!(object0 instanceof PullToRefreshElement)) {
            return false;
        }
        if(this.c != ((PullToRefreshElement)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((PullToRefreshElement)object0).d)) {
            return false;
        }
        if(this.e != ((PullToRefreshElement)object0).e) {
            return false;
        }
        return A.areEqual(this.f, ((PullToRefreshElement)object0).f) ? j.equals-impl0(this.g, ((PullToRefreshElement)object0).g) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final boolean getEnabled() {
        return this.e;
    }

    public final a getOnRefresh() {
        return this.d;
    }

    public final b getState() {
        return this.f;
    }

    public final float getThreshold-D9Ej5fM() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return j.hashCode-impl(this.g) + (this.f.hashCode() + j0.f(e.c(this.d, Boolean.hashCode(this.c) * 0x1F, 0x1F), 0x1F, this.e)) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("PullToRefreshModifierNode");
        j0.k(this.c, n00.getProperties(), "isRefreshing", n00).set("onRefresh", this.d);
        j0.k(this.e, n00.getProperties(), "enabled", n00).set("state", this.f);
        n00.getProperties().set("threshold", j.box-impl(this.g));
    }

    public final boolean isRefreshing() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "PullToRefreshElement(isRefreshing=" + this.c + ", onRefresh=" + this.d + ", enabled=" + this.e + ", state=" + this.f + ", threshold=" + j.toString-impl(this.g) + ')';
    }

    public void update(PullToRefreshModifierNode pullToRefreshModifierNode0) {
        pullToRefreshModifierNode0.setOnRefresh(this.d);
        pullToRefreshModifierNode0.setEnabled(this.e);
        pullToRefreshModifierNode0.setState(this.f);
        pullToRefreshModifierNode0.setThreshold-0680j_4(this.g);
        boolean z = this.c;
        if(pullToRefreshModifierNode0.isRefreshing() != z) {
            pullToRefreshModifierNode0.setRefreshing(z);
            pullToRefreshModifierNode0.update();
        }
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((PullToRefreshModifierNode)v0));
    }
}

