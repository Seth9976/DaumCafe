package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CredentialCategoryTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final CredentialCategoryTypeModel[] $VALUES;
    public static final enum CredentialCategoryTypeModel ALUMNI;
    public static final enum CredentialCategoryTypeModel ENROLL;

    private static final CredentialCategoryTypeModel[] $values() [...] // Inlined contents

    static {
        CredentialCategoryTypeModel.ENROLL = new CredentialCategoryTypeModel("ENROLL", 0);
        CredentialCategoryTypeModel.ALUMNI = new CredentialCategoryTypeModel("ALUMNI", 1);
        CredentialCategoryTypeModel[] arr_credentialCategoryTypeModel = {CredentialCategoryTypeModel.ENROLL, CredentialCategoryTypeModel.ALUMNI};
        CredentialCategoryTypeModel.$VALUES = arr_credentialCategoryTypeModel;
        A.checkNotNullParameter(arr_credentialCategoryTypeModel, "entries");
        CredentialCategoryTypeModel.$ENTRIES = new EnumEntriesList(arr_credentialCategoryTypeModel);
    }

    private CredentialCategoryTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CredentialCategoryTypeModel.$ENTRIES;
    }

    public static CredentialCategoryTypeModel valueOf(String s) {
        return (CredentialCategoryTypeModel)Enum.valueOf(CredentialCategoryTypeModel.class, s);
    }

    public static CredentialCategoryTypeModel[] values() {
        return (CredentialCategoryTypeModel[])CredentialCategoryTypeModel.$VALUES.clone();
    }
}

