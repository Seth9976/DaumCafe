package net.daum.android.cafe.v5.presentation.model.home;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import net.daum.android.cafe.external.tiara.Layer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;", "", "tiaraLayer", "Lnet/daum/android/cafe/external/tiara/Layer;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/external/tiara/Layer;)V", "getTiaraLayer", "()Lnet/daum/android/cafe/external/tiara/Layer;", "ALL", "CAFE", "CAFE_BOARD", "TABLE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeQuickIconType extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;", "value", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final HomeQuickIconType from(String s) {
            Object object0;
            A.checkNotNullParameter(s, "value");
            try {
                String s1 = s.toUpperCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
                object0 = Result.constructor-impl(HomeQuickIconType.valueOf(s1));
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            HomeQuickIconType homeQuickIconType0 = HomeQuickIconType.ALL;
            if(Result.isFailure-impl(object0)) {
                object0 = homeQuickIconType0;
            }
            return (HomeQuickIconType)object0;
        }
    }

    private static final a $ENTRIES;
    private static final HomeQuickIconType[] $VALUES;
    public static final enum HomeQuickIconType ALL;
    public static final enum HomeQuickIconType CAFE;
    public static final enum HomeQuickIconType CAFE_BOARD;
    public static final Companion Companion;
    public static final enum HomeQuickIconType TABLE;
    private final Layer tiaraLayer;

    private static final HomeQuickIconType[] $values() [...] // Inlined contents

    static {
        HomeQuickIconType.ALL = new HomeQuickIconType("ALL", 0, Layer.tab_all);
        HomeQuickIconType.CAFE = new HomeQuickIconType("CAFE", 1, Layer.tab_cafe);
        HomeQuickIconType.CAFE_BOARD = new HomeQuickIconType("CAFE_BOARD", 2, Layer.tab_board);
        HomeQuickIconType.TABLE = new HomeQuickIconType("TABLE", 3, Layer.tab_table);
        HomeQuickIconType[] arr_homeQuickIconType = {HomeQuickIconType.ALL, HomeQuickIconType.CAFE, HomeQuickIconType.CAFE_BOARD, HomeQuickIconType.TABLE};
        HomeQuickIconType.$VALUES = arr_homeQuickIconType;
        A.checkNotNullParameter(arr_homeQuickIconType, "entries");
        HomeQuickIconType.$ENTRIES = new EnumEntriesList(arr_homeQuickIconType);
        HomeQuickIconType.Companion = new Companion(null);
    }

    private HomeQuickIconType(String s, int v, Layer layer0) {
        super(s, v);
        this.tiaraLayer = layer0;
    }

    public static a getEntries() {
        return HomeQuickIconType.$ENTRIES;
    }

    public final Layer getTiaraLayer() {
        return this.tiaraLayer;
    }

    public static HomeQuickIconType valueOf(String s) {
        return (HomeQuickIconType)Enum.valueOf(HomeQuickIconType.class, s);
    }

    public static HomeQuickIconType[] values() {
        return (HomeQuickIconType[])HomeQuickIconType.$VALUES.clone();
    }
}

