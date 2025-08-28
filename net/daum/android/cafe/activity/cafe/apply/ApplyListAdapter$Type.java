package net.daum.android.cafe.activity.cafe.apply;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ApplyListAdapter.Type extends Enum {
    private static final ApplyListAdapter.Type[] $VALUES;
    public static final enum ApplyListAdapter.Type ApplyHeader;
    public static final enum ApplyListAdapter.Type ApplyItem;
    public static final enum ApplyListAdapter.Type MoreLoading;

    private static ApplyListAdapter.Type[] $values() [...] // Inlined contents

    static {
        ApplyListAdapter.Type.ApplyHeader = new ApplyListAdapter.Type("ApplyHeader", 0);
        ApplyListAdapter.Type.ApplyItem = new ApplyListAdapter.Type("ApplyItem", 1);
        ApplyListAdapter.Type.MoreLoading = new ApplyListAdapter.Type("MoreLoading", 2);
        ApplyListAdapter.Type.$VALUES = new ApplyListAdapter.Type[]{ApplyListAdapter.Type.ApplyHeader, ApplyListAdapter.Type.ApplyItem, ApplyListAdapter.Type.MoreLoading};
    }

    private ApplyListAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static ApplyListAdapter.Type getType(int v) {
        ApplyListAdapter.Type[] arr_applyListAdapter$Type = ApplyListAdapter.Type.values();
        for(int v1 = 0; v1 < arr_applyListAdapter$Type.length; ++v1) {
            ApplyListAdapter.Type applyListAdapter$Type0 = arr_applyListAdapter$Type[v1];
            if(applyListAdapter$Type0.ordinal() == v) {
                return applyListAdapter$Type0;
            }
        }
        return ApplyListAdapter.Type.ApplyItem;
    }

    public static ApplyListAdapter.Type valueOf(String s) {
        return (ApplyListAdapter.Type)Enum.valueOf(ApplyListAdapter.Type.class, s);
    }

    public static ApplyListAdapter.Type[] values() {
        return (ApplyListAdapter.Type[])ApplyListAdapter.Type.$VALUES.clone();
    }
}

