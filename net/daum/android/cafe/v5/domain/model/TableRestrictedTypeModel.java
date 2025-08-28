package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableRestrictedTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final TableRestrictedTypeModel[] $VALUES;
    public static final enum TableRestrictedTypeModel ADMIN_DELETED;
    public static final enum TableRestrictedTypeModel DELETED;
    public static final enum TableRestrictedTypeModel NORMAL;
    public static final enum TableRestrictedTypeModel TEMPORARY_RESTRICTED;

    private static final TableRestrictedTypeModel[] $values() [...] // Inlined contents

    static {
        TableRestrictedTypeModel.NORMAL = new TableRestrictedTypeModel("NORMAL", 0);
        TableRestrictedTypeModel.TEMPORARY_RESTRICTED = new TableRestrictedTypeModel("TEMPORARY_RESTRICTED", 1);
        TableRestrictedTypeModel.ADMIN_DELETED = new TableRestrictedTypeModel("ADMIN_DELETED", 2);
        TableRestrictedTypeModel.DELETED = new TableRestrictedTypeModel("DELETED", 3);
        TableRestrictedTypeModel[] arr_tableRestrictedTypeModel = {TableRestrictedTypeModel.NORMAL, TableRestrictedTypeModel.TEMPORARY_RESTRICTED, TableRestrictedTypeModel.ADMIN_DELETED, TableRestrictedTypeModel.DELETED};
        TableRestrictedTypeModel.$VALUES = arr_tableRestrictedTypeModel;
        A.checkNotNullParameter(arr_tableRestrictedTypeModel, "entries");
        TableRestrictedTypeModel.$ENTRIES = new EnumEntriesList(arr_tableRestrictedTypeModel);
    }

    private TableRestrictedTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return TableRestrictedTypeModel.$ENTRIES;
    }

    public static TableRestrictedTypeModel valueOf(String s) {
        return (TableRestrictedTypeModel)Enum.valueOf(TableRestrictedTypeModel.class, s);
    }

    public static TableRestrictedTypeModel[] values() {
        return (TableRestrictedTypeModel[])TableRestrictedTypeModel.$VALUES.clone();
    }
}

