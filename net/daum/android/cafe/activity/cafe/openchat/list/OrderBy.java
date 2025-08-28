package net.daum.android.cafe.activity.cafe.openchat.list;

import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OrderBy extends Enum {
    private static final OrderBy[] $VALUES;
    public static final enum OrderBy newest;
    private final String query;
    public static final enum OrderBy recommend;
    private final int resId;

    private static OrderBy[] $values() [...] // Inlined contents

    static {
        OrderBy.newest = new OrderBy("newest", 0, "newest", Z0.open_chat_list_order_by_newest);
        OrderBy.recommend = new OrderBy("recommend", 1, "recommend", Z0.open_chat_list_order_by_recommend);
        OrderBy.$VALUES = new OrderBy[]{OrderBy.newest, OrderBy.recommend};
    }

    private OrderBy(String s, int v, String s1, int v1) {
        super(s, v);
        this.query = s1;
        this.resId = v1;
    }

    public String getQuery() {
        return this.query;
    }

    public int getResId() {
        return this.resId;
    }

    public static OrderBy valueOf(String s) {
        return (OrderBy)Enum.valueOf(OrderBy.class, s);
    }

    public static OrderBy[] values() {
        return (OrderBy[])OrderBy.$VALUES.clone();
    }
}

