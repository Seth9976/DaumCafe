package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "ENROLL_OR_ALUMNI", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CredentialCategoryConditionTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final CredentialCategoryConditionTypeModel[] $VALUES;
    public static final enum CredentialCategoryConditionTypeModel ALUMNI;
    public static final enum CredentialCategoryConditionTypeModel ENROLL;
    public static final enum CredentialCategoryConditionTypeModel ENROLL_OR_ALUMNI;

    private static final CredentialCategoryConditionTypeModel[] $values() [...] // Inlined contents

    static {
        CredentialCategoryConditionTypeModel.ENROLL = new CredentialCategoryConditionTypeModel("ENROLL", 0);
        CredentialCategoryConditionTypeModel.ALUMNI = new CredentialCategoryConditionTypeModel("ALUMNI", 1);
        CredentialCategoryConditionTypeModel.ENROLL_OR_ALUMNI = new CredentialCategoryConditionTypeModel("ENROLL_OR_ALUMNI", 2);
        CredentialCategoryConditionTypeModel[] arr_credentialCategoryConditionTypeModel = {CredentialCategoryConditionTypeModel.ENROLL, CredentialCategoryConditionTypeModel.ALUMNI, CredentialCategoryConditionTypeModel.ENROLL_OR_ALUMNI};
        CredentialCategoryConditionTypeModel.$VALUES = arr_credentialCategoryConditionTypeModel;
        A.checkNotNullParameter(arr_credentialCategoryConditionTypeModel, "entries");
        CredentialCategoryConditionTypeModel.$ENTRIES = new EnumEntriesList(arr_credentialCategoryConditionTypeModel);
    }

    private CredentialCategoryConditionTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CredentialCategoryConditionTypeModel.$ENTRIES;
    }

    public static CredentialCategoryConditionTypeModel valueOf(String s) {
        return (CredentialCategoryConditionTypeModel)Enum.valueOf(CredentialCategoryConditionTypeModel.class, s);
    }

    public static CredentialCategoryConditionTypeModel[] values() {
        return (CredentialCategoryConditionTypeModel[])CredentialCategoryConditionTypeModel.$VALUES.clone();
    }
}

