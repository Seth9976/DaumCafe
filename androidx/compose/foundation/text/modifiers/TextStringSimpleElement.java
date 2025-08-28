package androidx.compose.foundation.text.modifiers;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\b\u0002\u0010\n\u001A\u00020\t\u0012\b\b\u0002\u0010\f\u001A\u00020\u000B\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u000F\u001A\u00020\r\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0016\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001C\u001A\u00020\u000B2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u0096\u0002¢\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u001E\u0010\u001FJ\u0013\u0010!\u001A\u00020\u0017*\u00020 H\u0016¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "", "text", "Landroidx/compose/ui/text/k0;", "style", "Landroidx/compose/ui/text/font/s;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/Q;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/k0;Landroidx/compose/ui/text/font/s;IZIILandroidx/compose/ui/graphics/i0;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextStringSimpleElement extends r0 {
    public static final int $stable;
    public final String c;
    public final k0 d;
    public final s e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final i0 j;

    public TextStringSimpleElement(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, i0 i00, int v3, kotlin.jvm.internal.s s2) {
        this(s, k00, s1, ((v3 & 8) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 16) == 0 ? z : true), ((v3 & 0x20) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x40) == 0 ? v2 : 1), ((v3 & 0x80) == 0 ? i00 : null), null);
    }

    public TextStringSimpleElement(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, i0 i00, kotlin.jvm.internal.s s2) {
        super();
        this.c = s;
        this.d = k00;
        this.e = s1;
        this.f = v;
        this.g = z;
        this.h = v1;
        this.i = v2;
        this.j = i00;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public TextStringSimpleNode create() {
        return new TextStringSimpleNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, null);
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
        if(!(object0 instanceof TextStringSimpleElement)) {
            return false;
        }
        if(!A.areEqual(this.j, ((TextStringSimpleElement)object0).j)) {
            return false;
        }
        if(!A.areEqual(this.c, ((TextStringSimpleElement)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((TextStringSimpleElement)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((TextStringSimpleElement)object0).e)) {
            return false;
        }
        if(!Q.equals-impl0(this.f, ((TextStringSimpleElement)object0).f)) {
            return false;
        }
        if(this.g != ((TextStringSimpleElement)object0).g) {
            return false;
        }
        return this.h == ((TextStringSimpleElement)object0).h ? this.i == ((TextStringSimpleElement)object0).i : false;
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
        int v = ((j0.f((Q.hashCode-impl(this.f) + (this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.g) + this.h) * 0x1F + this.i) * 0x1F;
        return this.j == null ? v : v + this.j.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(TextStringSimpleNode textStringSimpleNode0) {
        textStringSimpleNode0.doInvalidations(textStringSimpleNode0.updateDraw(this.j, this.d), textStringSimpleNode0.updateText(this.c), textStringSimpleNode0.updateLayoutRelatedArgs-HuAbxIM(this.d, this.i, this.h, this.g, this.e, this.f));
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((TextStringSimpleNode)v0));
    }
}

