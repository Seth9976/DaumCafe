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
import net.daum.android.cafe.v5.domain.model.OtableBlackTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "BLACK", "EXCEPT_EXPOSURE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class OtableBlackTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableBlackTypeDTO.BLACK", "Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BLACK extends OtableBlackTypeDTO {
        public BLACK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableBlackTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableBlackTypeModel toModel() {
            return OtableBlackTypeModel.BLACK;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)OtableBlackTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableBlackTypeDTO.EXCEPT_EXPOSURE", "Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EXCEPT_EXPOSURE extends OtableBlackTypeDTO {
        public EXCEPT_EXPOSURE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableBlackTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableBlackTypeModel toModel() {
            return OtableBlackTypeModel.EXCEPT_EXPOSURE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableBlackTypeDTO.NORMAL", "Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NORMAL extends OtableBlackTypeDTO {
        public NORMAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableBlackTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableBlackTypeModel toModel() {
            return OtableBlackTypeModel.NORMAL;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final OtableBlackTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final enum OtableBlackTypeDTO BLACK;
    public static final Companion Companion;
    public static final enum OtableBlackTypeDTO EXCEPT_EXPOSURE;
    public static final enum OtableBlackTypeDTO NORMAL;

    private static final OtableBlackTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        OtableBlackTypeDTO.NORMAL = new NORMAL("NORMAL", 0);
        OtableBlackTypeDTO.BLACK = new BLACK("BLACK", 1);
        OtableBlackTypeDTO.EXCEPT_EXPOSURE = new EXCEPT_EXPOSURE("EXCEPT_EXPOSURE", 2);
        OtableBlackTypeDTO[] arr_otableBlackTypeDTO = {OtableBlackTypeDTO.NORMAL, OtableBlackTypeDTO.BLACK, OtableBlackTypeDTO.EXCEPT_EXPOSURE};
        OtableBlackTypeDTO.$VALUES = arr_otableBlackTypeDTO;
        OtableBlackTypeDTO.$ENTRIES = new EnumEntriesList(arr_otableBlackTypeDTO);
        OtableBlackTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(3);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(b0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(b0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(b0);
                break;
            }
        }
        OtableBlackTypeDTO.$cachedSerializer$delegate = l0;
    }

    private OtableBlackTypeDTO(String s, int v) {
        super(s, v);
    }

    public OtableBlackTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.OtableBlackTypeDTO", OtableBlackTypeDTO.values());
    }

    public static kotlin.enums.a getEntries() {
        return OtableBlackTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static OtableBlackTypeDTO valueOf(String s) {
        return (OtableBlackTypeDTO)Enum.valueOf(OtableBlackTypeDTO.class, s);
    }

    public static OtableBlackTypeDTO[] values() {
        return (OtableBlackTypeDTO[])OtableBlackTypeDTO.$VALUES.clone();
    }
}

