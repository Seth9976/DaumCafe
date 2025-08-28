package com.kakao.emoticon.net.response;

import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\r"}, d2 = {"Lcom/kakao/emoticon/net/response/ItemSubType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "EMOTICON", "SOUND_EMOTICON", "STICKER", "ANIMATED_STICKER", "SOUND_STICKER", "Companion", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class ItemSubType extends Enum {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/emoticon/net/response/ItemSubType$Companion;", "", "", "code", "Lcom/kakao/emoticon/net/response/ItemSubType;", "valueOfInt", "(I)Lcom/kakao/emoticon/net/response/ItemSubType;", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion(s s0) {
            super();
        }

        public final ItemSubType valueOfInt(int v) {
            ItemSubType[] arr_itemSubType = ItemSubType.values();
            for(int v1 = 0; v1 < arr_itemSubType.length; ++v1) {
                ItemSubType itemSubType0 = arr_itemSubType[v1];
                if(itemSubType0.getType() == v) {
                    return itemSubType0;
                }
            }
            return null;
        }
    }

    private static final ItemSubType[] $VALUES;
    @c("4")
    public static final enum ItemSubType ANIMATED_STICKER;
    public static final Companion Companion;
    @c("1")
    public static final enum ItemSubType EMOTICON;
    @c("2")
    public static final enum ItemSubType SOUND_EMOTICON;
    @c("5")
    public static final enum ItemSubType SOUND_STICKER;
    @c("3")
    public static final enum ItemSubType STICKER;
    private final int type;

    static {
        ItemSubType.EMOTICON = new ItemSubType("EMOTICON", 0, 1);
        ItemSubType.SOUND_EMOTICON = new ItemSubType("SOUND_EMOTICON", 1, 2);
        ItemSubType.STICKER = new ItemSubType("STICKER", 2, 3);
        ItemSubType.ANIMATED_STICKER = new ItemSubType("ANIMATED_STICKER", 3, 4);
        ItemSubType.SOUND_STICKER = new ItemSubType("SOUND_STICKER", 4, 5);
        ItemSubType.$VALUES = new ItemSubType[]{ItemSubType.EMOTICON, ItemSubType.SOUND_EMOTICON, ItemSubType.STICKER, ItemSubType.ANIMATED_STICKER, ItemSubType.SOUND_STICKER};
        ItemSubType.Companion = new Companion(null);
    }

    private ItemSubType(String s, int v, int v1) {
        super(s, v);
        this.type = v1;
    }

    public final int getType() {
        return this.type;
    }

    public static ItemSubType valueOf(String s) {
        return (ItemSubType)Enum.valueOf(ItemSubType.class, s);
    }

    public static ItemSubType[] values() {
        return (ItemSubType[])ItemSubType.$VALUES.clone();
    }
}

