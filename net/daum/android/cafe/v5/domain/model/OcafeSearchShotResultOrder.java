package net.daum.android.cafe.v5.domain.model;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import net.daum.android.cafe.v5.domain.base.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "", "<init>", "(Ljava/lang/String;I)V", "RECENCY", "COMMENT", "RECOMMEND", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchShotResultOrder extends Enum implements b {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u0018\u0010\b\u001A\u00020\u00052\b\u0010\t\u001A\u0004\u0018\u00010\n2\u0006\u0010\u000B\u001A\u00020\u0005¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder$Companion;", "", "<init>", "()V", "get", "Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;", "ordinal", "", "valueOfOrDefault", "value", "", "default", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OcafeSearchShotResultOrder get(int v) {
            return OcafeSearchShotResultOrder.values()[v];
        }

        public final OcafeSearchShotResultOrder valueOfOrDefault(String s, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
            Object object0;
            A.checkNotNullParameter(ocafeSearchShotResultOrder0, "default");
            if(s != null) {
                try {
                    String s1 = s.toUpperCase(Locale.ROOT);
                    A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
                    object0 = Result.constructor-impl(OcafeSearchShotResultOrder.valueOf(s1));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                if(Result.isFailure-impl(object0)) {
                    object0 = ocafeSearchShotResultOrder0;
                }
                return ((OcafeSearchShotResultOrder)object0) == null ? ocafeSearchShotResultOrder0 : ((OcafeSearchShotResultOrder)object0);
            }
            return ocafeSearchShotResultOrder0;
        }
    }

    private static final a $ENTRIES;
    private static final OcafeSearchShotResultOrder[] $VALUES;
    public static final enum OcafeSearchShotResultOrder COMMENT;
    public static final Companion Companion;
    public static final enum OcafeSearchShotResultOrder RECENCY;
    public static final enum OcafeSearchShotResultOrder RECOMMEND;

    private static final OcafeSearchShotResultOrder[] $values() [...] // Inlined contents

    static {
        OcafeSearchShotResultOrder.RECENCY = new OcafeSearchShotResultOrder("RECENCY", 0);
        OcafeSearchShotResultOrder.COMMENT = new OcafeSearchShotResultOrder("COMMENT", 1);
        OcafeSearchShotResultOrder.RECOMMEND = new OcafeSearchShotResultOrder("RECOMMEND", 2);
        OcafeSearchShotResultOrder[] arr_ocafeSearchShotResultOrder = {OcafeSearchShotResultOrder.RECENCY, OcafeSearchShotResultOrder.COMMENT, OcafeSearchShotResultOrder.RECOMMEND};
        OcafeSearchShotResultOrder.$VALUES = arr_ocafeSearchShotResultOrder;
        A.checkNotNullParameter(arr_ocafeSearchShotResultOrder, "entries");
        OcafeSearchShotResultOrder.$ENTRIES = new EnumEntriesList(arr_ocafeSearchShotResultOrder);
        OcafeSearchShotResultOrder.Companion = new Companion(null);
    }

    private OcafeSearchShotResultOrder(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OcafeSearchShotResultOrder.$ENTRIES;
    }

    public static OcafeSearchShotResultOrder valueOf(String s) {
        return (OcafeSearchShotResultOrder)Enum.valueOf(OcafeSearchShotResultOrder.class, s);
    }

    public static OcafeSearchShotResultOrder[] values() {
        return (OcafeSearchShotResultOrder[])OcafeSearchShotResultOrder.$VALUES.clone();
    }
}

