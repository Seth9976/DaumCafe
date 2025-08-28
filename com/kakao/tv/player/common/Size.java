package com.kakao.tv.player.common;

import B.e;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0007\"\u0004\b\u000B\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/common/Size;", "", "width", "", "height", "(II)V", "getHeight", "()I", "setHeight", "(I)V", "getWidth", "setWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Size {
    private int height;
    private int width;

    public Size() {
        this(0, 0, 3, null);
    }

    public Size(int v, int v1) {
        super();
        this.width = v;
        this.height = v1;
    }

    public Size(int v, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final Size copy(int v, int v1) {
        return new Size(v, v1);
    }

    public static Size copy$default(Size size0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = size0.width;
        }
        if((v2 & 2) != 0) {
            v1 = size0.height;
        }
        return size0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Size && this.width == ((Size)object0).width && this.height == ((Size)object0).height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        return this.height + this.width * 0x1F;
    }

    public final void setHeight(int v) {
        this.height = v;
    }

    public final void setWidth(int v) {
        this.width = v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Size(width=");
        stringBuilder0.append(this.width);
        stringBuilder0.append(", height=");
        return e.l(this.height, ")", stringBuilder0);
    }
}

