package net.daum.android.cafe.v5.data.model;

import Tb.f;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "CERTIFIED", "PERSONAL", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Companion.class)
public abstract class TableTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableTypeDTO.CERTIFIED", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CERTIFIED extends TableTypeDTO {
        public CERTIFIED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableTypeModel toModel() {
            return TableTypeModel.Certified;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableTypeDTO$Companion;", "Lnet/daum/android/cafe/external/retrofit/converter/serialization/DefaultEnumSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends f {
        private Companion() {
            super(TableTypeDTO.class, TableTypeDTO.PUBLIC);
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return TableTypeDTO.Companion;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableTypeDTO.PERSONAL", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PERSONAL extends TableTypeDTO {
        public PERSONAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableTypeModel toModel() {
            return TableTypeModel.Personal;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableTypeDTO.PUBLIC", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PUBLIC extends TableTypeDTO {
        public PUBLIC(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableTypeModel toModel() {
            return TableTypeModel.Public;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final TableTypeDTO[] $VALUES;
    public static final enum TableTypeDTO CERTIFIED;
    public static final Companion Companion;
    public static final enum TableTypeDTO PERSONAL;
    public static final enum TableTypeDTO PUBLIC;

    private static final TableTypeDTO[] $values() [...] // Inlined contents

    static {
        TableTypeDTO.PUBLIC = new PUBLIC("PUBLIC", 0);
        TableTypeDTO.CERTIFIED = new CERTIFIED("CERTIFIED", 1);
        TableTypeDTO.PERSONAL = new PERSONAL("PERSONAL", 2);
        TableTypeDTO[] arr_tableTypeDTO = {TableTypeDTO.PUBLIC, TableTypeDTO.CERTIFIED, TableTypeDTO.PERSONAL};
        TableTypeDTO.$VALUES = arr_tableTypeDTO;
        A.checkNotNullParameter(arr_tableTypeDTO, "entries");
        TableTypeDTO.$ENTRIES = new EnumEntriesList(arr_tableTypeDTO);
        TableTypeDTO.Companion = new Companion(null);
    }

    private TableTypeDTO(String s, int v) {
        super(s, v);
    }

    public TableTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return TableTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static TableTypeDTO valueOf(String s) {
        return (TableTypeDTO)Enum.valueOf(TableTypeDTO.class, s);
    }

    public static TableTypeDTO[] values() {
        return (TableTypeDTO[])TableTypeDTO.$VALUES.clone();
    }
}

