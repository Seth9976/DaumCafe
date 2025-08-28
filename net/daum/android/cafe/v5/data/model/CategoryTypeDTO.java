package net.daum.android.cafe.v5.data.model;

import Tb.f;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "CERTIFIED", "UNKNOWN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Companion.class)
public abstract class CategoryTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CategoryTypeDTO.CERTIFIED", "Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CERTIFIED extends CategoryTypeDTO {
        public CERTIFIED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CategoryTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CategoryTypeModel toModel() {
            return CategoryTypeModel.Certified;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO$Companion;", "Lnet/daum/android/cafe/external/retrofit/converter/serialization/DefaultEnumSerializer;", "Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends f {
        private Companion() {
            super(CategoryTypeDTO.class, CategoryTypeDTO.UNKNOWN);
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return CategoryTypeDTO.Companion;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CategoryTypeDTO.UNKNOWN", "Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UNKNOWN extends CategoryTypeDTO {
        public UNKNOWN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CategoryTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CategoryTypeModel toModel() {
            return CategoryTypeModel.Unknown;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CategoryTypeDTO[] $VALUES;
    public static final enum CategoryTypeDTO CERTIFIED;
    public static final Companion Companion;
    public static final enum CategoryTypeDTO UNKNOWN;

    private static final CategoryTypeDTO[] $values() [...] // Inlined contents

    static {
        CategoryTypeDTO.CERTIFIED = new CERTIFIED("CERTIFIED", 0);
        CategoryTypeDTO.UNKNOWN = new UNKNOWN("UNKNOWN", 1);
        CategoryTypeDTO[] arr_categoryTypeDTO = {CategoryTypeDTO.CERTIFIED, CategoryTypeDTO.UNKNOWN};
        CategoryTypeDTO.$VALUES = arr_categoryTypeDTO;
        A.checkNotNullParameter(arr_categoryTypeDTO, "entries");
        CategoryTypeDTO.$ENTRIES = new EnumEntriesList(arr_categoryTypeDTO);
        CategoryTypeDTO.Companion = new Companion(null);
    }

    private CategoryTypeDTO(String s, int v) {
        super(s, v);
    }

    public CategoryTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CategoryTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static CategoryTypeDTO valueOf(String s) {
        return (CategoryTypeDTO)Enum.valueOf(CategoryTypeDTO.class, s);
    }

    public static CategoryTypeDTO[] values() {
        return (CategoryTypeDTO[])CategoryTypeDTO.$VALUES.clone();
    }
}

