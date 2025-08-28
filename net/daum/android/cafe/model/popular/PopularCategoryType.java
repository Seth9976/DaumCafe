package net.daum.android.cafe.model.popular;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u0000 \u000F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000FB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "", "index", "", "type", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getIndex", "()I", "getType", "()Ljava/lang/String;", "CATEGORY_DAILY", "CATEGORY_WEEKLY", "CATEGORY_MONTHLY", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCategoryType extends Enum {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tJ\u000E\u0010\n\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\u0005J\u000E\u0010\f\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\u0005J\u0010\u0010\u000E\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\u0005H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCategoryType$Companion;", "", "<init>", "()V", "PAGE_COUNT", "", "byType", "Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "type", "", "byIndex", "index", "byPosition", "position", "getIndexbyPosition", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PopularCategoryType byIndex(int v) {
            for(Object object0: PopularCategoryType.getEntries()) {
                if(((PopularCategoryType)object0).getIndex() == v) {
                    return ((PopularCategoryType)object0) == null ? PopularCategoryType.CATEGORY_DAILY : ((PopularCategoryType)object0);
                }
                if(false) {
                    break;
                }
            }
            return PopularCategoryType.CATEGORY_DAILY;
        }

        public final PopularCategoryType byPosition(int v) {
            return this.byIndex(v % 3);
        }

        public final PopularCategoryType byType(String s) {
            for(Object object0: PopularCategoryType.getEntries()) {
                if(A.areEqual(((PopularCategoryType)object0).getType(), s)) {
                    return ((PopularCategoryType)object0) == null ? PopularCategoryType.CATEGORY_DAILY : ((PopularCategoryType)object0);
                }
                if(false) {
                    break;
                }
            }
            return PopularCategoryType.CATEGORY_DAILY;
        }

        private final int getIndexbyPosition(int v) [...] // Inlined contents
    }

    private static final a $ENTRIES = null;
    private static final PopularCategoryType[] $VALUES = null;
    public static final enum PopularCategoryType CATEGORY_DAILY = null;
    public static final enum PopularCategoryType CATEGORY_MONTHLY = null;
    public static final enum PopularCategoryType CATEGORY_WEEKLY = null;
    public static final Companion Companion = null;
    private static final int PAGE_COUNT = 3;
    private final int index;
    private final String type;

    private static final PopularCategoryType[] $values() [...] // Inlined contents

    static {
        PopularCategoryType.CATEGORY_DAILY = new PopularCategoryType("CATEGORY_DAILY", 0, 0, "daily");
        PopularCategoryType.CATEGORY_WEEKLY = new PopularCategoryType("CATEGORY_WEEKLY", 1, 1, "weekly");
        PopularCategoryType.CATEGORY_MONTHLY = new PopularCategoryType("CATEGORY_MONTHLY", 2, 2, "monthly");
        PopularCategoryType[] arr_popularCategoryType = {PopularCategoryType.CATEGORY_DAILY, PopularCategoryType.CATEGORY_WEEKLY, PopularCategoryType.CATEGORY_MONTHLY};
        PopularCategoryType.$VALUES = arr_popularCategoryType;
        A.checkNotNullParameter(arr_popularCategoryType, "entries");
        PopularCategoryType.$ENTRIES = new EnumEntriesList(arr_popularCategoryType);
        PopularCategoryType.Companion = new Companion(null);
    }

    private PopularCategoryType(String s, int v, int v1, String s1) {
        super(s, v);
        this.index = v1;
        this.type = s1;
    }

    public static a getEntries() {
        return PopularCategoryType.$ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getType() {
        return this.type;
    }

    public static PopularCategoryType valueOf(String s) {
        return (PopularCategoryType)Enum.valueOf(PopularCategoryType.class, s);
    }

    public static PopularCategoryType[] values() {
        return (PopularCategoryType[])PopularCategoryType.$VALUES.clone();
    }
}

