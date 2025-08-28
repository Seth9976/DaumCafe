package net.daum.android.cafe.v5.data.model.home;

import Tb.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "TABLE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Companion.class)
public abstract class HomeCategoryTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO.CAFE", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE extends HomeCategoryTypeDTO {
        public CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeCategoryTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public HomeCategoryTypeModel toModel() {
            return HomeCategoryTypeModel.Cafe;
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000E\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0007J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00020\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO$Companion;", "Lnet/daum/android/cafe/external/retrofit/converter/serialization/DefaultEnumSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "<init>", "()V", "fromModel", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends f {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[HomeCategoryTypeModel.values().length];
                try {
                    arr_v[HomeCategoryTypeModel.Cafe.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[HomeCategoryTypeModel.Table.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super(HomeCategoryTypeDTO.class, HomeCategoryTypeDTO.CAFE);
        }

        public Companion(s s0) {
            this();
        }

        public final HomeCategoryTypeDTO fromModel(HomeCategoryTypeModel homeCategoryTypeModel0) {
            A.checkNotNullParameter(homeCategoryTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[homeCategoryTypeModel0.ordinal()]) {
                case 1: {
                    return HomeCategoryTypeDTO.CAFE;
                }
                case 2: {
                    return HomeCategoryTypeDTO.TABLE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public final b serializer() {
            return HomeCategoryTypeDTO.Companion;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO.TABLE", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TABLE extends HomeCategoryTypeDTO {
        public TABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeCategoryTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public HomeCategoryTypeModel toModel() {
            return HomeCategoryTypeModel.Table;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final HomeCategoryTypeDTO[] $VALUES;
    public static final enum HomeCategoryTypeDTO CAFE;
    public static final Companion Companion;
    public static final enum HomeCategoryTypeDTO TABLE;

    private static final HomeCategoryTypeDTO[] $values() [...] // Inlined contents

    static {
        HomeCategoryTypeDTO.CAFE = new CAFE("CAFE", 0);
        HomeCategoryTypeDTO.TABLE = new TABLE("TABLE", 1);
        HomeCategoryTypeDTO[] arr_homeCategoryTypeDTO = {HomeCategoryTypeDTO.CAFE, HomeCategoryTypeDTO.TABLE};
        HomeCategoryTypeDTO.$VALUES = arr_homeCategoryTypeDTO;
        A.checkNotNullParameter(arr_homeCategoryTypeDTO, "entries");
        HomeCategoryTypeDTO.$ENTRIES = new EnumEntriesList(arr_homeCategoryTypeDTO);
        HomeCategoryTypeDTO.Companion = new Companion(null);
    }

    private HomeCategoryTypeDTO(String s, int v) {
        super(s, v);
    }

    public HomeCategoryTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return HomeCategoryTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static HomeCategoryTypeDTO valueOf(String s) {
        return (HomeCategoryTypeDTO)Enum.valueOf(HomeCategoryTypeDTO.class, s);
    }

    public static HomeCategoryTypeDTO[] values() {
        return (HomeCategoryTypeDTO[])HomeCategoryTypeDTO.$VALUES.clone();
    }
}

