package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "BLACK", "EXCEPT_EXPOSURE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableBlackTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final OtableBlackTypeModel[] $VALUES;
    public static final enum OtableBlackTypeModel BLACK;
    public static final enum OtableBlackTypeModel EXCEPT_EXPOSURE;
    public static final enum OtableBlackTypeModel NORMAL;

    private static final OtableBlackTypeModel[] $values() [...] // Inlined contents

    static {
        OtableBlackTypeModel.NORMAL = new OtableBlackTypeModel("NORMAL", 0);
        OtableBlackTypeModel.BLACK = new OtableBlackTypeModel("BLACK", 1);
        OtableBlackTypeModel.EXCEPT_EXPOSURE = new OtableBlackTypeModel("EXCEPT_EXPOSURE", 2);
        OtableBlackTypeModel[] arr_otableBlackTypeModel = {OtableBlackTypeModel.NORMAL, OtableBlackTypeModel.BLACK, OtableBlackTypeModel.EXCEPT_EXPOSURE};
        OtableBlackTypeModel.$VALUES = arr_otableBlackTypeModel;
        A.checkNotNullParameter(arr_otableBlackTypeModel, "entries");
        OtableBlackTypeModel.$ENTRIES = new EnumEntriesList(arr_otableBlackTypeModel);
    }

    private OtableBlackTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return OtableBlackTypeModel.$ENTRIES;
    }

    public static OtableBlackTypeModel valueOf(String s) {
        return (OtableBlackTypeModel)Enum.valueOf(OtableBlackTypeModel.class, s);
    }

    public static OtableBlackTypeModel[] values() {
        return (OtableBlackTypeModel[])OtableBlackTypeModel.$VALUES.clone();
    }
}

