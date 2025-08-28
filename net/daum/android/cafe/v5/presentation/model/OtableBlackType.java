package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.OtableBlackTypeModel;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001A\u00020\bJ\u0006\u0010\t\u001A\u00020\nJ\u0006\u0010\u000B\u001A\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "BLACK", "EXCEPT_EXPOSURE", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/OtableBlackRequestModel;", "toGetBlackTableTypeMessage", "", "toSetBlackTableTypeMessage", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableBlackType extends Enum {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[OtableBlackTypeModel.values().length];
                try {
                    arr_v[OtableBlackTypeModel.NORMAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[OtableBlackTypeModel.BLACK.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[OtableBlackTypeModel.EXCEPT_EXPOSURE.ordinal()] = 3;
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

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableBlackTypeModel)a0));
        }

        public OtableBlackType from(OtableBlackTypeModel otableBlackTypeModel0) {
            A.checkNotNullParameter(otableBlackTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[otableBlackTypeModel0.ordinal()]) {
                case 1: {
                    return OtableBlackType.NORMAL;
                }
                case 2: {
                    return OtableBlackType.BLACK;
                }
                case 3: {
                    return OtableBlackType.EXCEPT_EXPOSURE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.OtableBlackType.WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[OtableBlackType.values().length];
            try {
                arr_v[OtableBlackType.NORMAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[OtableBlackType.BLACK.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[OtableBlackType.EXCEPT_EXPOSURE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            net.daum.android.cafe.v5.presentation.model.OtableBlackType.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final OtableBlackType[] $VALUES;
    public static final enum OtableBlackType BLACK;
    public static final Companion Companion;
    public static final enum OtableBlackType EXCEPT_EXPOSURE;
    public static final enum OtableBlackType NORMAL;

    private static final OtableBlackType[] $values() [...] // Inlined contents

    static {
        OtableBlackType.NORMAL = new OtableBlackType("NORMAL", 0);
        OtableBlackType.BLACK = new OtableBlackType("BLACK", 1);
        OtableBlackType.EXCEPT_EXPOSURE = new OtableBlackType("EXCEPT_EXPOSURE", 2);
        OtableBlackType[] arr_otableBlackType = {OtableBlackType.NORMAL, OtableBlackType.BLACK, OtableBlackType.EXCEPT_EXPOSURE};
        OtableBlackType.$VALUES = arr_otableBlackType;
        A.checkNotNullParameter(arr_otableBlackType, "entries");
        OtableBlackType.$ENTRIES = new EnumEntriesList(arr_otableBlackType);
        OtableBlackType.Companion = new Companion(null);
    }

    private OtableBlackType(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return OtableBlackType.$ENTRIES;
    }

    public final int toGetBlackTableTypeMessage() {
        switch(net.daum.android.cafe.v5.presentation.model.OtableBlackType.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return Z0.OtableBlackType_get_normal;
            }
            case 2: {
                return Z0.OtableBlackType_get_black;
            }
            case 3: {
                return Z0.OtableBlackType_get_except_exposure;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final OtableBlackRequestModel toRequestModel() {
        return new OtableBlackRequestModel(this);
    }

    public final int toSetBlackTableTypeMessage() {
        switch(net.daum.android.cafe.v5.presentation.model.OtableBlackType.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return Z0.OtableBlackType_set_normal;
            }
            case 2: {
                return Z0.OtableBlackType_set_black;
            }
            case 3: {
                return Z0.OtableBlackType_set_except_exposure;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static OtableBlackType valueOf(String s) {
        return (OtableBlackType)Enum.valueOf(OtableBlackType.class, s);
    }

    public static OtableBlackType[] values() {
        return (OtableBlackType[])OtableBlackType.$VALUES.clone();
    }
}

