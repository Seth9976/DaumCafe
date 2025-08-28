package net.daum.android.cafe.schedule.detail.List;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[ScheduleDetailViewSupplyer.Item.values().length];
        g.a = arr_v;
        try {
            arr_v[ScheduleDetailViewSupplyer.Item.Time.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[ScheduleDetailViewSupplyer.Item.LocalTime.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[ScheduleDetailViewSupplyer.Item.Memo.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[ScheduleDetailViewSupplyer.Item.Place.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

