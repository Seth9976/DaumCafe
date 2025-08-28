package net.daum.android.cafe.activity.write.article;

import net.daum.android.cafe.activity.write.article.data.LoadingStatus;
import net.daum.android.cafe.activity.write.article.data.NotValidCause;

public abstract class t {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        int[] arr_v = new int[LoadingStatus.values().length];
        try {
            arr_v[LoadingStatus.Loading.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.End.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[NotValidCause.values().length];
        try {
            arr_v1[NotValidCause.EmptyBoard.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[NotValidCause.EmptySubject.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[NotValidCause.LoadFailNecessaryInfo.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[DraftEvent.values().length];
        try {
            arr_v2[DraftEvent.Success.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$2 = arr_v2;
    }
}

