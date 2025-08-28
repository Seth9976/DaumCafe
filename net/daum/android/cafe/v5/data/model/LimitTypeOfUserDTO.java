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
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "", "<init>", "(Ljava/lang/String;I)V", "DAILY", "TOTAL", "UNLIMITED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class LimitTypeOfUserDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)LimitTypeOfUserDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO.DAILY", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DAILY extends LimitTypeOfUserDTO {
        public DAILY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public LimitTypeOfUserModel toModel() {
            return LimitTypeOfUserModel.DAILY;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO.TOTAL", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TOTAL extends LimitTypeOfUserDTO {
        public TOTAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public LimitTypeOfUserModel toModel() {
            return LimitTypeOfUserModel.TOTAL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO.UNLIMITED", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UNLIMITED extends LimitTypeOfUserDTO {
        public UNLIMITED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public LimitTypeOfUserModel toModel() {
            return LimitTypeOfUserModel.UNLIMITED;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final LimitTypeOfUserDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum LimitTypeOfUserDTO DAILY;
    public static final enum LimitTypeOfUserDTO TOTAL;
    public static final enum LimitTypeOfUserDTO UNLIMITED;

    private static final LimitTypeOfUserDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        LimitTypeOfUserDTO.DAILY = new DAILY("DAILY", 0);
        LimitTypeOfUserDTO.TOTAL = new TOTAL("TOTAL", 1);
        LimitTypeOfUserDTO.UNLIMITED = new UNLIMITED("UNLIMITED", 2);
        LimitTypeOfUserDTO[] arr_limitTypeOfUserDTO = {LimitTypeOfUserDTO.DAILY, LimitTypeOfUserDTO.TOTAL, LimitTypeOfUserDTO.UNLIMITED};
        LimitTypeOfUserDTO.$VALUES = arr_limitTypeOfUserDTO;
        LimitTypeOfUserDTO.$ENTRIES = new EnumEntriesList(arr_limitTypeOfUserDTO);
        LimitTypeOfUserDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(9);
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
        LimitTypeOfUserDTO.$cachedSerializer$delegate = l0;
    }

    private LimitTypeOfUserDTO(String s, int v) {
        super(s, v);
    }

    public LimitTypeOfUserDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO", LimitTypeOfUserDTO.values());
    }

    public static kotlin.enums.a getEntries() {
        return LimitTypeOfUserDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static LimitTypeOfUserDTO valueOf(String s) {
        return (LimitTypeOfUserDTO)Enum.valueOf(LimitTypeOfUserDTO.class, s);
    }

    public static LimitTypeOfUserDTO[] values() {
        return (LimitTypeOfUserDTO[])LimitTypeOfUserDTO.$VALUES.clone();
    }
}

