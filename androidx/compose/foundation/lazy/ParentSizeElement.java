package androidx.compose.foundation.lazy;

import U7.l;
import U7.p;
import androidx.compose.runtime.a2;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001B\u001A\u00020\u0010*\u00020\u001AH\u0016¢\u0006\u0004\b\u001B\u0010\u001CR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 R\u001F\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$R\u001F\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001A\u0004\b&\u0010$R\u0017\u0010\n\u001A\u00020\t8\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/lazy/ParentSizeNode;", "", "fraction", "Landroidx/compose/runtime/a2;", "", "widthState", "heightState", "", "inspectorName", "<init>", "(FLandroidx/compose/runtime/a2;Landroidx/compose/runtime/a2;Ljava/lang/String;)V", "create", "()Landroidx/compose/foundation/lazy/ParentSizeNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/lazy/ParentSizeNode;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "c", "F", "getFraction", "()F", "d", "Landroidx/compose/runtime/a2;", "getWidthState", "()Landroidx/compose/runtime/a2;", "e", "getHeightState", "f", "Ljava/lang/String;", "getInspectorName", "()Ljava/lang/String;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ParentSizeElement extends r0 {
    public final float c;
    public final a2 d;
    public final a2 e;
    public final String f;

    public ParentSizeElement(float f, a2 a20, a2 a21, String s) {
        super();
        this.c = f;
        this.d = a20;
        this.e = a21;
        this.f = s;
    }

    public ParentSizeElement(float f, a2 a20, a2 a21, String s, int v, s s1) {
        if((v & 2) != 0) {
            a20 = null;
        }
        if((v & 4) != 0) {
            a21 = null;
        }
        this(f, a20, a21, s);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public ParentSizeNode create() {
        return new ParentSizeNode(this.c, this.d, this.e);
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
        return object0 instanceof ParentSizeElement ? this.c == ((ParentSizeElement)object0).c && A.areEqual(this.d, ((ParentSizeElement)object0).d) && A.areEqual(this.e, ((ParentSizeElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final float getFraction() {
        return this.c;
    }

    public final a2 getHeightState() {
        return this.e;
    }

    public final String getInspectorName() {
        return this.f;
    }

    public final a2 getWidthState() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = 0;
        int v1 = this.d == null ? 0 : this.d.hashCode();
        a2 a20 = this.e;
        if(a20 != null) {
            v = a20.hashCode();
        }
        return Float.hashCode(this.c) + (v1 * 0x1F + v) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName(this.f);
        n00.setValue(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(ParentSizeNode parentSizeNode0) {
        parentSizeNode0.setFraction(this.c);
        parentSizeNode0.setWidthState(this.d);
        parentSizeNode0.setHeightState(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ParentSizeNode)v0));
    }
}

