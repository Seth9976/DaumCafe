package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileTabType;", "", "<init>", "(Ljava/lang/String;I)V", "Post", "Comment", "Block", "Created", "Joined", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileTabType extends Enum {
    private static final a $ENTRIES;
    private static final OcafeProfileTabType[] $VALUES;
    public static final enum OcafeProfileTabType Block;
    public static final enum OcafeProfileTabType Comment;
    public static final enum OcafeProfileTabType Created;
    public static final enum OcafeProfileTabType Joined;
    public static final enum OcafeProfileTabType Post;

    private static final OcafeProfileTabType[] $values() [...] // Inlined contents

    static {
        OcafeProfileTabType.Post = new OcafeProfileTabType("Post", 0);
        OcafeProfileTabType.Comment = new OcafeProfileTabType("Comment", 1);
        OcafeProfileTabType.Block = new OcafeProfileTabType("Block", 2);
        OcafeProfileTabType.Created = new OcafeProfileTabType("Created", 3);
        OcafeProfileTabType.Joined = new OcafeProfileTabType("Joined", 4);
        OcafeProfileTabType[] arr_ocafeProfileTabType = {OcafeProfileTabType.Post, OcafeProfileTabType.Comment, OcafeProfileTabType.Block, OcafeProfileTabType.Created, OcafeProfileTabType.Joined};
        OcafeProfileTabType.$VALUES = arr_ocafeProfileTabType;
        A.checkNotNullParameter(arr_ocafeProfileTabType, "entries");
        OcafeProfileTabType.$ENTRIES = new EnumEntriesList(arr_ocafeProfileTabType);
    }

    private OcafeProfileTabType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OcafeProfileTabType.$ENTRIES;
    }

    public static OcafeProfileTabType valueOf(String s) {
        return (OcafeProfileTabType)Enum.valueOf(OcafeProfileTabType.class, s);
    }

    public static OcafeProfileTabType[] values() {
        return (OcafeProfileTabType[])OcafeProfileTabType.$VALUES.clone();
    }
}

