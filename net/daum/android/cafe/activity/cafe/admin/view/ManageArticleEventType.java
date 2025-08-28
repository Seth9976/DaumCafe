package net.daum.android.cafe.activity.cafe.admin.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/admin/view/ManageArticleEventType;", "", "<init>", "(Ljava/lang/String;I)V", "RemoveSpamArticleByManageView", "UpdateArticleByManageView", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ManageArticleEventType extends Enum {
    private static final a $ENTRIES;
    private static final ManageArticleEventType[] $VALUES;
    public static final enum ManageArticleEventType RemoveSpamArticleByManageView;
    public static final enum ManageArticleEventType UpdateArticleByManageView;

    private static final ManageArticleEventType[] $values() [...] // Inlined contents

    static {
        ManageArticleEventType.RemoveSpamArticleByManageView = new ManageArticleEventType("RemoveSpamArticleByManageView", 0);
        ManageArticleEventType.UpdateArticleByManageView = new ManageArticleEventType("UpdateArticleByManageView", 1);
        ManageArticleEventType[] arr_manageArticleEventType = {ManageArticleEventType.RemoveSpamArticleByManageView, ManageArticleEventType.UpdateArticleByManageView};
        ManageArticleEventType.$VALUES = arr_manageArticleEventType;
        A.checkNotNullParameter(arr_manageArticleEventType, "entries");
        ManageArticleEventType.$ENTRIES = new EnumEntriesList(arr_manageArticleEventType);
    }

    private ManageArticleEventType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ManageArticleEventType.$ENTRIES;
    }

    public static ManageArticleEventType valueOf(String s) {
        return (ManageArticleEventType)Enum.valueOf(ManageArticleEventType.class, s);
    }

    public static ManageArticleEventType[] values() {
        return (ManageArticleEventType[])ManageArticleEventType.$VALUES.clone();
    }
}

