package com.airbnb.lottie.compose;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\b\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000F\u001A\u00020\u000B*\u00020\u000EH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001A\u0010\u0014\u001A\u00020\u00132\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J$\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001D\u001A\u00020\u001CHÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\u0017R\u0017\u0010\u0005\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001A\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"Lcom/airbnb/lottie/compose/LottieAnimationSizeElement;", "Landroidx/compose/ui/node/r0;", "Lcom/airbnb/lottie/compose/LottieAnimationSizeNode;", "", "width", "height", "<init>", "(II)V", "create", "()Lcom/airbnb/lottie/compose/LottieAnimationSizeNode;", "node", "Lkotlin/L;", "update", "(Lcom/airbnb/lottie/compose/LottieAnimationSizeNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "component2", "copy", "(II)Lcom/airbnb/lottie/compose/LottieAnimationSizeElement;", "", "toString", "()Ljava/lang/String;", "c", "I", "getWidth", "d", "getHeight", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LottieAnimationSizeElement extends r0 {
    public static final int $stable;
    public final int c;
    public final int d;

    public LottieAnimationSizeElement(int v, int v1) {
        super();
        this.c = v;
        this.d = v1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final int component1() {
        return this.c;
    }

    public final int component2() {
        return this.d;
    }

    public final LottieAnimationSizeElement copy(int v, int v1) {
        return new LottieAnimationSizeElement(v, v1);
    }

    public static LottieAnimationSizeElement copy$default(LottieAnimationSizeElement lottieAnimationSizeElement0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = lottieAnimationSizeElement0.c;
        }
        if((v2 & 2) != 0) {
            v1 = lottieAnimationSizeElement0.d;
        }
        return lottieAnimationSizeElement0.copy(v, v1);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    public LottieAnimationSizeNode create() {
        return new LottieAnimationSizeNode(this.c, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LottieAnimationSizeElement)) {
            return false;
        }
        return this.c == ((LottieAnimationSizeElement)object0).c ? this.d == ((LottieAnimationSizeElement)object0).d : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final int getHeight() {
        return this.d;
    }

    public final int getWidth() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.d + this.c * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        A.checkNotNullParameter(n00, "<this>");
        n00.setName("Lottie Size");
        n00.getProperties().set("width", this.c);
        n00.getProperties().set("height", this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LottieAnimationSizeElement(width=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", height=");
        return e.l(this.d, ")", stringBuilder0);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((LottieAnimationSizeNode)v0));
    }

    public void update(LottieAnimationSizeNode lottieAnimationSizeNode0) {
        A.checkNotNullParameter(lottieAnimationSizeNode0, "node");
        lottieAnimationSizeNode0.setWidth(this.c);
        lottieAnimationSizeNode0.setHeight(this.d);
    }
}

