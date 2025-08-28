package androidx.compose.ui.draw;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\t\u00A2\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001A\u00020\u0011*\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0019\u001A\u00020\u0003H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001A\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0016\u0010 \u001A\u00020\tH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0016\u0010\"\u001A\u00020\tH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b!\u0010\u001FJE\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u000B\u001A\u00020\tH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010\'\u001A\u00020&H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010*\u001A\u00020)H\u00D6\u0001\u00A2\u0006\u0004\b*\u0010+J\u001A\u0010.\u001A\u00020\u00072\b\u0010-\u001A\u0004\u0018\u00010,H\u00D6\u0003\u00A2\u0006\u0004\b.\u0010/R\u001D\u0010\u0004\u001A\u00020\u00038\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b0\u00101\u001A\u0004\b2\u0010\u0018R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b3\u00104\u001A\u0004\b5\u0010\u001BR\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b6\u00107\u001A\u0004\b8\u0010\u001DR\u001D\u0010\n\u001A\u00020\t8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b9\u0010:\u001A\u0004\b;\u0010\u001FR\u001D\u0010\u000B\u001A\u00020\t8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b<\u0010:\u001A\u0004\b=\u0010\u001F\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006>"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "Lg0/j;", "elevation", "Landroidx/compose/ui/graphics/w1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/b0;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/w1;ZJJLkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1-D9Ej5fM", "()F", "component1", "component2", "()Landroidx/compose/ui/graphics/w1;", "component3", "()Z", "component4-0d7_KjU", "()J", "component4", "component5-0d7_KjU", "component5", "copy-gNMxBKI", "(FLandroidx/compose/ui/graphics/w1;ZJJ)Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "F", "getElevation-D9Ej5fM", "d", "Landroidx/compose/ui/graphics/w1;", "getShape", "e", "Z", "getClip", "f", "J", "getAmbientColor-0d7_KjU", "g", "getSpotColor-0d7_KjU", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ShadowGraphicsLayerElement extends r0 {
    public static final int $stable;
    public final float c;
    public final w1 d;
    public final boolean e;
    public final long f;
    public final long g;

    public ShadowGraphicsLayerElement(float f, w1 w10, boolean z, long v, long v1, s s0) {
        super();
        this.c = f;
        this.d = w10;
        this.e = z;
        this.f = v;
        this.g = v1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final float component1-D9Ej5fM() {
        return this.c;
    }

    public final w1 component2() {
        return this.d;
    }

    public final boolean component3() {
        return this.e;
    }

    public final long component4-0d7_KjU() {
        return this.f;
    }

    public final long component5-0d7_KjU() {
        return this.g;
    }

    public final ShadowGraphicsLayerElement copy-gNMxBKI(float f, w1 w10, boolean z, long v, long v1) {
        return new ShadowGraphicsLayerElement(f, w10, z, v, v1, null);
    }

    public static ShadowGraphicsLayerElement copy-gNMxBKI$default(ShadowGraphicsLayerElement shadowGraphicsLayerElement0, float f, w1 w10, boolean z, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            f = shadowGraphicsLayerElement0.c;
        }
        if((v2 & 2) != 0) {
            w10 = shadowGraphicsLayerElement0.d;
        }
        if((v2 & 4) != 0) {
            z = shadowGraphicsLayerElement0.e;
        }
        if((v2 & 8) != 0) {
            v = shadowGraphicsLayerElement0.f;
        }
        if((v2 & 16) != 0) {
            v1 = shadowGraphicsLayerElement0.g;
        }
        return shadowGraphicsLayerElement0.copy-gNMxBKI(f, w10, z, v, v1);
    }

    public BlockGraphicsLayerModifier create() {
        return new BlockGraphicsLayerModifier(new ShadowGraphicsLayerElement.createBlock.1(this));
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
        if(!(object0 instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((ShadowGraphicsLayerElement)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((ShadowGraphicsLayerElement)object0).d)) {
            return false;
        }
        if(this.e != ((ShadowGraphicsLayerElement)object0).e) {
            return false;
        }
        return b0.equals-impl0(this.f, ((ShadowGraphicsLayerElement)object0).f) ? b0.equals-impl0(this.g, ((ShadowGraphicsLayerElement)object0).g) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final long getAmbientColor-0d7_KjU() {
        return this.f;
    }

    public final boolean getClip() {
        return this.e;
    }

    public final float getElevation-D9Ej5fM() {
        return this.c;
    }

    public final w1 getShape() {
        return this.d;
    }

    public final long getSpotColor-0d7_KjU() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return b0.hashCode-impl(this.g) + j0.d(j0.f((this.d.hashCode() + j.hashCode-impl(this.c) * 0x1F) * 0x1F, 0x1F, this.e), 0x1F, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("shadow");
        j0.j(this.c, n00.getProperties(), "elevation", n00).set("shape", this.d);
        j0.k(this.e, n00.getProperties(), "clip", n00).set("ambientColor", b0.box-impl(this.f));
        n00.getProperties().set("spotColor", b0.box-impl(this.g));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        j0.w(this.c, ", shape=", stringBuilder0);
        stringBuilder0.append(this.d);
        stringBuilder0.append(", clip=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", ambientColor=");
        j0.z(this.f, ", spotColor=", stringBuilder0);
        stringBuilder0.append(b0.toString-impl(this.g));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public void update(BlockGraphicsLayerModifier blockGraphicsLayerModifier0) {
        blockGraphicsLayerModifier0.setLayerBlock(new ShadowGraphicsLayerElement.createBlock.1(this));
        blockGraphicsLayerModifier0.invalidateLayerBlock();
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((BlockGraphicsLayerModifier)v0));
    }
}

