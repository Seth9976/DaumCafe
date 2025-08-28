package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/CredentialCategoryRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "ENROLL_OR_ALUMNI", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CredentialCategoryRequestModel extends Enum implements b {
    private static final a $ENTRIES;
    private static final CredentialCategoryRequestModel[] $VALUES;
    public static final enum CredentialCategoryRequestModel ALUMNI;
    public static final enum CredentialCategoryRequestModel ENROLL;
    public static final enum CredentialCategoryRequestModel ENROLL_OR_ALUMNI;

    private static final CredentialCategoryRequestModel[] $values() [...] // Inlined contents

    static {
        CredentialCategoryRequestModel.ENROLL = new CredentialCategoryRequestModel("ENROLL", 0);
        CredentialCategoryRequestModel.ALUMNI = new CredentialCategoryRequestModel("ALUMNI", 1);
        CredentialCategoryRequestModel.ENROLL_OR_ALUMNI = new CredentialCategoryRequestModel("ENROLL_OR_ALUMNI", 2);
        CredentialCategoryRequestModel[] arr_credentialCategoryRequestModel = {CredentialCategoryRequestModel.ENROLL, CredentialCategoryRequestModel.ALUMNI, CredentialCategoryRequestModel.ENROLL_OR_ALUMNI};
        CredentialCategoryRequestModel.$VALUES = arr_credentialCategoryRequestModel;
        A.checkNotNullParameter(arr_credentialCategoryRequestModel, "entries");
        CredentialCategoryRequestModel.$ENTRIES = new EnumEntriesList(arr_credentialCategoryRequestModel);
    }

    private CredentialCategoryRequestModel(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CredentialCategoryRequestModel.$ENTRIES;
    }

    public static CredentialCategoryRequestModel valueOf(String s) {
        return (CredentialCategoryRequestModel)Enum.valueOf(CredentialCategoryRequestModel.class, s);
    }

    public static CredentialCategoryRequestModel[] values() {
        return (CredentialCategoryRequestModel[])CredentialCategoryRequestModel.$VALUES.clone();
    }
}

