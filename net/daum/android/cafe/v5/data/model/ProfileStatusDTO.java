package net.daum.android.cafe.v5.data.model;

import Tb.f;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Companion.class)
public abstract class ProfileStatusDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/ProfileStatusDTO.ADMIN_DELETED", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ADMIN_DELETED extends ProfileStatusDTO {
        public ADMIN_DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.ProfileStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public ProfileStatusModel toModel() {
            return ProfileStatusModel.ADMIN_DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO$Companion;", "Lnet/daum/android/cafe/external/retrofit/converter/serialization/DefaultEnumSerializer;", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends f {
        private Companion() {
            super(ProfileStatusDTO.class, ProfileStatusDTO.NORMAL);
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return ProfileStatusDTO.Companion;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/ProfileStatusDTO.DELETED", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DELETED extends ProfileStatusDTO {
        public DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.ProfileStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public ProfileStatusModel toModel() {
            return ProfileStatusModel.DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/ProfileStatusDTO.NORMAL", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NORMAL extends ProfileStatusDTO {
        public NORMAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.ProfileStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public ProfileStatusModel toModel() {
            return ProfileStatusModel.NORMAL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/ProfileStatusDTO.TEMPORARY_RESTRICTED", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TEMPORARY_RESTRICTED extends ProfileStatusDTO {
        public TEMPORARY_RESTRICTED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.ProfileStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public ProfileStatusModel toModel() {
            return ProfileStatusModel.TEMPORARY_RESTRICTED;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final ProfileStatusDTO[] $VALUES;
    public static final enum ProfileStatusDTO ADMIN_DELETED;
    public static final Companion Companion;
    public static final enum ProfileStatusDTO DELETED;
    public static final enum ProfileStatusDTO NORMAL;
    public static final enum ProfileStatusDTO TEMPORARY_RESTRICTED;

    private static final ProfileStatusDTO[] $values() [...] // Inlined contents

    static {
        ProfileStatusDTO.NORMAL = new NORMAL("NORMAL", 0);
        ProfileStatusDTO.TEMPORARY_RESTRICTED = new TEMPORARY_RESTRICTED("TEMPORARY_RESTRICTED", 1);
        ProfileStatusDTO.ADMIN_DELETED = new ADMIN_DELETED("ADMIN_DELETED", 2);
        ProfileStatusDTO.DELETED = new DELETED("DELETED", 3);
        ProfileStatusDTO[] arr_profileStatusDTO = {ProfileStatusDTO.NORMAL, ProfileStatusDTO.TEMPORARY_RESTRICTED, ProfileStatusDTO.ADMIN_DELETED, ProfileStatusDTO.DELETED};
        ProfileStatusDTO.$VALUES = arr_profileStatusDTO;
        A.checkNotNullParameter(arr_profileStatusDTO, "entries");
        ProfileStatusDTO.$ENTRIES = new EnumEntriesList(arr_profileStatusDTO);
        ProfileStatusDTO.Companion = new Companion(null);
    }

    private ProfileStatusDTO(String s, int v) {
        super(s, v);
    }

    public ProfileStatusDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return ProfileStatusDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static ProfileStatusDTO valueOf(String s) {
        return (ProfileStatusDTO)Enum.valueOf(ProfileStatusDTO.class, s);
    }

    public static ProfileStatusDTO[] values() {
        return (ProfileStatusDTO[])ProfileStatusDTO.$VALUES.clone();
    }
}

