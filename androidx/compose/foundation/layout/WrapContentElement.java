package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!BA\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0018\u0010\u000B\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000F\u001A\u00020\u000E¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001A\u00020\u0015*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001C\u001A\u00020\u00052\b\u0010\u001B\u001A\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001F\u001A\u00020\u001EH\u0016¢\u0006\u0004\b\u001F\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/foundation/layout/Direction;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lg0/A;", "Landroidx/compose/ui/unit/LayoutDirection;", "Lg0/u;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/Direction;ZLU7/p;Ljava/lang/Object;Ljava/lang/String;)V", "create", "()Landroidx/compose/foundation/layout/WrapContentNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/layout/WrapContentNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class WrapContentElement extends r0 {
    public static final WrapContentElement.Companion Companion;
    public final Direction c;
    public final boolean d;
    public final p e;
    public final Object f;
    public final String g;

    static {
        WrapContentElement.Companion = new WrapContentElement.Companion(null);
    }

    public WrapContentElement(Direction direction0, boolean z, p p0, Object object0, String s) {
        super();
        this.c = direction0;
        this.d = z;
        this.e = p0;
        this.f = object0;
        this.g = s;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public WrapContentNode create() {
        return new WrapContentNode(this.c, this.d, this.e);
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
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(WrapContentElement.class != class0) {
            return false;
        }
        if(this.c != ((WrapContentElement)object0).c) {
            return false;
        }
        return this.d == ((WrapContentElement)object0).d ? A.areEqual(this.f, ((WrapContentElement)object0).f) : false;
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
        return this.f.hashCode() + j0.f(this.c.hashCode() * 0x1F, 0x1F, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName(this.g);
        n00.getProperties().set("align", this.f);
        n00.getProperties().set("unbounded", Boolean.valueOf(this.d));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(WrapContentNode wrapContentNode0) {
        wrapContentNode0.setDirection(this.c);
        wrapContentNode0.setUnbounded(this.d);
        wrapContentNode0.setAlignmentCallback(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((WrapContentNode)v0));
    }
}

