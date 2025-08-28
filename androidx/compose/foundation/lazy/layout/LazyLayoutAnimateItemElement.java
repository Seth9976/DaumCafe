package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.animation.core.H;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0014\u001A\u00020\u00002\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001A\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001A\u001A\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CHÖ\u0003¢\u0006\u0004\b\u001F\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/lazy/layout/k;", "Landroidx/compose/animation/core/H;", "", "fadeInSpec", "Lg0/u;", "placementSpec", "fadeOutSpec", "<init>", "(Landroidx/compose/animation/core/H;Landroidx/compose/animation/core/H;Landroidx/compose/animation/core/H;)V", "create", "()Landroidx/compose/foundation/lazy/layout/k;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/lazy/layout/k;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy", "(Landroidx/compose/animation/core/H;Landroidx/compose/animation/core/H;Landroidx/compose/animation/core/H;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LazyLayoutAnimateItemElement extends r0 {
    public static final int $stable;
    public final H c;
    public final H d;
    public final H e;

    public LazyLayoutAnimateItemElement(H h0, H h1, H h2) {
        super();
        this.c = h0;
        this.d = h1;
        this.e = h2;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final LazyLayoutAnimateItemElement copy(H h0, H h1, H h2) {
        return new LazyLayoutAnimateItemElement(h0, h1, h2);
    }

    public static LazyLayoutAnimateItemElement copy$default(LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement0, H h0, H h1, H h2, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = lazyLayoutAnimateItemElement0.c;
        }
        if((v & 2) != 0) {
            h1 = lazyLayoutAnimateItemElement0.d;
        }
        if((v & 4) != 0) {
            h2 = lazyLayoutAnimateItemElement0.e;
        }
        return lazyLayoutAnimateItemElement0.copy(h0, h1, h2);
    }

    public k create() {
        return new k(this.c, this.d, this.e);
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
        if(!(object0 instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((LazyLayoutAnimateItemElement)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((LazyLayoutAnimateItemElement)object0).d) ? A.areEqual(this.e, ((LazyLayoutAnimateItemElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = 0;
        int v1 = this.c == null ? 0 : this.c.hashCode();
        int v2 = this.d == null ? 0 : this.d.hashCode();
        H h0 = this.e;
        if(h0 != null) {
            v = h0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("animateItem");
        n00.getProperties().set("fadeInSpec", this.c);
        n00.getProperties().set("placementSpec", this.d);
        n00.getProperties().set("fadeOutSpec", this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.c + ", placementSpec=" + this.d + ", fadeOutSpec=" + this.e + ')';
    }

    public void update(k k0) {
        k0.setFadeInSpec(this.c);
        k0.setPlacementSpec(this.d);
        k0.setFadeOutSpec(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((k)v0));
    }
}

