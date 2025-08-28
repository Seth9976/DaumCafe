package net.daum.android.cafe.v5.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryConditionTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "ENROLL_OR_ALUMNI", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CredentialCategoryConditionTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO.ALUMNI", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ALUMNI extends CredentialCategoryConditionTypeDTO {
        public ALUMNI(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CredentialCategoryConditionTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CredentialCategoryConditionTypeModel toModel() {
            return CredentialCategoryConditionTypeModel.ALUMNI;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO.ENROLL", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ENROLL extends CredentialCategoryConditionTypeDTO {
        public ENROLL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CredentialCategoryConditionTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CredentialCategoryConditionTypeModel toModel() {
            return CredentialCategoryConditionTypeModel.ENROLL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO.ENROLL_OR_ALUMNI", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ENROLL_OR_ALUMNI extends CredentialCategoryConditionTypeDTO {
        public ENROLL_OR_ALUMNI(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CredentialCategoryConditionTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CredentialCategoryConditionTypeModel toModel() {
            return CredentialCategoryConditionTypeModel.ENROLL_OR_ALUMNI;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CredentialCategoryConditionTypeDTO[] $VALUES;
    public static final enum CredentialCategoryConditionTypeDTO ALUMNI;
    public static final enum CredentialCategoryConditionTypeDTO ENROLL;
    public static final enum CredentialCategoryConditionTypeDTO ENROLL_OR_ALUMNI;

    private static final CredentialCategoryConditionTypeDTO[] $values() [...] // Inlined contents

    static {
        CredentialCategoryConditionTypeDTO.ENROLL = new ENROLL("ENROLL", 0);
        CredentialCategoryConditionTypeDTO.ALUMNI = new ALUMNI("ALUMNI", 1);
        CredentialCategoryConditionTypeDTO.ENROLL_OR_ALUMNI = new ENROLL_OR_ALUMNI("ENROLL_OR_ALUMNI", 2);
        CredentialCategoryConditionTypeDTO[] arr_credentialCategoryConditionTypeDTO = {CredentialCategoryConditionTypeDTO.ENROLL, CredentialCategoryConditionTypeDTO.ALUMNI, CredentialCategoryConditionTypeDTO.ENROLL_OR_ALUMNI};
        CredentialCategoryConditionTypeDTO.$VALUES = arr_credentialCategoryConditionTypeDTO;
        A.checkNotNullParameter(arr_credentialCategoryConditionTypeDTO, "entries");
        CredentialCategoryConditionTypeDTO.$ENTRIES = new EnumEntriesList(arr_credentialCategoryConditionTypeDTO);
    }

    private CredentialCategoryConditionTypeDTO(String s, int v) {
        super(s, v);
    }

    public CredentialCategoryConditionTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CredentialCategoryConditionTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static CredentialCategoryConditionTypeDTO valueOf(String s) {
        return (CredentialCategoryConditionTypeDTO)Enum.valueOf(CredentialCategoryConditionTypeDTO.class, s);
    }

    public static CredentialCategoryConditionTypeDTO[] values() {
        return (CredentialCategoryConditionTypeDTO[])CredentialCategoryConditionTypeDTO.$VALUES.clone();
    }
}

