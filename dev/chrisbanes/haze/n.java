package dev.chrisbanes.haze;

import O.l;
import android.graphics.RenderNode;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import com.kakao.adfit.n.A;
import kotlin.jvm.internal.s;

public final class n {
    public final c a;
    public final U0 b;
    public final U0 c;
    public final RenderNode d;
    public l e;
    public l f;
    public float g;
    public float h;
    public long i;
    public w1 j;
    public boolean k;
    public boolean l;
    public boolean m;

    public n(c c0, U0 u00, U0 u01, RenderNode renderNode0, l l0, l l1, float f, float f1, long v, w1 w10, boolean z, boolean z1, boolean z2, int v1, s s0) {
        RenderNode renderNode1 = (v1 & 8) == 0 ? renderNode0 : A.A();
        long v2 = (v1 & 0x100) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        this(c0, u00, u01, renderNode1, ((v1 & 16) == 0 ? l0 : l.Companion.getZero()), ((v1 & 0x20) == 0 ? l1 : l.Companion.getZero()), ((v1 & 0x40) == 0 ? f : 0.0f), ((v1 & 0x80) == 0 ? f1 : 0.0f), v2, ((v1 & 0x200) == 0 ? w10 : m1.getRectangleShape()), ((v1 & 0x400) == 0 ? z : true), ((v1 & 0x800) == 0 ? z1 : true), ((v1 & 0x1000) == 0 ? z2 : true), null);
    }

    public n(c c0, U0 u00, U0 u01, RenderNode renderNode0, l l0, l l1, float f, float f1, long v, w1 w10, boolean z, boolean z1, boolean z2, s s0) {
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "area");
        kotlin.jvm.internal.A.checkNotNullParameter(u00, "path");
        kotlin.jvm.internal.A.checkNotNullParameter(u01, "contentClipPath");
        kotlin.jvm.internal.A.checkNotNullParameter(renderNode0, "renderNode");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "bounds");
        kotlin.jvm.internal.A.checkNotNullParameter(l1, "contentClipBounds");
        kotlin.jvm.internal.A.checkNotNullParameter(w10, "shape");
        super();
        this.a = c0;
        this.b = u00;
        this.c = u01;
        this.d = renderNode0;
        this.e = l0;
        this.f = l1;
        this.g = f;
        this.h = f1;
        this.i = v;
        this.j = w10;
        this.k = z;
        this.l = z1;
        this.m = z2;
    }

    public final c getArea() {
        return this.a;
    }

    public final float getBlurRadiusPx() {
        return this.g;
    }

    public final l getBounds() {
        return this.e;
    }

    public final l getContentClipBounds() {
        return this.f;
    }

    public final U0 getContentClipPath() {
        return this.c;
    }

    public final float getNoiseFactor() {
        return this.h;
    }

    public final U0 getPath() {
        return this.b;
    }

    public final boolean getPathsDirty() {
        return this.l;
    }

    public final boolean getRenderEffectDirty() {
        return this.k;
    }

    public final RenderNode getRenderNode() {
        return this.d;
    }

    public final boolean getRenderNodeDirty() {
        return this.m;
    }

    public final w1 getShape() {
        return this.j;
    }

    public final long getTint-0d7_KjU() {
        return this.i;
    }

    public final void setBlurRadiusPx(float f) {
        this.g = f;
    }

    public final void setBounds(l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "<set-?>");
        this.e = l0;
    }

    public final void setContentClipBounds(l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "<set-?>");
        this.f = l0;
    }

    public final void setNoiseFactor(float f) {
        this.h = f;
    }

    public final void setPathsDirty(boolean z) {
        this.l = z;
    }

    public final void setRenderEffectDirty(boolean z) {
        this.k = z;
    }

    public final void setRenderNodeDirty(boolean z) {
        this.m = z;
    }

    public final void setShape(w1 w10) {
        kotlin.jvm.internal.A.checkNotNullParameter(w10, "<set-?>");
        this.j = w10;
    }

    public final void setTint-8_81llA(long v) {
        this.i = v;
    }
}

