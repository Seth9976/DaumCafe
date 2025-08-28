package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "", "<init>", "(Ljava/lang/String;I)V", "UNIVERSITY", "GRADUATE_UNIVERSITY", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EducationalLevelRequestModel extends Enum implements b {
    private static final a $ENTRIES;
    private static final EducationalLevelRequestModel[] $VALUES;
    public static final enum EducationalLevelRequestModel GRADUATE_UNIVERSITY;
    public static final enum EducationalLevelRequestModel UNIVERSITY;

    private static final EducationalLevelRequestModel[] $values() [...] // Inlined contents

    static {
        EducationalLevelRequestModel.UNIVERSITY = new EducationalLevelRequestModel("UNIVERSITY", 0);
        EducationalLevelRequestModel.GRADUATE_UNIVERSITY = new EducationalLevelRequestModel("GRADUATE_UNIVERSITY", 1);
        EducationalLevelRequestModel[] arr_educationalLevelRequestModel = {EducationalLevelRequestModel.UNIVERSITY, EducationalLevelRequestModel.GRADUATE_UNIVERSITY};
        EducationalLevelRequestModel.$VALUES = arr_educationalLevelRequestModel;
        A.checkNotNullParameter(arr_educationalLevelRequestModel, "entries");
        EducationalLevelRequestModel.$ENTRIES = new EnumEntriesList(arr_educationalLevelRequestModel);
    }

    private EducationalLevelRequestModel(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return EducationalLevelRequestModel.$ENTRIES;
    }

    public static EducationalLevelRequestModel valueOf(String s) {
        return (EducationalLevelRequestModel)Enum.valueOf(EducationalLevelRequestModel.class, s);
    }

    public static EducationalLevelRequestModel[] values() {
        return (EducationalLevelRequestModel[])EducationalLevelRequestModel.$VALUES.clone();
    }
}

