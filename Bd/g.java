package bd;

import net.daum.android.cafe.v5.domain.model.RankingChangedModel;
import net.daum.android.cafe.v5.presentation.model.TableType;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[TableType.values().length];
        try {
            arr_v[TableType.Certified.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[RankingChangedModel.values().length];
        try {
            arr_v1[RankingChangedModel.UP.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[RankingChangedModel.DOWN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[RankingChangedModel.NEUTRAL.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$1 = arr_v1;
    }
}

