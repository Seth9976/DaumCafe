package com.kakao.kandinsky.sticker.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerSizeType;", "", "(Ljava/lang/String;I)V", "Small", "Large", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerSizeType extends Enum {
    private static final a $ENTRIES;
    private static final StickerSizeType[] $VALUES;
    public static final enum StickerSizeType Large;
    public static final enum StickerSizeType Small;

    private static final StickerSizeType[] $values() [...] // Inlined contents

    static {
        StickerSizeType.Small = new StickerSizeType("Small", 0);
        StickerSizeType.Large = new StickerSizeType("Large", 1);
        StickerSizeType[] arr_stickerSizeType = {StickerSizeType.Small, StickerSizeType.Large};
        StickerSizeType.$VALUES = arr_stickerSizeType;
        A.checkNotNullParameter(arr_stickerSizeType, "entries");
        StickerSizeType.$ENTRIES = new EnumEntriesList(arr_stickerSizeType);
    }

    private StickerSizeType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return StickerSizeType.$ENTRIES;
    }

    public static StickerSizeType valueOf(String s) {
        return (StickerSizeType)Enum.valueOf(StickerSizeType.class, s);
    }

    public static StickerSizeType[] values() {
        return (StickerSizeType[])StickerSizeType.$VALUES.clone();
    }
}

