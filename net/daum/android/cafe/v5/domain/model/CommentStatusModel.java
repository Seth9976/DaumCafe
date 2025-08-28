package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentStatusModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final CommentStatusModel[] $VALUES;
    public static final enum CommentStatusModel ADMIN_DELETED;
    public static final enum CommentStatusModel DELETED;
    public static final enum CommentStatusModel NORMAL;
    public static final enum CommentStatusModel TEMPORARY_RESTRICTED;

    private static final CommentStatusModel[] $values() [...] // Inlined contents

    static {
        CommentStatusModel.NORMAL = new CommentStatusModel("NORMAL", 0);
        CommentStatusModel.TEMPORARY_RESTRICTED = new CommentStatusModel("TEMPORARY_RESTRICTED", 1);
        CommentStatusModel.ADMIN_DELETED = new CommentStatusModel("ADMIN_DELETED", 2);
        CommentStatusModel.DELETED = new CommentStatusModel("DELETED", 3);
        CommentStatusModel[] arr_commentStatusModel = {CommentStatusModel.NORMAL, CommentStatusModel.TEMPORARY_RESTRICTED, CommentStatusModel.ADMIN_DELETED, CommentStatusModel.DELETED};
        CommentStatusModel.$VALUES = arr_commentStatusModel;
        A.checkNotNullParameter(arr_commentStatusModel, "entries");
        CommentStatusModel.$ENTRIES = new EnumEntriesList(arr_commentStatusModel);
    }

    private CommentStatusModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CommentStatusModel.$ENTRIES;
    }

    public static CommentStatusModel valueOf(String s) {
        return (CommentStatusModel)Enum.valueOf(CommentStatusModel.class, s);
    }

    public static CommentStatusModel[] values() {
        return (CommentStatusModel[])CommentStatusModel.$VALUES.clone();
    }
}

