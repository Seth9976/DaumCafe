package net.daum.android.cafe.v5.data.model;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "", "<init>", "(Ljava/lang/String;I)V", "UNIVERSITY", "GRADUATE_UNIVERSITY", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class EducationalLevelDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)EducationalLevelDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/EducationalLevelDTO.GRADUATE_UNIVERSITY", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class GRADUATE_UNIVERSITY extends EducationalLevelDTO {
        public GRADUATE_UNIVERSITY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.EducationalLevelDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public EducationalLevelModel toModel() {
            return EducationalLevelModel.GRADUATE_UNIVERSITY;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/EducationalLevelDTO.UNIVERSITY", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UNIVERSITY extends EducationalLevelDTO {
        public UNIVERSITY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.EducationalLevelDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public EducationalLevelModel toModel() {
            return EducationalLevelModel.UNIVERSITY;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final EducationalLevelDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum EducationalLevelDTO GRADUATE_UNIVERSITY;
    public static final enum EducationalLevelDTO UNIVERSITY;

    private static final EducationalLevelDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        EducationalLevelDTO.UNIVERSITY = new UNIVERSITY("UNIVERSITY", 0);
        EducationalLevelDTO.GRADUATE_UNIVERSITY = new GRADUATE_UNIVERSITY("GRADUATE_UNIVERSITY", 1);
        EducationalLevelDTO[] arr_educationalLevelDTO = {EducationalLevelDTO.UNIVERSITY, EducationalLevelDTO.GRADUATE_UNIVERSITY};
        EducationalLevelDTO.$VALUES = arr_educationalLevelDTO;
        EducationalLevelDTO.$ENTRIES = new EnumEntriesList(arr_educationalLevelDTO);
        EducationalLevelDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(22);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(g0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(g0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(g0);
                break;
            }
        }
        EducationalLevelDTO.$cachedSerializer$delegate = l0;
    }

    private EducationalLevelDTO(String s, int v) {
        super(s, v);
    }

    public EducationalLevelDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.EducationalLevelDTO", EducationalLevelDTO.values());
    }

    public static b a() {
        return EducationalLevelDTO._init_$_anonymous_();
    }

    public static kotlin.enums.a getEntries() {
        return EducationalLevelDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static EducationalLevelDTO valueOf(String s) {
        return (EducationalLevelDTO)Enum.valueOf(EducationalLevelDTO.class, s);
    }

    public static EducationalLevelDTO[] values() {
        return (EducationalLevelDTO[])EducationalLevelDTO.$VALUES.clone();
    }
}

