package net.daum.android.cafe.v5.data.model.request;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.domain.model.request.EducationalLevelRequestModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;", "", "<init>", "(Ljava/lang/String;I)V", "UNIVERSITY", "GRADUATE_UNIVERSITY", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class EducationalLevelRequestDTO extends Enum {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[EducationalLevelRequestModel.values().length];
                try {
                    arr_v[EducationalLevelRequestModel.UNIVERSITY.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[EducationalLevelRequestModel.GRADUATE_UNIVERSITY.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(b b0) {
            return this.from(((EducationalLevelRequestModel)b0));
        }

        public EducationalLevelRequestDTO from(EducationalLevelRequestModel educationalLevelRequestModel0) {
            A.checkNotNullParameter(educationalLevelRequestModel0, "requestModel");
            switch(WhenMappings.$EnumSwitchMapping$0[educationalLevelRequestModel0.ordinal()]) {
                case 1: {
                    return EducationalLevelRequestDTO.UNIVERSITY;
                }
                case 2: {
                    return EducationalLevelRequestDTO.GRADUATE_UNIVERSITY;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        private final kotlinx.serialization.b get$cachedSerializer() {
            return (kotlinx.serialization.b)EducationalLevelRequestDTO.$cachedSerializer$delegate.getValue();
        }

        public final kotlinx.serialization.b serializer() {
            return this.get$cachedSerializer();
        }
    }

    private static final a $ENTRIES;
    private static final EducationalLevelRequestDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum EducationalLevelRequestDTO GRADUATE_UNIVERSITY;
    public static final enum EducationalLevelRequestDTO UNIVERSITY;

    private static final EducationalLevelRequestDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        EducationalLevelRequestDTO.UNIVERSITY = new EducationalLevelRequestDTO("UNIVERSITY", 0);
        EducationalLevelRequestDTO.GRADUATE_UNIVERSITY = new EducationalLevelRequestDTO("GRADUATE_UNIVERSITY", 1);
        EducationalLevelRequestDTO[] arr_educationalLevelRequestDTO = {EducationalLevelRequestDTO.UNIVERSITY, EducationalLevelRequestDTO.GRADUATE_UNIVERSITY};
        EducationalLevelRequestDTO.$VALUES = arr_educationalLevelRequestDTO;
        EducationalLevelRequestDTO.$ENTRIES = new EnumEntriesList(arr_educationalLevelRequestDTO);
        EducationalLevelRequestDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(24);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(a0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(a0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(a0);
                break;
            }
        }
        EducationalLevelRequestDTO.$cachedSerializer$delegate = l0;
    }

    private EducationalLevelRequestDTO(String s, int v) {
        super(s, v);
    }

    private static final kotlinx.serialization.b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.request.EducationalLevelRequestDTO", EducationalLevelRequestDTO.values());
    }

    public static kotlinx.serialization.b a() {
        return EducationalLevelRequestDTO._init_$_anonymous_();
    }

    public static a getEntries() {
        return EducationalLevelRequestDTO.$ENTRIES;
    }

    public static EducationalLevelRequestDTO valueOf(String s) {
        return (EducationalLevelRequestDTO)Enum.valueOf(EducationalLevelRequestDTO.class, s);
    }

    public static EducationalLevelRequestDTO[] values() {
        return (EducationalLevelRequestDTO[])EducationalLevelRequestDTO.$VALUES.clone();
    }
}

