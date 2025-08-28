package androidx.compose.ui.layout;

import U7.l;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.s0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import g0.v;

public abstract class M0 {
    public static final int $stable = 8;
    public boolean a;

    public M0() {
        super();
    }

    public abstract LayoutDirection a();

    public static final void access$handleMotionFrameOfReferencePlacement(M0 m00, N0 n00) {
        m00.getClass();
        if(n00 instanceof s0) {
            ((s0)n00).setPlacedUnderMotionFrameOfReference(m00.a);
        }
    }

    public abstract int b();

    public float current(R0 r00, float f) {
        return f;
    }

    public N getCoordinates() {
        return null;
    }

    public final void place(N0 n00, int v, int v1, float f) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v.IntOffset(v, v1), n00.f), f, null);
    }

    public static void place$default(M0 m00, N0 n00, int v, int v1, float f, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        m00.place(n00, v, v1, f);
    }

    public final void place-70tqf50(N0 n00, long v, float f) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, null);
    }

    public static void place-70tqf50$default(M0 m00, N0 n00, long v, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        m00.place-70tqf50(n00, v, f);
    }

    public final void placeApparentToRealOffset-aW-9-wM$ui_release(N0 n00, long v, float f, l l0) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, l0);
    }

    public final void placeApparentToRealOffset-aW-9-wM$ui_release(N0 n00, long v, float f, GraphicsLayer graphicsLayer0) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v, n00.f), f, graphicsLayer0);
    }

    public final void placeAutoMirrored-aW-9-wM$ui_release(N0 n00, long v, float f, l l0) {
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v1 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.c(u.plus-qkQi6aY(v.IntOffset(v1 - n00.getWidth() - u.getX-impl(v), u.getY-impl(v)), n00.f), f, l0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, l0);
    }

    public final void placeAutoMirrored-aW-9-wM$ui_release(N0 n00, long v, float f, GraphicsLayer graphicsLayer0) {
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v1 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.d(u.plus-qkQi6aY(v.IntOffset(v1 - n00.getWidth() - u.getX-impl(v), u.getY-impl(v)), n00.f), f, graphicsLayer0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v, n00.f), f, graphicsLayer0);
    }

    public final void placeRelative(N0 n00, int v, int v1, float f) {
        long v2 = v.IntOffset(v, v1);
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v3 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.c(u.plus-qkQi6aY(v.IntOffset(v3 - n00.getWidth() - u.getX-impl(v2), u.getY-impl(v2)), n00.f), f, null);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v2, n00.f), f, null);
    }

    public static void placeRelative$default(M0 m00, N0 n00, int v, int v1, float f, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        m00.placeRelative(n00, v, v1, f);
    }

    public final void placeRelative-70tqf50(N0 n00, long v, float f) {
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v1 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.c(u.plus-qkQi6aY(v.IntOffset(v1 - n00.getWidth() - u.getX-impl(v), u.getY-impl(v)), n00.f), f, null);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, null);
    }

    public static void placeRelative-70tqf50$default(M0 m00, N0 n00, long v, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        m00.placeRelative-70tqf50(n00, v, f);
    }

    public final void placeRelativeWithLayer(N0 n00, int v, int v1, float f, l l0) {
        long v2 = v.IntOffset(v, v1);
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v3 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.c(u.plus-qkQi6aY(v.IntOffset(v3 - n00.getWidth() - u.getX-impl(v2), u.getY-impl(v2)), n00.f), f, l0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v2, n00.f), f, l0);
    }

    public final void placeRelativeWithLayer(N0 n00, int v, int v1, GraphicsLayer graphicsLayer0, float f) {
        long v2 = v.IntOffset(v, v1);
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v3 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.d(u.plus-qkQi6aY(v.IntOffset(v3 - n00.getWidth() - u.getX-impl(v2), u.getY-impl(v2)), n00.f), f, graphicsLayer0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v2, n00.f), f, graphicsLayer0);
    }

    public static void placeRelativeWithLayer$default(M0 m00, N0 n00, int v, int v1, float f, l l0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        if((v2 & 8) != 0) {
            l0 = O0.access$getDefaultLayerBlock$p();
        }
        m00.placeRelativeWithLayer(n00, v, v1, f, l0);
    }

    public static void placeRelativeWithLayer$default(M0 m00, N0 n00, int v, int v1, GraphicsLayer graphicsLayer0, float f, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
        }
        if((v2 & 8) != 0) {
            f = 0.0f;
        }
        m00.placeRelativeWithLayer(n00, v, v1, graphicsLayer0, f);
    }

    public final void placeRelativeWithLayer-aW-9-wM(N0 n00, long v, float f, l l0) {
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v1 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.c(u.plus-qkQi6aY(v.IntOffset(v1 - n00.getWidth() - u.getX-impl(v), u.getY-impl(v)), n00.f), f, l0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, l0);
    }

    public final void placeRelativeWithLayer-aW-9-wM(N0 n00, long v, GraphicsLayer graphicsLayer0, float f) {
        if(this.a() != LayoutDirection.Ltr && this.b() != 0) {
            int v1 = this.b();
            M0.access$handleMotionFrameOfReferencePlacement(this, n00);
            n00.d(u.plus-qkQi6aY(v.IntOffset(v1 - n00.getWidth() - u.getX-impl(v), u.getY-impl(v)), n00.f), f, graphicsLayer0);
            return;
        }
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v, n00.f), f, graphicsLayer0);
    }

    public static void placeRelativeWithLayer-aW-9-wM$default(M0 m00, N0 n00, long v, float f, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            l0 = O0.access$getDefaultLayerBlock$p();
        }
        m00.placeRelativeWithLayer-aW-9-wM(n00, v, f, l0);
    }

    public static void placeRelativeWithLayer-aW-9-wM$default(M0 m00, N0 n00, long v, GraphicsLayer graphicsLayer0, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
        }
        if((v1 & 4) != 0) {
            f = 0.0f;
        }
        m00.placeRelativeWithLayer-aW-9-wM(n00, v, graphicsLayer0, f);
    }

    public final void placeWithLayer(N0 n00, int v, int v1, float f, l l0) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v.IntOffset(v, v1), n00.f), f, l0);
    }

    public final void placeWithLayer(N0 n00, int v, int v1, GraphicsLayer graphicsLayer0, float f) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v.IntOffset(v, v1), n00.f), f, graphicsLayer0);
    }

    public static void placeWithLayer$default(M0 m00, N0 n00, int v, int v1, float f, l l0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        if((v2 & 8) != 0) {
            l0 = O0.access$getDefaultLayerBlock$p();
        }
        m00.placeWithLayer(n00, v, v1, f, l0);
    }

    public static void placeWithLayer$default(M0 m00, N0 n00, int v, int v1, GraphicsLayer graphicsLayer0, float f, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
        }
        if((v2 & 8) != 0) {
            f = 0.0f;
        }
        m00.placeWithLayer(n00, v, v1, graphicsLayer0, f);
    }

    public final void placeWithLayer-aW-9-wM(N0 n00, long v, float f, l l0) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.c(u.plus-qkQi6aY(v, n00.f), f, l0);
    }

    public final void placeWithLayer-aW-9-wM(N0 n00, long v, GraphicsLayer graphicsLayer0, float f) {
        M0.access$handleMotionFrameOfReferencePlacement(this, n00);
        n00.d(u.plus-qkQi6aY(v, n00.f), f, graphicsLayer0);
    }

    public static void placeWithLayer-aW-9-wM$default(M0 m00, N0 n00, long v, float f, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            l0 = O0.access$getDefaultLayerBlock$p();
        }
        m00.placeWithLayer-aW-9-wM(n00, v, f, l0);
    }

    public static void placeWithLayer-aW-9-wM$default(M0 m00, N0 n00, long v, GraphicsLayer graphicsLayer0, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
        }
        if((v1 & 4) != 0) {
            f = 0.0f;
        }
        m00.placeWithLayer-aW-9-wM(n00, v, graphicsLayer0, f);
    }

    public final void withMotionFrameOfReferencePlacement(l l0) {
        this.a = true;
        l0.invoke(this);
        this.a = false;
    }
}

