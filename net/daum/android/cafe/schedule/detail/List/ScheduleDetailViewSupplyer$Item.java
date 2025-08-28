package net.daum.android.cafe.schedule.detail.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class ScheduleDetailViewSupplyer.Item extends Enum {
    private static final ScheduleDetailViewSupplyer.Item[] $VALUES;
    public static final enum ScheduleDetailViewSupplyer.Item LocalTime;
    public static final enum ScheduleDetailViewSupplyer.Item Memo;
    public static final enum ScheduleDetailViewSupplyer.Item Place;
    public static final enum ScheduleDetailViewSupplyer.Item Time;

    private static ScheduleDetailViewSupplyer.Item[] $values() [...] // Inlined contents

    static {
        ScheduleDetailViewSupplyer.Item.Time = new ScheduleDetailViewSupplyer.Item("Time", 0);
        ScheduleDetailViewSupplyer.Item.LocalTime = new ScheduleDetailViewSupplyer.Item("LocalTime", 1);
        ScheduleDetailViewSupplyer.Item.Memo = new ScheduleDetailViewSupplyer.Item("Memo", 2);
        ScheduleDetailViewSupplyer.Item.Place = new ScheduleDetailViewSupplyer.Item("Place", 3);
        ScheduleDetailViewSupplyer.Item.$VALUES = new ScheduleDetailViewSupplyer.Item[]{ScheduleDetailViewSupplyer.Item.Time, ScheduleDetailViewSupplyer.Item.LocalTime, ScheduleDetailViewSupplyer.Item.Memo, ScheduleDetailViewSupplyer.Item.Place};
    }

    private ScheduleDetailViewSupplyer.Item(String s, int v) {
        super(s, v);
    }

    public static ScheduleDetailViewSupplyer.Item valueOf(String s) {
        return (ScheduleDetailViewSupplyer.Item)Enum.valueOf(ScheduleDetailViewSupplyer.Item.class, s);
    }

    public static ScheduleDetailViewSupplyer.Item[] values() {
        return (ScheduleDetailViewSupplyer.Item[])ScheduleDetailViewSupplyer.Item.$VALUES.clone();
    }
}

