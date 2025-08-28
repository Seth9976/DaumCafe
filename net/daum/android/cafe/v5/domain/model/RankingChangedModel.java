package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "DOWN", "NEUTRAL", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RankingChangedModel extends Enum implements a {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel$Companion;", "", "<init>", "()V", "get", "Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel;", "previousRank", "", "currentRank", "(Ljava/lang/Integer;I)Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final RankingChangedModel get(Integer integer0, int v) {
            if(integer0 == null) {
                return RankingChangedModel.UP;
            }
            if(((int)integer0) > v) {
                return RankingChangedModel.UP;
            }
            return ((int)integer0) >= v ? RankingChangedModel.NEUTRAL : RankingChangedModel.DOWN;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final RankingChangedModel[] $VALUES;
    public static final Companion Companion;
    @c("DOWN")
    public static final enum RankingChangedModel DOWN;
    @c("NEUTRAL")
    public static final enum RankingChangedModel NEUTRAL;
    @c("UP")
    public static final enum RankingChangedModel UP;

    private static final RankingChangedModel[] $values() [...] // Inlined contents

    static {
        RankingChangedModel.UP = new RankingChangedModel("UP", 0);
        RankingChangedModel.DOWN = new RankingChangedModel("DOWN", 1);
        RankingChangedModel.NEUTRAL = new RankingChangedModel("NEUTRAL", 2);
        RankingChangedModel[] arr_rankingChangedModel = {RankingChangedModel.UP, RankingChangedModel.DOWN, RankingChangedModel.NEUTRAL};
        RankingChangedModel.$VALUES = arr_rankingChangedModel;
        A.checkNotNullParameter(arr_rankingChangedModel, "entries");
        RankingChangedModel.$ENTRIES = new EnumEntriesList(arr_rankingChangedModel);
        RankingChangedModel.Companion = new Companion(null);
    }

    private RankingChangedModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return RankingChangedModel.$ENTRIES;
    }

    public static RankingChangedModel valueOf(String s) {
        return (RankingChangedModel)Enum.valueOf(RankingChangedModel.class, s);
    }

    public static RankingChangedModel[] values() {
        return (RankingChangedModel[])RankingChangedModel.$VALUES.clone();
    }
}

