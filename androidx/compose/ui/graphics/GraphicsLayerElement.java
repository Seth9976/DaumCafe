package androidx.compose.ui.graphics;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b,\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\u0006\u0010\u0018\u001A\u00020\u0016\u0012\u0006\u0010\u001A\u001A\u00020\u0019\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010!\u001A\u00020 2\u0006\u0010\u001F\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001A\u00020 *\u00020#H\u0016\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010\'J\u0010\u0010)\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010\'J\u0010\u0010*\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b*\u0010\'J\u0010\u0010+\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010\'J\u0010\u0010,\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b,\u0010\'J\u0010\u0010-\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010\'J\u0010\u0010.\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b.\u0010\'J\u0010\u0010/\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b/\u0010\'J\u0010\u00100\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b0\u0010\'J\u0016\u00103\u001A\u00020\u000EH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b1\u00102J\u0010\u00104\u001A\u00020\u0010H\u00C6\u0003\u00A2\u0006\u0004\b4\u00105J\u0010\u00106\u001A\u00020\u0012H\u00C6\u0003\u00A2\u0006\u0004\b6\u00107J\u0012\u00108\u001A\u0004\u0018\u00010\u0014H\u00C6\u0003\u00A2\u0006\u0004\b8\u00109J\u0016\u0010;\u001A\u00020\u0016H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b:\u00102J\u0016\u0010=\u001A\u00020\u0016H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b<\u00102J\u0016\u0010@\u001A\u00020\u0019H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b>\u0010?J\u00BF\u0001\u0010C\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u00122\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001A\u00020\u00162\b\b\u0002\u0010\u0018\u001A\u00020\u00162\b\b\u0002\u0010\u001A\u001A\u00020\u0019H\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\bA\u0010BJ\u0010\u0010E\u001A\u00020DH\u00D6\u0001\u00A2\u0006\u0004\bE\u0010FJ\u0010\u0010H\u001A\u00020GH\u00D6\u0001\u00A2\u0006\u0004\bH\u0010?J\u001A\u0010K\u001A\u00020\u00122\b\u0010J\u001A\u0004\u0018\u00010IH\u00D6\u0003\u00A2\u0006\u0004\bK\u0010LR\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bM\u0010N\u001A\u0004\bO\u0010\'R\u0017\u0010\u0005\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bP\u0010N\u001A\u0004\bQ\u0010\'R\u0017\u0010\u0006\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bR\u0010N\u001A\u0004\bS\u0010\'R\u0017\u0010\u0007\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bT\u0010N\u001A\u0004\bU\u0010\'R\u0017\u0010\b\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bV\u0010N\u001A\u0004\bW\u0010\'R\u0017\u0010\t\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bX\u0010N\u001A\u0004\bY\u0010\'R\u0017\u0010\n\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\bZ\u0010N\u001A\u0004\b[\u0010\'R\u0017\u0010\u000B\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\\\u0010N\u001A\u0004\b]\u0010\'R\u0017\u0010\f\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b^\u0010N\u001A\u0004\b_\u0010\'R\u0017\u0010\r\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b`\u0010N\u001A\u0004\ba\u0010\'R\u001D\u0010\u000F\u001A\u00020\u000E8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\bb\u0010c\u001A\u0004\bd\u00102R\u0017\u0010\u0011\u001A\u00020\u00108\u0006\u00A2\u0006\f\n\u0004\be\u0010f\u001A\u0004\bg\u00105R\u0017\u0010\u0013\u001A\u00020\u00128\u0006\u00A2\u0006\f\n\u0004\bh\u0010i\u001A\u0004\bj\u00107R\u0019\u0010\u0015\u001A\u0004\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\bk\u0010l\u001A\u0004\bm\u00109R\u001D\u0010\u0017\u001A\u00020\u00168\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\bn\u0010c\u001A\u0004\bo\u00102R\u001D\u0010\u0018\u001A\u00020\u00168\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\bp\u0010c\u001A\u0004\bq\u00102R\u001D\u0010\u001A\u001A\u00020\u00198\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\br\u0010s\u001A\u0004\bt\u0010?\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006u"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/J1;", "transformOrigin", "Landroidx/compose/ui/graphics/w1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/n1;", "renderEffect", "Landroidx/compose/ui/graphics/b0;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/n0;", "compositingStrategy", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/w1;ZLandroidx/compose/ui/graphics/n1;JJILkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()F", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11-SzJe1aQ", "()J", "component11", "component12", "()Landroidx/compose/ui/graphics/w1;", "component13", "()Z", "component14", "()Landroidx/compose/ui/graphics/n1;", "component15-0d7_KjU", "component15", "component16-0d7_KjU", "component16", "component17--NrFUSI", "()I", "component17", "copy-JVvOYNQ", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/w1;ZLandroidx/compose/ui/graphics/n1;JJI)Landroidx/compose/ui/graphics/GraphicsLayerElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "F", "getScaleX", "d", "getScaleY", "e", "getAlpha", "f", "getTranslationX", "g", "getTranslationY", "h", "getShadowElevation", "i", "getRotationX", "j", "getRotationY", "k", "getRotationZ", "l", "getCameraDistance", "m", "J", "getTransformOrigin-SzJe1aQ", "n", "Landroidx/compose/ui/graphics/w1;", "getShape", "o", "Z", "getClip", "p", "Landroidx/compose/ui/graphics/n1;", "getRenderEffect", "q", "getAmbientShadowColor-0d7_KjU", "r", "getSpotShadowColor-0d7_KjU", "s", "I", "getCompositingStrategy--NrFUSI", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class GraphicsLayerElement extends r0 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final long m;
    public final w1 n;
    public final boolean o;
    public final n1 p;
    public final long q;
    public final long r;
    public final int s;

    public GraphicsLayerElement(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, s s0) {
        super();
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = f5;
        this.i = f6;
        this.j = f7;
        this.k = f8;
        this.l = f9;
        this.m = v;
        this.n = w10;
        this.o = z;
        this.p = n10;
        this.q = v1;
        this.r = v2;
        this.s = v3;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final float component1() {
        return this.c;
    }

    public final float component10() {
        return this.l;
    }

    public final long component11-SzJe1aQ() {
        return this.m;
    }

    public final w1 component12() {
        return this.n;
    }

    public final boolean component13() {
        return this.o;
    }

    public final n1 component14() {
        return this.p;
    }

    public final long component15-0d7_KjU() {
        return this.q;
    }

    public final long component16-0d7_KjU() {
        return this.r;
    }

    public final int component17--NrFUSI() {
        return this.s;
    }

    public final float component2() {
        return this.d;
    }

    public final float component3() {
        return this.e;
    }

    public final float component4() {
        return this.f;
    }

    public final float component5() {
        return this.g;
    }

    public final float component6() {
        return this.h;
    }

    public final float component7() {
        return this.i;
    }

    public final float component8() {
        return this.j;
    }

    public final float component9() {
        return this.k;
    }

    public final GraphicsLayerElement copy-JVvOYNQ(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3) {
        return new GraphicsLayerElement(f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, n10, v1, v2, v3, null);
    }

    public static GraphicsLayerElement copy-JVvOYNQ$default(GraphicsLayerElement graphicsLayerElement0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, int v4, Object object0) {
        float f10 = (v4 & 1) == 0 ? f : graphicsLayerElement0.c;
        float f11 = (v4 & 2) == 0 ? f1 : graphicsLayerElement0.d;
        float f12 = (v4 & 4) == 0 ? f2 : graphicsLayerElement0.e;
        float f13 = (v4 & 8) == 0 ? f3 : graphicsLayerElement0.f;
        float f14 = (v4 & 16) == 0 ? f4 : graphicsLayerElement0.g;
        float f15 = (v4 & 0x20) == 0 ? f5 : graphicsLayerElement0.h;
        float f16 = (v4 & 0x40) == 0 ? f6 : graphicsLayerElement0.i;
        float f17 = (v4 & 0x80) == 0 ? f7 : graphicsLayerElement0.j;
        float f18 = (v4 & 0x100) == 0 ? f8 : graphicsLayerElement0.k;
        float f19 = (v4 & 0x200) == 0 ? f9 : graphicsLayerElement0.l;
        long v5 = (v4 & 0x400) == 0 ? v : graphicsLayerElement0.m;
        w1 w11 = (v4 & 0x800) == 0 ? w10 : graphicsLayerElement0.n;
        boolean z1 = (v4 & 0x1000) == 0 ? z : graphicsLayerElement0.o;
        n1 n11 = (v4 & 0x2000) == 0 ? n10 : graphicsLayerElement0.p;
        long v6 = (v4 & 0x4000) == 0 ? v1 : graphicsLayerElement0.q;
        long v7 = (v4 & 0x8000) == 0 ? v2 : graphicsLayerElement0.r;
        return (v4 & 0x10000) == 0 ? graphicsLayerElement0.copy-JVvOYNQ(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, v5, w11, z1, n11, v6, v7, v3) : graphicsLayerElement0.copy-JVvOYNQ(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, v5, w11, z1, n11, v6, v7, graphicsLayerElement0.s);
    }

    public SimpleGraphicsLayerModifier create() {
        return new SimpleGraphicsLayerModifier(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, null);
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
        if(!(object0 instanceof GraphicsLayerElement)) {
            return false;
        }
        if(Float.compare(this.c, ((GraphicsLayerElement)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((GraphicsLayerElement)object0).d) != 0) {
            return false;
        }
        if(Float.compare(this.e, ((GraphicsLayerElement)object0).e) != 0) {
            return false;
        }
        if(Float.compare(this.f, ((GraphicsLayerElement)object0).f) != 0) {
            return false;
        }
        if(Float.compare(this.g, ((GraphicsLayerElement)object0).g) != 0) {
            return false;
        }
        if(Float.compare(this.h, ((GraphicsLayerElement)object0).h) != 0) {
            return false;
        }
        if(Float.compare(this.i, ((GraphicsLayerElement)object0).i) != 0) {
            return false;
        }
        if(Float.compare(this.j, ((GraphicsLayerElement)object0).j) != 0) {
            return false;
        }
        if(Float.compare(this.k, ((GraphicsLayerElement)object0).k) != 0) {
            return false;
        }
        if(Float.compare(this.l, ((GraphicsLayerElement)object0).l) != 0) {
            return false;
        }
        if(!J1.equals-impl0(this.m, ((GraphicsLayerElement)object0).m)) {
            return false;
        }
        if(!A.areEqual(this.n, ((GraphicsLayerElement)object0).n)) {
            return false;
        }
        if(this.o != ((GraphicsLayerElement)object0).o) {
            return false;
        }
        if(!A.areEqual(this.p, ((GraphicsLayerElement)object0).p)) {
            return false;
        }
        if(!b0.equals-impl0(this.q, ((GraphicsLayerElement)object0).q)) {
            return false;
        }
        return b0.equals-impl0(this.r, ((GraphicsLayerElement)object0).r) ? n0.equals-impl0(this.s, ((GraphicsLayerElement)object0).s) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final float getAlpha() {
        return this.e;
    }

    public final long getAmbientShadowColor-0d7_KjU() {
        return this.q;
    }

    public final float getCameraDistance() {
        return this.l;
    }

    public final boolean getClip() {
        return this.o;
    }

    public final int getCompositingStrategy--NrFUSI() {
        return this.s;
    }

    public final n1 getRenderEffect() {
        return this.p;
    }

    public final float getRotationX() {
        return this.i;
    }

    public final float getRotationY() {
        return this.j;
    }

    public final float getRotationZ() {
        return this.k;
    }

    public final float getScaleX() {
        return this.c;
    }

    public final float getScaleY() {
        return this.d;
    }

    public final float getShadowElevation() {
        return this.h;
    }

    public final w1 getShape() {
        return this.n;
    }

    public final long getSpotShadowColor-0d7_KjU() {
        return this.r;
    }

    public final long getTransformOrigin-SzJe1aQ() {
        return this.m;
    }

    public final float getTranslationX() {
        return this.f;
    }

    public final float getTranslationY() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = j0.f((this.n.hashCode() + (J1.hashCode-impl(this.m) + e.a(this.l, e.a(this.k, e.a(this.j, e.a(this.i, e.a(this.h, e.a(this.g, e.a(this.f, e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F)) * 0x1F) * 0x1F, 0x1F, this.o);
        return this.p == null ? n0.hashCode-impl(this.s) + j0.d(j0.d(v * 0x1F, 0x1F, this.q), 0x1F, this.r) : n0.hashCode-impl(this.s) + j0.d(j0.d((v + this.p.hashCode()) * 0x1F, 0x1F, this.q), 0x1F, this.r);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("graphicsLayer");
        n00.getProperties().set("scaleX", this.c);
        n00.getProperties().set("scaleY", this.d);
        n00.getProperties().set("alpha", this.e);
        n00.getProperties().set("translationX", this.f);
        n00.getProperties().set("translationY", this.g);
        n00.getProperties().set("shadowElevation", this.h);
        n00.getProperties().set("rotationX", this.i);
        n00.getProperties().set("rotationY", this.j);
        n00.getProperties().set("rotationZ", this.k);
        n00.getProperties().set("cameraDistance", this.l);
        n00.getProperties().set("transformOrigin", J1.box-impl(this.m));
        n00.getProperties().set("shape", this.n);
        j0.k(this.o, n00.getProperties(), "clip", n00).set("renderEffect", this.p);
        n00.getProperties().set("ambientShadowColor", b0.box-impl(this.q));
        n00.getProperties().set("spotShadowColor", b0.box-impl(this.r));
        n00.getProperties().set("compositingStrategy", n0.box-impl(this.s));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GraphicsLayerElement(scaleX=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", scaleY=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", alpha=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", translationX=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", translationY=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", shadowElevation=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", rotationX=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", rotationY=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", rotationZ=");
        stringBuilder0.append(this.k);
        stringBuilder0.append(", cameraDistance=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(", transformOrigin=");
        stringBuilder0.append(J1.toString-impl(this.m));
        stringBuilder0.append(", shape=");
        stringBuilder0.append(this.n);
        stringBuilder0.append(", clip=");
        stringBuilder0.append(this.o);
        stringBuilder0.append(", renderEffect=");
        stringBuilder0.append(this.p);
        stringBuilder0.append(", ambientShadowColor=");
        j0.z(this.q, ", spotShadowColor=", stringBuilder0);
        j0.z(this.r, ", compositingStrategy=", stringBuilder0);
        stringBuilder0.append(n0.toString-impl(this.s));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public void update(SimpleGraphicsLayerModifier simpleGraphicsLayerModifier0) {
        simpleGraphicsLayerModifier0.setScaleX(this.c);
        simpleGraphicsLayerModifier0.setScaleY(this.d);
        simpleGraphicsLayerModifier0.setAlpha(this.e);
        simpleGraphicsLayerModifier0.setTranslationX(this.f);
        simpleGraphicsLayerModifier0.setTranslationY(this.g);
        simpleGraphicsLayerModifier0.setShadowElevation(this.h);
        simpleGraphicsLayerModifier0.setRotationX(this.i);
        simpleGraphicsLayerModifier0.setRotationY(this.j);
        simpleGraphicsLayerModifier0.setRotationZ(this.k);
        simpleGraphicsLayerModifier0.setCameraDistance(this.l);
        simpleGraphicsLayerModifier0.setTransformOrigin-__ExYCQ(this.m);
        simpleGraphicsLayerModifier0.setShape(this.n);
        simpleGraphicsLayerModifier0.setClip(this.o);
        simpleGraphicsLayerModifier0.setRenderEffect(this.p);
        simpleGraphicsLayerModifier0.setAmbientShadowColor-8_81llA(this.q);
        simpleGraphicsLayerModifier0.setSpotShadowColor-8_81llA(this.r);
        simpleGraphicsLayerModifier0.setCompositingStrategy-aDBOjCE(this.s);
        simpleGraphicsLayerModifier0.invalidateLayerBlock();
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((SimpleGraphicsLayerModifier)v0));
    }
}

