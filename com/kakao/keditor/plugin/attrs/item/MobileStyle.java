package com.kakao.keditor.plugin.attrs.item;

import com.kakao.keditor.plugin.itemspec.EnumList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.T0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001A\u00020\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "", "str", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStr", "()Ljava/lang/String;", "isOriginStyle", "", "Origin", "Content", "Full", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MobileStyle extends Enum {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006J\u000E\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/MobileStyle$Companion;", "Lcom/kakao/keditor/plugin/itemspec/EnumList;", "()V", "byName", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "string", "", "typeSet", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion implements EnumList {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final MobileStyle byName(String s) {
            String s1;
            if(s == null) {
                s1 = null;
            }
            else {
                s1 = s.toLowerCase();
                A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            }
            MobileStyle mobileStyle0 = MobileStyle.Origin;
            String s2 = mobileStyle0.getStr().toLowerCase();
            A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
            if(!A.areEqual(s1, s2)) {
                MobileStyle mobileStyle1 = MobileStyle.Content;
                String s3 = mobileStyle1.getStr().toLowerCase();
                A.checkNotNullExpressionValue(s3, "toLowerCase(...)");
                if(A.areEqual(s1, s3)) {
                    return mobileStyle1;
                }
                String s4 = MobileStyle.Full.getStr().toLowerCase();
                A.checkNotNullExpressionValue(s4, "toLowerCase(...)");
                return A.areEqual(s1, s4) ? MobileStyle.Full : mobileStyle0;
            }
            return mobileStyle0;
        }

        @Override  // com.kakao.keditor.plugin.itemspec.EnumList
        public Set typeSet() {
            return T0.setOf(new String[]{MobileStyle.Origin.getStr(), MobileStyle.Content.getStr(), MobileStyle.Full.getStr()});
        }
    }

    private static final a $ENTRIES;
    private static final MobileStyle[] $VALUES;
    public static final Companion Companion;
    public static final enum MobileStyle Content;
    public static final enum MobileStyle Full;
    public static final enum MobileStyle Origin;
    private final String str;

    private static final MobileStyle[] $values() [...] // Inlined contents

    static {
        MobileStyle.Origin = new MobileStyle("Origin", 0, "widthOrigin");
        MobileStyle.Content = new MobileStyle("Content", 1, "widthContent");
        MobileStyle.Full = new MobileStyle("Full", 2, "widthFull");
        MobileStyle[] arr_mobileStyle = {MobileStyle.Origin, MobileStyle.Content, MobileStyle.Full};
        MobileStyle.$VALUES = arr_mobileStyle;
        A.checkNotNullParameter(arr_mobileStyle, "entries");
        MobileStyle.$ENTRIES = new EnumEntriesList(arr_mobileStyle);
        MobileStyle.Companion = new Companion(null);
    }

    private MobileStyle(String s, int v, String s1) {
        super(s, v);
        this.str = s1;
    }

    public static a getEntries() {
        return MobileStyle.$ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public final boolean isOriginStyle() {
        return this == MobileStyle.Origin;
    }

    public static MobileStyle valueOf(String s) {
        return (MobileStyle)Enum.valueOf(MobileStyle.class, s);
    }

    public static MobileStyle[] values() {
        return (MobileStyle[])MobileStyle.$VALUES.clone();
    }
}

