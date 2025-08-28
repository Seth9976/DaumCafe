package net.daum.android.cafe.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000FR\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001A\u00020\u00058G¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/image/ProfileImageType;", "", "thumbOption", "Lnet/daum/android/cafe/image/ThumbnailOption;", "defaultProfileResId", "", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/image/ThumbnailOption;I)V", "getDefaultProfileResId", "()I", "SMALL_STILL", "MEDIUM", "LARGE", "XLARGE_STILL", "getProfileImageUrl", "", "uri", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileImageType extends Enum {
    private static final a $ENTRIES;
    private static final ProfileImageType[] $VALUES;
    public static final enum ProfileImageType LARGE;
    public static final enum ProfileImageType MEDIUM;
    public static final enum ProfileImageType SMALL_STILL;
    public static final enum ProfileImageType XLARGE_STILL;
    private final int defaultProfileResId;
    private final l thumbOption;

    private static final ProfileImageType[] $values() [...] // Inlined contents

    static {
        ProfileImageType.SMALL_STILL = new ProfileImageType("SMALL_STILL", 0, new g(80, 80).stillImage(), S0.profile_38x38);
        ProfileImageType.MEDIUM = new ProfileImageType("MEDIUM", 1, new g(100, 100), S0.profile_48x48);
        ProfileImageType.LARGE = new ProfileImageType("LARGE", 2, new g(120, 120), S0.profile_81x81);
        ProfileImageType.XLARGE_STILL = new ProfileImageType("XLARGE_STILL", 3, new g(120, 120).stillImage(), S0.profile_108x108);
        ProfileImageType[] arr_profileImageType = {ProfileImageType.SMALL_STILL, ProfileImageType.MEDIUM, ProfileImageType.LARGE, ProfileImageType.XLARGE_STILL};
        ProfileImageType.$VALUES = arr_profileImageType;
        A.checkNotNullParameter(arr_profileImageType, "entries");
        ProfileImageType.$ENTRIES = new EnumEntriesList(arr_profileImageType);
    }

    private ProfileImageType(String s, int v, l l0, int v1) {
        super(s, v);
        this.thumbOption = l0;
        this.defaultProfileResId = v1;
    }

    public final int getDefaultProfileResId() {
        return this.defaultProfileResId;
    }

    public static a getEntries() {
        return ProfileImageType.$ENTRIES;
    }

    public final String getProfileImageUrl(String s) {
        return c.convertImageSize(s, this.thumbOption);
    }

    public static ProfileImageType valueOf(String s) {
        return (ProfileImageType)Enum.valueOf(ProfileImageType.class, s);
    }

    public static ProfileImageType[] values() {
        return (ProfileImageType[])ProfileImageType.$VALUES.clone();
    }
}

