package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.base.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "ORIGIN", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostImageSizeConfigModel extends Enum implements a, b {
    private static final kotlin.enums.a $ENTRIES;
    private static final PostImageSizeConfigModel[] $VALUES;
    public static final enum PostImageSizeConfigModel ORIGIN;
    public static final enum PostImageSizeConfigModel STANDARD;

    private static final PostImageSizeConfigModel[] $values() [...] // Inlined contents

    static {
        PostImageSizeConfigModel.STANDARD = new PostImageSizeConfigModel("STANDARD", 0);
        PostImageSizeConfigModel.ORIGIN = new PostImageSizeConfigModel("ORIGIN", 1);
        PostImageSizeConfigModel[] arr_postImageSizeConfigModel = {PostImageSizeConfigModel.STANDARD, PostImageSizeConfigModel.ORIGIN};
        PostImageSizeConfigModel.$VALUES = arr_postImageSizeConfigModel;
        A.checkNotNullParameter(arr_postImageSizeConfigModel, "entries");
        PostImageSizeConfigModel.$ENTRIES = new EnumEntriesList(arr_postImageSizeConfigModel);
    }

    private PostImageSizeConfigModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return PostImageSizeConfigModel.$ENTRIES;
    }

    public static PostImageSizeConfigModel valueOf(String s) {
        return (PostImageSizeConfigModel)Enum.valueOf(PostImageSizeConfigModel.class, s);
    }

    public static PostImageSizeConfigModel[] values() {
        return (PostImageSizeConfigModel[])PostImageSizeConfigModel.$VALUES.clone();
    }
}

