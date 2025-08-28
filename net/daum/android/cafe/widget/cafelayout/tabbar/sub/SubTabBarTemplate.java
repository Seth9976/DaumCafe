package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001A\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "APPLY_MEMBER_CAN_APPLY", "APPLY_MEMBER_TERMINATED", "APPLY_ADMIN_CAN_TERMINATION", "APPLY_ADMIN_TERMINATED", "APPLY_MODIFY", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@f
public abstract class SubTabBarTemplate extends Enum {
    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.APPLY_ADMIN_CAN_TERMINATION", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_ADMIN_CAN_TERMINATION extends SubTabBarTemplate {
        public APPLY_ADMIN_CAN_TERMINATION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            return b.addStretchButton$default(new b(context0, c0), TabBarButton.Type.APPLY_TERMINATED, Z0.TabBar_button_applyboard_apply_admin_close, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.APPLY_ADMIN_TERMINATED", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_ADMIN_TERMINATED extends SubTabBarTemplate {
        public APPLY_ADMIN_TERMINATED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            e e0 = b.addStretchButton$default(new b(context0, c0), TabBarButton.Type.APPLY_TERMINATED, Z0.TabBar_button_applyboard_apply_terminated, null, null, null, 28, null).build();
            View view0 = e0.findButtonByType(TabBarButton.Type.APPLY_TERMINATED);
            if(view0 != null) {
                view0.setEnabled(false);
            }
            return e0;
        }
    }

    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.APPLY_MEMBER_CAN_APPLY", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_MEMBER_CAN_APPLY extends SubTabBarTemplate {
        public APPLY_MEMBER_CAN_APPLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            return b.addStretchButton$default(new b(context0, c0).setBackgroundDrawable(S0.ripple_item_btnred), TabBarButton.Type.APPLY_START, Z0.TabBar_button_applyboard_apply_start, Q0.type_only_white, null, S0.ico_26_hand, 8, null).build();
        }
    }

    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.APPLY_MEMBER_TERMINATED", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_MEMBER_TERMINATED extends SubTabBarTemplate {
        public APPLY_MEMBER_TERMINATED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            e e0 = b.addStretchButton$default(new b(context0, c0).setBackgroundDrawable(S0.ripple_item_btnred), TabBarButton.Type.APPLY_TERMINATED, Z0.TabBar_button_applyboard_apply_terminated, null, null, null, 28, null).build();
            View view0 = e0.findButtonByType(TabBarButton.Type.APPLY_TERMINATED);
            if(view0 != null) {
                view0.setEnabled(false);
            }
            return e0;
        }
    }

    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.APPLY_MODIFY", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_MODIFY extends SubTabBarTemplate {
        public APPLY_MODIFY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            return b.addStretchButton$default(b.addStretchButton$default(new b(context0, c0), TabBarButton.Type.EDIT, Z0.TabBar_button_applyboard_apply_edit, null, null, null, 28, null), TabBarButton.Type.DELETE, Z0.TabBar_button_applyboard_apply_delete, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate.NONE", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "context", "Landroid/content/Context;", "listener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NONE extends SubTabBarTemplate {
        public NONE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate
        public e create(Context context0, c c0) {
            A.checkNotNullParameter(context0, "context");
            return new b(context0, c0).build();
        }
    }

    private static final a $ENTRIES;
    private static final SubTabBarTemplate[] $VALUES;
    public static final enum SubTabBarTemplate APPLY_ADMIN_CAN_TERMINATION;
    public static final enum SubTabBarTemplate APPLY_ADMIN_TERMINATED;
    public static final enum SubTabBarTemplate APPLY_MEMBER_CAN_APPLY;
    public static final enum SubTabBarTemplate APPLY_MEMBER_TERMINATED;
    public static final enum SubTabBarTemplate APPLY_MODIFY;
    public static final net.daum.android.cafe.widget.cafelayout.tabbar.sub.f Companion;
    public static final enum SubTabBarTemplate NONE;

    private static final SubTabBarTemplate[] $values() [...] // Inlined contents

    static {
        SubTabBarTemplate.NONE = new NONE("NONE", 0);
        SubTabBarTemplate.APPLY_MEMBER_CAN_APPLY = new APPLY_MEMBER_CAN_APPLY("APPLY_MEMBER_CAN_APPLY", 1);
        SubTabBarTemplate.APPLY_MEMBER_TERMINATED = new APPLY_MEMBER_TERMINATED("APPLY_MEMBER_TERMINATED", 2);
        SubTabBarTemplate.APPLY_ADMIN_CAN_TERMINATION = new APPLY_ADMIN_CAN_TERMINATION("APPLY_ADMIN_CAN_TERMINATION", 3);
        SubTabBarTemplate.APPLY_ADMIN_TERMINATED = new APPLY_ADMIN_TERMINATED("APPLY_ADMIN_TERMINATED", 4);
        SubTabBarTemplate.APPLY_MODIFY = new APPLY_MODIFY("APPLY_MODIFY", 5);
        SubTabBarTemplate[] arr_subTabBarTemplate = {SubTabBarTemplate.NONE, SubTabBarTemplate.APPLY_MEMBER_CAN_APPLY, SubTabBarTemplate.APPLY_MEMBER_TERMINATED, SubTabBarTemplate.APPLY_ADMIN_CAN_TERMINATION, SubTabBarTemplate.APPLY_ADMIN_TERMINATED, SubTabBarTemplate.APPLY_MODIFY};
        SubTabBarTemplate.$VALUES = arr_subTabBarTemplate;
        A.checkNotNullParameter(arr_subTabBarTemplate, "entries");
        SubTabBarTemplate.$ENTRIES = new EnumEntriesList(arr_subTabBarTemplate);
        SubTabBarTemplate.Companion = new net.daum.android.cafe.widget.cafelayout.tabbar.sub.f(null);
    }

    private SubTabBarTemplate(String s, int v) {
        super(s, v);
    }

    public SubTabBarTemplate(String s, int v, s s1) {
        this(s, v);
    }

    public abstract e create(Context arg1, c arg2);

    public static a getEntries() {
        return SubTabBarTemplate.$ENTRIES;
    }

    public static SubTabBarTemplate valueOf(String s) {
        return (SubTabBarTemplate)Enum.valueOf(SubTabBarTemplate.class, s);
    }

    public static SubTabBarTemplate[] values() {
        return (SubTabBarTemplate[])SubTabBarTemplate.$VALUES.clone();
    }
}

