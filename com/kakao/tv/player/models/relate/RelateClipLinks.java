package com.kakao.tv.player.models.relate;

import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0006HÆ\u0003J%\u0010\r\u001A\u00020\u00002\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u00062\b\u0010\u000F\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\bR\u0019\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/player/models/relate/RelateClipLinks;", "", "list", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "isHasMore", "", "(Ljava/util/List;Z)V", "()Z", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class RelateClipLinks {
    private final boolean isHasMore;
    private final List list;

    public RelateClipLinks() {
        this(null, false, 3, null);
    }

    public RelateClipLinks(List list0, boolean z) {
        super();
        this.list = list0;
        this.isHasMore = z;
    }

    public RelateClipLinks(List list0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        this(list0, z);
    }

    public final List component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.isHasMore;
    }

    public final RelateClipLinks copy(List list0, boolean z) {
        return new RelateClipLinks(list0, z);
    }

    public static RelateClipLinks copy$default(RelateClipLinks relateClipLinks0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = relateClipLinks0.list;
        }
        if((v & 2) != 0) {
            z = relateClipLinks0.isHasMore;
        }
        return relateClipLinks0.copy(list0, z);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof RelateClipLinks && A.areEqual(this.list, ((RelateClipLinks)object0).list) && this.isHasMore == ((RelateClipLinks)object0).isHasMore;
    }

    public final List getList() {
        return this.list;
    }

    @Override
    public int hashCode() {
        int v = this.list == null ? 0 : this.list.hashCode();
        int v1 = this.isHasMore;
        if(v1) {
            v1 = 1;
        }
        return v * 0x1F + v1;
    }

    public final boolean isHasMore() {
        return this.isHasMore;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RelateClipLinks(list=");
        stringBuilder0.append(this.list);
        stringBuilder0.append(", isHasMore=");
        return z.l(stringBuilder0, this.isHasMore, ")");
    }
}

