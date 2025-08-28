package net.daum.android.cafe.v5.domain.model.home;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "Cafe", "Table", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final HomeCategoryTypeModel[] $VALUES;
    public static final enum HomeCategoryTypeModel Cafe;
    public static final enum HomeCategoryTypeModel Table;

    private static final HomeCategoryTypeModel[] $values() [...] // Inlined contents

    static {
        HomeCategoryTypeModel.Cafe = new HomeCategoryTypeModel("Cafe", 0);
        HomeCategoryTypeModel.Table = new HomeCategoryTypeModel("Table", 1);
        HomeCategoryTypeModel[] arr_homeCategoryTypeModel = {HomeCategoryTypeModel.Cafe, HomeCategoryTypeModel.Table};
        HomeCategoryTypeModel.$VALUES = arr_homeCategoryTypeModel;
        A.checkNotNullParameter(arr_homeCategoryTypeModel, "entries");
        HomeCategoryTypeModel.$ENTRIES = new EnumEntriesList(arr_homeCategoryTypeModel);
    }

    private HomeCategoryTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return HomeCategoryTypeModel.$ENTRIES;
    }

    public static HomeCategoryTypeModel valueOf(String s) {
        return (HomeCategoryTypeModel)Enum.valueOf(HomeCategoryTypeModel.class, s);
    }

    public static HomeCategoryTypeModel[] values() {
        return (HomeCategoryTypeModel[])HomeCategoryTypeModel.$VALUES.clone();
    }
}

