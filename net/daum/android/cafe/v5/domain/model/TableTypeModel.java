package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "Public", "Certified", "Personal", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final TableTypeModel[] $VALUES;
    public static final enum TableTypeModel Certified;
    public static final enum TableTypeModel Personal;
    public static final enum TableTypeModel Public;

    private static final TableTypeModel[] $values() [...] // Inlined contents

    static {
        TableTypeModel.Public = new TableTypeModel("Public", 0);
        TableTypeModel.Certified = new TableTypeModel("Certified", 1);
        TableTypeModel.Personal = new TableTypeModel("Personal", 2);
        TableTypeModel[] arr_tableTypeModel = {TableTypeModel.Public, TableTypeModel.Certified, TableTypeModel.Personal};
        TableTypeModel.$VALUES = arr_tableTypeModel;
        A.checkNotNullParameter(arr_tableTypeModel, "entries");
        TableTypeModel.$ENTRIES = new EnumEntriesList(arr_tableTypeModel);
    }

    private TableTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return TableTypeModel.$ENTRIES;
    }

    public static TableTypeModel valueOf(String s) {
        return (TableTypeModel)Enum.valueOf(TableTypeModel.class, s);
    }

    public static TableTypeModel[] values() {
        return (TableTypeModel[])TableTypeModel.$VALUES.clone();
    }
}

