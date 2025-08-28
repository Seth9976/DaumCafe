package com.kakao.kandinsky.sticker.contract;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\'\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0011\u0010\u000B\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\bR\u0011\u0010\r\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "", "groupName", "", "id", "label", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroupName", "()Ljava/lang/String;", "getId", "getLabel", "thumbnailUrl", "getThumbnailUrl", "url", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerItem {
    public static final int $stable;
    private final String groupName;
    private final String id;
    private final String label;
    private final String thumbnailUrl;
    private final String url;

    public StickerItem(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "groupName");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "label");
        super();
        this.groupName = s;
        this.id = s1;
        this.label = s2;
        this.url = "https://t1.daumcdn.net/keditor/emoticon/" + s + "/large/" + s1 + ".png";
        this.thumbnailUrl = "https://t1.daumcdn.net/keditor/emoticon/" + s + "/small/" + s1 + ".png";
    }

    public final String component1() {
        return this.groupName;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.label;
    }

    public final StickerItem copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "groupName");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "label");
        return new StickerItem(s, s1, s2);
    }

    public static StickerItem copy$default(StickerItem stickerItem0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = stickerItem0.groupName;
        }
        if((v & 2) != 0) {
            s1 = stickerItem0.id;
        }
        if((v & 4) != 0) {
            s2 = stickerItem0.label;
        }
        return stickerItem0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof StickerItem)) {
            return false;
        }
        if(!A.areEqual(this.groupName, ((StickerItem)object0).groupName)) {
            return false;
        }
        return A.areEqual(this.id, ((StickerItem)object0).id) ? A.areEqual(this.label, ((StickerItem)object0).label) : false;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.label.hashCode() + j0.e(this.groupName.hashCode() * 0x1F, 0x1F, this.id);
    }

    @Override
    public String toString() {
        return j0.r(a.w("StickerItem(groupName=", this.groupName, ", id=", this.id, ", label="), this.label, ")");
    }
}

