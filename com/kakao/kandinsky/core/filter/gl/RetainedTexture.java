package com.kakao.kandinsky.core.filter.gl;

import com.kakao.kandinsky.core.filter.core.Texture;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0082\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001A\u00028\u0000\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00020\u0005HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000E\u001A\u00020\u0005¢\u0006\u0004\b\u000E\u0010\nJ\r\u0010\u000F\u001A\u00020\u0005¢\u0006\u0004\b\u000F\u0010\nJ\u0010\u0010\u0010\u001A\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0012\u001A\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001A\u00028\u00002\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u001A\u0010\u001A\u001A\u00020\u00192\b\u0010\u0018\u001A\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0004\u001A\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001C\u001A\u0004\b\u001D\u0010\u0011R\u0016\u0010\u0006\u001A\u00020\u00058\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0006\u0010\u001E¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/RetainedTexture;", "Lcom/kakao/kandinsky/core/filter/core/Texture;", "T", "", "texture", "", "count", "<init>", "(Lcom/kakao/kandinsky/core/filter/core/Texture;I)V", "component2", "()I", "Lkotlin/L;", "init", "()V", "inc", "dec", "component1", "()Lcom/kakao/kandinsky/core/filter/core/Texture;", "copy", "(Lcom/kakao/kandinsky/core/filter/core/Texture;I)Lcom/kakao/kandinsky/core/filter/gl/RetainedTexture;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/filter/core/Texture;", "getTexture", "I", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class RetainedTexture {
    private int count;
    private final Texture texture;

    public RetainedTexture(Texture texture0, int v) {
        A.checkNotNullParameter(texture0, "texture");
        super();
        this.texture = texture0;
        this.count = v;
    }

    public RetainedTexture(Texture texture0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = 1;
        }
        this(texture0, v);
    }

    public final Texture component1() {
        return this.texture;
    }

    private final int component2() {
        return this.count;
    }

    public final RetainedTexture copy(Texture texture0, int v) {
        A.checkNotNullParameter(texture0, "texture");
        return new RetainedTexture(texture0, v);
    }

    public static RetainedTexture copy$default(RetainedTexture retainedTexture0, Texture texture0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            texture0 = retainedTexture0.texture;
        }
        if((v1 & 2) != 0) {
            v = retainedTexture0.count;
        }
        return retainedTexture0.copy(texture0, v);
    }

    public final int dec() {
        int v = this.count - 1;
        this.count = v;
        return v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RetainedTexture)) {
            return false;
        }
        return A.areEqual(this.texture, ((RetainedTexture)object0).texture) ? this.count == ((RetainedTexture)object0).count : false;
    }

    public final Texture getTexture() {
        return this.texture;
    }

    @Override
    public int hashCode() {
        return this.count + this.texture.hashCode() * 0x1F;
    }

    public final int inc() {
        int v = this.count + 1;
        this.count = v;
        return v;
    }

    public final void init() {
        this.count = 1;
    }

    @Override
    public String toString() {
        return "RetainedTexture(texture=" + this.texture + ", count=" + this.count + ")";
    }
}

