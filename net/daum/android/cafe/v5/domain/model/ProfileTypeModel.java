package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "CERTIFIED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final ProfileTypeModel[] $VALUES;
    public static final enum ProfileTypeModel CERTIFIED;
    public static final enum ProfileTypeModel PUBLIC;

    private static final ProfileTypeModel[] $values() [...] // Inlined contents

    static {
        ProfileTypeModel.PUBLIC = new ProfileTypeModel("PUBLIC", 0);
        ProfileTypeModel.CERTIFIED = new ProfileTypeModel("CERTIFIED", 1);
        ProfileTypeModel[] arr_profileTypeModel = {ProfileTypeModel.PUBLIC, ProfileTypeModel.CERTIFIED};
        ProfileTypeModel.$VALUES = arr_profileTypeModel;
        A.checkNotNullParameter(arr_profileTypeModel, "entries");
        ProfileTypeModel.$ENTRIES = new EnumEntriesList(arr_profileTypeModel);
    }

    private ProfileTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return ProfileTypeModel.$ENTRIES;
    }

    public static ProfileTypeModel valueOf(String s) {
        return (ProfileTypeModel)Enum.valueOf(ProfileTypeModel.class, s);
    }

    public static ProfileTypeModel[] values() {
        return (ProfileTypeModel[])ProfileTypeModel.$VALUES.clone();
    }
}

