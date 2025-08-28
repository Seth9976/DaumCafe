package com.kakao.kandinsky.decoration;

import B.e;
import O.i;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\u0006\u0010\b\u001A\u00020\u0002\u00A2\u0006\u0004\b\t\u0010\nJ\u0016\u0010\r\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u000FJ\u0016\u0010\u0012\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0011\u0010\fJ\u0016\u0010\u0014\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0013\u0010\fJE\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00022\b\b\u0002\u0010\b\u001A\u00020\u0002H\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001A\u00020\u0018H\u00D6\u0001\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BH\u00D6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010 \u001A\u00020\u001F2\b\u0010\u001E\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b \u0010!R\u001D\u0010\u0003\u001A\u00020\u00028\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010\fR\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010$\u001A\u0004\b%\u0010\u000FR\u0017\u0010\u0006\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010$\u001A\u0004\b&\u0010\u000FR\u001D\u0010\u0007\u001A\u00020\u00028\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0007\u0010\"\u001A\u0004\b\'\u0010\fR\u001D\u0010\b\u001A\u00020\u00028\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\b\u0010\"\u001A\u0004\b(\u0010\f\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006)"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationRect;", "", "LO/i;", "transition", "", "scale", "rotate", "flip", "controlVector", "<init>", "(JFFJJLkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "component2", "()F", "component3", "component4-F1C5BW0", "component4", "component5-F1C5BW0", "component5", "copy-8G7X_Rc", "(JFFJJ)Lcom/kakao/kandinsky/decoration/DecorationRect;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTransition-F1C5BW0", "F", "getScale", "getRotate", "getFlip-F1C5BW0", "getControlVector-F1C5BW0", "decoration_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DecorationRect {
    public static final int $stable;
    private final long controlVector;
    private final long flip;
    private final float rotate;
    private final float scale;
    private final long transition;

    private DecorationRect(long v, float f, float f1, long v1, long v2) {
        super();
        this.transition = v;
        this.scale = f;
        this.rotate = f1;
        this.flip = v1;
        this.controlVector = v2;
    }

    public DecorationRect(long v, float f, float f1, long v1, long v2, s s0) {
        this(v, f, f1, v1, v2);
    }

    public final long component1-F1C5BW0() {
        return this.transition;
    }

    public final float component2() {
        return this.scale;
    }

    public final float component3() {
        return this.rotate;
    }

    public final long component4-F1C5BW0() {
        return this.flip;
    }

    public final long component5-F1C5BW0() {
        return this.controlVector;
    }

    public final DecorationRect copy-8G7X_Rc(long v, float f, float f1, long v1, long v2) {
        return new DecorationRect(v, f, f1, v1, v2, null);
    }

    public static DecorationRect copy-8G7X_Rc$default(DecorationRect decorationRect0, long v, float f, float f1, long v1, long v2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : decorationRect0.transition;
        float f2 = (v3 & 2) == 0 ? f : decorationRect0.scale;
        float f3 = (v3 & 4) == 0 ? f1 : decorationRect0.rotate;
        long v5 = (v3 & 8) == 0 ? v1 : decorationRect0.flip;
        return (v3 & 16) == 0 ? decorationRect0.copy-8G7X_Rc(v4, f2, f3, v5, v2) : decorationRect0.copy-8G7X_Rc(v4, f2, f3, v5, decorationRect0.controlVector);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof DecorationRect)) {
            return false;
        }
        if(!i.equals-impl0(this.transition, ((DecorationRect)object0).transition)) {
            return false;
        }
        if(Float.compare(this.scale, ((DecorationRect)object0).scale) != 0) {
            return false;
        }
        if(Float.compare(this.rotate, ((DecorationRect)object0).rotate) != 0) {
            return false;
        }
        return i.equals-impl0(this.flip, ((DecorationRect)object0).flip) ? i.equals-impl0(this.controlVector, ((DecorationRect)object0).controlVector) : false;
    }

    public final long getControlVector-F1C5BW0() {
        return this.controlVector;
    }

    public final long getFlip-F1C5BW0() {
        return this.flip;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final long getTransition-F1C5BW0() {
        return this.transition;
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.controlVector) + (i.hashCode-impl(this.flip) + e.a(this.rotate, e.a(this.scale, i.hashCode-impl(this.transition) * 0x1F, 0x1F), 0x1F)) * 0x1F;
    }

    @Override
    public String toString() {
        String s = i.toString-impl(this.transition);
        String s1 = i.toString-impl(this.flip);
        String s2 = i.toString-impl(this.controlVector);
        StringBuilder stringBuilder0 = new StringBuilder("DecorationRect(transition=");
        stringBuilder0.append(s);
        stringBuilder0.append(", scale=");
        stringBuilder0.append(this.scale);
        stringBuilder0.append(", rotate=");
        stringBuilder0.append(this.rotate);
        stringBuilder0.append(", flip=");
        stringBuilder0.append(s1);
        stringBuilder0.append(", controlVector=");
        return j0.r(stringBuilder0, s2, ")");
    }
}

