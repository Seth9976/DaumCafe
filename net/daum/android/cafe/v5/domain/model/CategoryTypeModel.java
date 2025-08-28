package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "Certified", "Unknown", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CategoryTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final CategoryTypeModel[] $VALUES;
    public static final enum CategoryTypeModel Certified;
    public static final enum CategoryTypeModel Unknown;

    private static final CategoryTypeModel[] $values() [...] // Inlined contents

    static {
        CategoryTypeModel.Certified = new CategoryTypeModel("Certified", 0);
        CategoryTypeModel.Unknown = new CategoryTypeModel("Unknown", 1);
        CategoryTypeModel[] arr_categoryTypeModel = {CategoryTypeModel.Certified, CategoryTypeModel.Unknown};
        CategoryTypeModel.$VALUES = arr_categoryTypeModel;
        A.checkNotNullParameter(arr_categoryTypeModel, "entries");
        CategoryTypeModel.$ENTRIES = new EnumEntriesList(arr_categoryTypeModel);
    }

    private CategoryTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CategoryTypeModel.$ENTRIES;
    }

    public static CategoryTypeModel valueOf(String s) {
        return (CategoryTypeModel)Enum.valueOf(CategoryTypeModel.class, s);
    }

    public static CategoryTypeModel[] values() {
        return (CategoryTypeModel[])CategoryTypeModel.$VALUES.clone();
    }
}

