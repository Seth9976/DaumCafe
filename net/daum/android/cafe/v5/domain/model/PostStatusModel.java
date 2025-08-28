package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostStatusModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final PostStatusModel[] $VALUES;
    public static final enum PostStatusModel ADMIN_DELETED;
    public static final enum PostStatusModel DELETED;
    public static final enum PostStatusModel NORMAL;
    public static final enum PostStatusModel TEMPORARY_RESTRICTED;

    private static final PostStatusModel[] $values() [...] // Inlined contents

    static {
        PostStatusModel.NORMAL = new PostStatusModel("NORMAL", 0);
        PostStatusModel.TEMPORARY_RESTRICTED = new PostStatusModel("TEMPORARY_RESTRICTED", 1);
        PostStatusModel.ADMIN_DELETED = new PostStatusModel("ADMIN_DELETED", 2);
        PostStatusModel.DELETED = new PostStatusModel("DELETED", 3);
        PostStatusModel[] arr_postStatusModel = {PostStatusModel.NORMAL, PostStatusModel.TEMPORARY_RESTRICTED, PostStatusModel.ADMIN_DELETED, PostStatusModel.DELETED};
        PostStatusModel.$VALUES = arr_postStatusModel;
        A.checkNotNullParameter(arr_postStatusModel, "entries");
        PostStatusModel.$ENTRIES = new EnumEntriesList(arr_postStatusModel);
    }

    private PostStatusModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return PostStatusModel.$ENTRIES;
    }

    public static PostStatusModel valueOf(String s) {
        return (PostStatusModel)Enum.valueOf(PostStatusModel.class, s);
    }

    public static PostStatusModel[] values() {
        return (PostStatusModel[])PostStatusModel.$VALUES.clone();
    }
}

