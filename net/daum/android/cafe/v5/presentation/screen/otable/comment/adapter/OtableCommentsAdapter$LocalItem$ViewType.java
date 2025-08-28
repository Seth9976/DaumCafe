package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/adapter/OtableCommentsAdapter$LocalItem$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "Comment", "Loading", "OverCountLabel", "Blind", "BlindWithAction", "ReadUpToHere", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentsAdapter.LocalItem.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final OtableCommentsAdapter.LocalItem.ViewType[] $VALUES;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType Blind;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType BlindWithAction;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType Comment;
    public static final v Companion;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType Loading;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType OverCountLabel;
    public static final enum OtableCommentsAdapter.LocalItem.ViewType ReadUpToHere;

    private static final OtableCommentsAdapter.LocalItem.ViewType[] $values() [...] // Inlined contents

    static {
        OtableCommentsAdapter.LocalItem.ViewType.Comment = new OtableCommentsAdapter.LocalItem.ViewType("Comment", 0);
        OtableCommentsAdapter.LocalItem.ViewType.Loading = new OtableCommentsAdapter.LocalItem.ViewType("Loading", 1);
        OtableCommentsAdapter.LocalItem.ViewType.OverCountLabel = new OtableCommentsAdapter.LocalItem.ViewType("OverCountLabel", 2);
        OtableCommentsAdapter.LocalItem.ViewType.Blind = new OtableCommentsAdapter.LocalItem.ViewType("Blind", 3);
        OtableCommentsAdapter.LocalItem.ViewType.BlindWithAction = new OtableCommentsAdapter.LocalItem.ViewType("BlindWithAction", 4);
        OtableCommentsAdapter.LocalItem.ViewType.ReadUpToHere = new OtableCommentsAdapter.LocalItem.ViewType("ReadUpToHere", 5);
        OtableCommentsAdapter.LocalItem.ViewType[] arr_otableCommentsAdapter$LocalItem$ViewType = {OtableCommentsAdapter.LocalItem.ViewType.Comment, OtableCommentsAdapter.LocalItem.ViewType.Loading, OtableCommentsAdapter.LocalItem.ViewType.OverCountLabel, OtableCommentsAdapter.LocalItem.ViewType.Blind, OtableCommentsAdapter.LocalItem.ViewType.BlindWithAction, OtableCommentsAdapter.LocalItem.ViewType.ReadUpToHere};
        OtableCommentsAdapter.LocalItem.ViewType.$VALUES = arr_otableCommentsAdapter$LocalItem$ViewType;
        A.checkNotNullParameter(arr_otableCommentsAdapter$LocalItem$ViewType, "entries");
        OtableCommentsAdapter.LocalItem.ViewType.$ENTRIES = new EnumEntriesList(arr_otableCommentsAdapter$LocalItem$ViewType);
        OtableCommentsAdapter.LocalItem.ViewType.Companion = new v(null);
    }

    private OtableCommentsAdapter.LocalItem.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OtableCommentsAdapter.LocalItem.ViewType.$ENTRIES;
    }

    public static OtableCommentsAdapter.LocalItem.ViewType valueOf(String s) {
        return (OtableCommentsAdapter.LocalItem.ViewType)Enum.valueOf(OtableCommentsAdapter.LocalItem.ViewType.class, s);
    }

    public static OtableCommentsAdapter.LocalItem.ViewType[] values() {
        return (OtableCommentsAdapter.LocalItem.ViewType[])OtableCommentsAdapter.LocalItem.ViewType.$VALUES.clone();
    }
}

