package net.daum.android.cafe.v5.presentation.model;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001A\u00020\bJ\u0006\u0010\t\u001A\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableType;", "", "<init>", "(Ljava/lang/String;I)V", "Public", "Certified", "Personal", "isCertified", "", "toRequestModel", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableType extends Enum {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[TableTypeModel.values().length];
                try {
                    arr_v[TableTypeModel.Public.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[TableTypeModel.Certified.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[TableTypeModel.Personal.ordinal()] = 3;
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
            return this.from(((TableTypeModel)a0));
        }

        public TableType from(TableTypeModel tableTypeModel0) {
            A.checkNotNullParameter(tableTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[tableTypeModel0.ordinal()]) {
                case 1: {
                    return TableType.Public;
                }
                case 2: {
                    return TableType.Certified;
                }
                case 3: {
                    return TableType.Personal;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final TableType[] $VALUES;
    public static final enum TableType Certified;
    public static final Companion Companion;
    public static final enum TableType Personal;
    public static final enum TableType Public;

    private static final TableType[] $values() [...] // Inlined contents

    static {
        TableType.Public = new TableType("Public", 0);
        TableType.Certified = new TableType("Certified", 1);
        TableType.Personal = new TableType("Personal", 2);
        TableType[] arr_tableType = {TableType.Public, TableType.Certified, TableType.Personal};
        TableType.$VALUES = arr_tableType;
        A.checkNotNullParameter(arr_tableType, "entries");
        TableType.$ENTRIES = new EnumEntriesList(arr_tableType);
        TableType.Companion = new Companion(null);
    }

    private TableType(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return TableType.$ENTRIES;
    }

    public final boolean isCertified() {
        return this == TableType.Certified;
    }

    public final String toRequestModel() {
        String s = this.name().toUpperCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "toUpperCase(...)");
        return s;
    }

    public static TableType valueOf(String s) {
        return (TableType)Enum.valueOf(TableType.class, s);
    }

    public static TableType[] values() {
        return (TableType[])TableType.$VALUES.clone();
    }
}

