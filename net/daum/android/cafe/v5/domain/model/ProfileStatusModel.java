package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\t\u001A\u00020\nj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "isAdminDeleted", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileStatusModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final ProfileStatusModel[] $VALUES;
    public static final enum ProfileStatusModel ADMIN_DELETED;
    public static final enum ProfileStatusModel DELETED;
    public static final enum ProfileStatusModel NORMAL;
    public static final enum ProfileStatusModel TEMPORARY_RESTRICTED;

    private static final ProfileStatusModel[] $values() [...] // Inlined contents

    static {
        ProfileStatusModel.NORMAL = new ProfileStatusModel("NORMAL", 0);
        ProfileStatusModel.TEMPORARY_RESTRICTED = new ProfileStatusModel("TEMPORARY_RESTRICTED", 1);
        ProfileStatusModel.ADMIN_DELETED = new ProfileStatusModel("ADMIN_DELETED", 2);
        ProfileStatusModel.DELETED = new ProfileStatusModel("DELETED", 3);
        ProfileStatusModel[] arr_profileStatusModel = {ProfileStatusModel.NORMAL, ProfileStatusModel.TEMPORARY_RESTRICTED, ProfileStatusModel.ADMIN_DELETED, ProfileStatusModel.DELETED};
        ProfileStatusModel.$VALUES = arr_profileStatusModel;
        A.checkNotNullParameter(arr_profileStatusModel, "entries");
        ProfileStatusModel.$ENTRIES = new EnumEntriesList(arr_profileStatusModel);
    }

    private ProfileStatusModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return ProfileStatusModel.$ENTRIES;
    }

    public final boolean isAdminDeleted() {
        return this == ProfileStatusModel.ADMIN_DELETED;
    }

    public static ProfileStatusModel valueOf(String s) {
        return (ProfileStatusModel)Enum.valueOf(ProfileStatusModel.class, s);
    }

    public static ProfileStatusModel[] values() {
        return (ProfileStatusModel[])ProfileStatusModel.$VALUES.clone();
    }
}

