package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "DAILY", "TOTAL", "UNLIMITED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LimitTypeOfUserModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final LimitTypeOfUserModel[] $VALUES;
    public static final enum LimitTypeOfUserModel DAILY;
    public static final enum LimitTypeOfUserModel TOTAL;
    public static final enum LimitTypeOfUserModel UNLIMITED;

    private static final LimitTypeOfUserModel[] $values() [...] // Inlined contents

    static {
        LimitTypeOfUserModel.DAILY = new LimitTypeOfUserModel("DAILY", 0);
        LimitTypeOfUserModel.TOTAL = new LimitTypeOfUserModel("TOTAL", 1);
        LimitTypeOfUserModel.UNLIMITED = new LimitTypeOfUserModel("UNLIMITED", 2);
        LimitTypeOfUserModel[] arr_limitTypeOfUserModel = {LimitTypeOfUserModel.DAILY, LimitTypeOfUserModel.TOTAL, LimitTypeOfUserModel.UNLIMITED};
        LimitTypeOfUserModel.$VALUES = arr_limitTypeOfUserModel;
        A.checkNotNullParameter(arr_limitTypeOfUserModel, "entries");
        LimitTypeOfUserModel.$ENTRIES = new EnumEntriesList(arr_limitTypeOfUserModel);
    }

    private LimitTypeOfUserModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return LimitTypeOfUserModel.$ENTRIES;
    }

    public static LimitTypeOfUserModel valueOf(String s) {
        return (LimitTypeOfUserModel)Enum.valueOf(LimitTypeOfUserModel.class, s);
    }

    public static LimitTypeOfUserModel[] values() {
        return (LimitTypeOfUserModel[])LimitTypeOfUserModel.$VALUES.clone();
    }
}

