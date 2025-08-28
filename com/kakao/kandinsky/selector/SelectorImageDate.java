package com.kakao.kandinsky.selector;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000F\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00072\b\u0010\u0013\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/selector/SelectorImageDate;", "", "index", "", "uri", "", "isEdited", "", "(ILjava/lang/String;Z)V", "getIndex", "()I", "()Z", "getUri", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "selector_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SelectorImageDate {
    public static final int $stable;
    private final int index;
    private final boolean isEdited;
    private final String uri;

    public SelectorImageDate(int v, String s, boolean z) {
        A.checkNotNullParameter(s, "uri");
        super();
        this.index = v;
        this.uri = s;
        this.isEdited = z;
    }

    public SelectorImageDate(int v, String s, boolean z, int v1, s s1) {
        if((v1 & 4) != 0) {
            z = false;
        }
        this(v, s, z);
    }

    public final int component1() {
        return this.index;
    }

    public final String component2() {
        return this.uri;
    }

    public final boolean component3() {
        return this.isEdited;
    }

    public final SelectorImageDate copy(int v, String s, boolean z) {
        A.checkNotNullParameter(s, "uri");
        return new SelectorImageDate(v, s, z);
    }

    public static SelectorImageDate copy$default(SelectorImageDate selectorImageDate0, int v, String s, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = selectorImageDate0.index;
        }
        if((v1 & 2) != 0) {
            s = selectorImageDate0.uri;
        }
        if((v1 & 4) != 0) {
            z = selectorImageDate0.isEdited;
        }
        return selectorImageDate0.copy(v, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SelectorImageDate)) {
            return false;
        }
        if(this.index != ((SelectorImageDate)object0).index) {
            return false;
        }
        return A.areEqual(this.uri, ((SelectorImageDate)object0).uri) ? this.isEdited == ((SelectorImageDate)object0).isEdited : false;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getUri() {
        return this.uri;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isEdited) + j0.e(this.index * 0x1F, 0x1F, this.uri);
    }

    public final boolean isEdited() {
        return this.isEdited;
    }

    @Override
    public String toString() {
        return z.l(e.w("SelectorImageDate(index=", this.index, ", uri=", this.uri, ", isEdited="), this.isEdited, ")");
    }
}

