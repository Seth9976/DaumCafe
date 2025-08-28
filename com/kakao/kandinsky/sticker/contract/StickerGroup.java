package com.kakao.kandinsky.sticker.contract;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\bHÆ\u0003J1\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0003\u0010\u0004\u001A\u00020\u00052\b\b\u0003\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "", "name", "", "menuIcon", "", "menuIconOn", "sizeType", "Lcom/kakao/kandinsky/sticker/contract/StickerSizeType;", "(Ljava/lang/String;IILcom/kakao/kandinsky/sticker/contract/StickerSizeType;)V", "getMenuIcon", "()I", "getMenuIconOn", "getName", "()Ljava/lang/String;", "getSizeType", "()Lcom/kakao/kandinsky/sticker/contract/StickerSizeType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerGroup {
    public static final int $stable;
    private final int menuIcon;
    private final int menuIconOn;
    private final String name;
    private final StickerSizeType sizeType;

    public StickerGroup(String s, int v, int v1, StickerSizeType stickerSizeType0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(stickerSizeType0, "sizeType");
        super();
        this.name = s;
        this.menuIcon = v;
        this.menuIconOn = v1;
        this.sizeType = stickerSizeType0;
    }

    public StickerGroup(String s, int v, int v1, StickerSizeType stickerSizeType0, int v2, s s1) {
        if((v2 & 8) != 0) {
            stickerSizeType0 = StickerSizeType.Large;
        }
        this(s, v, v1, stickerSizeType0);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.menuIcon;
    }

    public final int component3() {
        return this.menuIconOn;
    }

    public final StickerSizeType component4() {
        return this.sizeType;
    }

    public final StickerGroup copy(String s, int v, int v1, StickerSizeType stickerSizeType0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(stickerSizeType0, "sizeType");
        return new StickerGroup(s, v, v1, stickerSizeType0);
    }

    public static StickerGroup copy$default(StickerGroup stickerGroup0, String s, int v, int v1, StickerSizeType stickerSizeType0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = stickerGroup0.name;
        }
        if((v2 & 2) != 0) {
            v = stickerGroup0.menuIcon;
        }
        if((v2 & 4) != 0) {
            v1 = stickerGroup0.menuIconOn;
        }
        if((v2 & 8) != 0) {
            stickerSizeType0 = stickerGroup0.sizeType;
        }
        return stickerGroup0.copy(s, v, v1, stickerSizeType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof StickerGroup)) {
            return false;
        }
        if(!A.areEqual(this.name, ((StickerGroup)object0).name)) {
            return false;
        }
        if(this.menuIcon != ((StickerGroup)object0).menuIcon) {
            return false;
        }
        return this.menuIconOn == ((StickerGroup)object0).menuIconOn ? this.sizeType == ((StickerGroup)object0).sizeType : false;
    }

    public final int getMenuIcon() {
        return this.menuIcon;
    }

    public final int getMenuIconOn() {
        return this.menuIconOn;
    }

    public final String getName() {
        return this.name;
    }

    public final StickerSizeType getSizeType() {
        return this.sizeType;
    }

    @Override
    public int hashCode() {
        return this.sizeType.hashCode() + j0.c(this.menuIconOn, j0.c(this.menuIcon, this.name.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.v("StickerGroup(name=", this.menuIcon, this.name, ", menuIcon=", ", menuIconOn=");
        stringBuilder0.append(this.menuIconOn);
        stringBuilder0.append(", sizeType=");
        stringBuilder0.append(this.sizeType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

