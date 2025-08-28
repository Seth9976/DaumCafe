package net.daum.android.cafe.widget.cafelayout.navigationbar;

import Ib.N2;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.widget.n;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import zd.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+H&JG\u0010,\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020.2\n\b\u0002\u00100\u001A\u0004\u0018\u00010.2\b\b\u0002\u00101\u001A\u00020.2\n\b\u0002\u00102\u001A\u0004\u0018\u00010.H\u0005\u00A2\u0006\u0002\u00103J \u00104\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u00105\u001A\u00020.2\u0006\u0010/\u001A\u00020.H\u0004J1\u00106\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u00105\u001A\u00020.2\u0006\u0010/\u001A\u00020.2\n\b\u0002\u00102\u001A\u0004\u0018\u00010.H\u0004\u00A2\u0006\u0002\u00107J;\u00108\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u00105\u001A\u00020.2\u0006\u0010/\u001A\u00020.2\b\b\u0002\u00109\u001A\u00020.2\n\b\u0002\u00102\u001A\u0004\u0018\u00010.H\u0004\u00A2\u0006\u0002\u0010:J-\u0010;\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\n\b\u0003\u0010<\u001A\u0004\u0018\u00010.2\n\b\u0003\u0010=\u001A\u0004\u0018\u00010.H\u0004\u00A2\u0006\u0002\u0010>J(\u0010B\u001A\u00020C2\u0006\u0010*\u001A\u00020+2\u0006\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u00020E2\u0006\u0010/\u001A\u00020.H\u0004J(\u0010G\u001A\u00020C2\u0006\u0010*\u001A\u00020+2\u0006\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u00020E2\u0006\u0010/\u001A\u00020.H\u0004J8\u0010H\u001A\u00020C2\u0006\u0010*\u001A\u00020+2\u0006\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u00020E2\u0006\u00105\u001A\u00020.2\u0006\u0010/\u001A\u00020.2\u0006\u0010I\u001A\u00020.H\u0002R\u0014\u0010?\u001A\u00020.8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b@\u0010Aj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b\'\u00A8\u0006J"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "", "<init>", "(Ljava/lang/String;I)V", "BACK", "BACK_TRANSPARENT", "DRAFT", "CANCEL", "CANCEL_TRANSPARENT", "CLOSE", "CLOSE_WHITE_ONLY", "CONFIRM", "EDIT", "EDIT_IMG", "FINISH", "CONFIRM_OCAFE", "FINISH_IMG", "FINISH_IMG_TRANSPARENT", "INFO_WHITE_ONLY", "MAKE", "MENU_TRANSPARENT", "MENU", "MORE", "REFRESH", "REPORT", "SAVE_WHITE_ONLY", "COMMENT_SEARCH", "OPEN_SEARCH", "OPEN_SEARCH_WHITE_ONLY", "SUBMIT", "ADD", "FAVORITE", "FAVORITE_WHITE_ONLY", "BOOKMARK", "NOTICE", "NOTICE_SELECTOR", "NOTICE_WHITE_ONLY", "OCAFE_PROFILE", "ALL", "WRITE", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "createImageButton", "drawableResId", "", "stringResid", "customSize", "rightMargin", "tintColorResId", "(Landroid/content/Context;IILjava/lang/Integer;ILjava/lang/Integer;)Landroid/view/View;", "createSquicleProfileImageButton", "drawableResid", "createPointButton", "(Landroid/content/Context;IILjava/lang/Integer;)Landroid/view/View;", "createProgressableButton", "progressResid", "(Landroid/content/Context;IIILjava/lang/Integer;)Landroid/view/View;", "createFavoriteButton", "yesRes", "noRes", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/view/View;", "progressIndicatorColor", "getProgressIndicatorColor", "()I", "createBasicTextButton", "Landroid/widget/TextView;", "width", "", "height", "createApplyTextButton", "createTextButton", "colorResid", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class NavigationButtonIcon extends Enum {
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.ADD", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ADD extends NavigationButtonIcon {
        public ADD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_add, Z0.add, null, 0, Q0.selector_tint_ic_red, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.ALL", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ALL extends NavigationButtonIcon {
        public ALL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_menu, Z0.NavigationBar_string_button_all, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.BACK", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BACK extends NavigationButtonIcon {
        public BACK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_arrow_left, Z0.NavigationBar_string_button_back, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.BACK_TRANSPARENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BACK_TRANSPARENT extends NavigationButtonIcon {
        public BACK_TRANSPARENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_arrow_left, Z0.NavigationBar_string_button_back, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.BOOKMARK", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOOKMARK extends NavigationButtonIcon {
        public BOOKMARK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createProgressableButton$default(this, context0, S0.selector_ic_nav_44_bookmark, Z0.bookmark, 0, Q0.selector_tint_bookmark, 8, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CANCEL", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CANCEL extends NavigationButtonIcon {
        public CANCEL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_close, Z0.close, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CANCEL_TRANSPARENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CANCEL_TRANSPARENT extends NavigationButtonIcon {
        public CANCEL_TRANSPARENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_close, Z0.close, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CLOSE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CLOSE extends NavigationButtonIcon {
        public CLOSE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_close, Z0.close, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CLOSE_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CLOSE_WHITE_ONLY extends NavigationButtonIcon {
        public CLOSE_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_close, Z0.close, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.COMMENT_SEARCH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class COMMENT_SEARCH extends NavigationButtonIcon {
        public COMMENT_SEARCH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_search, Z0.NavigationBar_string_button_comment_search, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CONFIRM", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CONFIRM extends NavigationButtonIcon {
        public CONFIRM(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_confirm, Z0.confirmation, null, 0, Q0.selector_tint_ic_red, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.CONFIRM_OCAFE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CONFIRM_OCAFE extends NavigationButtonIcon {
        public CONFIRM_OCAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_confirm, Z0.confirmation, null, 0, Q0.selector_tint_ic_red, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.DRAFT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DRAFT extends NavigationButtonIcon {
        public DRAFT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createBasicTextButton(context0, 69.330002f, 31.33f, Z0.NavigationBar_string_button_backup);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.EDIT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT extends NavigationButtonIcon {
        public EDIT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createApplyTextButton(context0, 43.330002f, 31.33f, Z0.edit);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.EDIT_IMG", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_IMG extends NavigationButtonIcon {
        public EDIT_IMG(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_delete, Z0.edit, null, 0, Q0.selector_tint_ic_1, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.FAVORITE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FAVORITE extends NavigationButtonIcon {
        public FAVORITE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createFavoriteButton$default(this, context0, null, null, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.FAVORITE_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FAVORITE_WHITE_ONLY extends NavigationButtonIcon {
        public FAVORITE_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createFavoriteButton$default(this, context0, null, S0.ic_nav_44_star_w_off, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.FINISH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FINISH extends NavigationButtonIcon {
        public FINISH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createApplyTextButton(context0, 43.330002f, 31.33f, Z0.NavigationBar_string_button_finish);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.FINISH_IMG", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FINISH_IMG extends NavigationButtonIcon {
        public FINISH_IMG(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_confirm, Z0.confirmation, null, 0, Q0.selector_tint_ic_red, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.FINISH_IMG_TRANSPARENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FINISH_IMG_TRANSPARENT extends NavigationButtonIcon {
        public FINISH_IMG_TRANSPARENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_confirm, Z0.confirmation, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.INFO_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INFO_WHITE_ONLY extends NavigationButtonIcon {
        public INFO_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_info, Z0.NavigationBar_string_button_info, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.MAKE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MAKE extends NavigationButtonIcon {
        public MAKE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_create_cafe, Z0.NavigationBar_string_button_make, null, 0, Q0.selector_tint_ic_red, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.MENU", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MENU extends NavigationButtonIcon {
        public MENU(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_hamburger, Z0.NavigationBar_string_button_menu, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.MENU_TRANSPARENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MENU_TRANSPARENT extends NavigationButtonIcon {
        public MENU_TRANSPARENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_hamburger, Z0.NavigationBar_string_button_menu, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.MORE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MORE extends NavigationButtonIcon {
        public MORE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_more, Z0.more, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.NOTICE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NOTICE extends NavigationButtonIcon {
        public NOTICE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_alarm_off, Z0.NavigationBar_string_button_notice, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.NOTICE_SELECTOR", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NOTICE_SELECTOR extends NavigationButtonIcon {
        public NOTICE_SELECTOR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.selector_ic_nav_44_alarm, Z0.NavigationBar_string_button_notice, null, 0, null, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.NOTICE_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NOTICE_WHITE_ONLY extends NavigationButtonIcon {
        public NOTICE_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_alarm_off, Z0.NavigationBar_string_button_notice, null, 0, Q0.selector_tint_iconlywhite, 24, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.OCAFE_PROFILE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE extends NavigationButtonIcon {
        public OCAFE_PROFILE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createSquicleProfileImageButton(context0, S0.ic_nav_27_table_profile, Z0.NavigationBar_string_button_ocafe_profile);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.OPEN_SEARCH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPEN_SEARCH extends NavigationButtonIcon {
        public OPEN_SEARCH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createPointButton$default(this, context0, S0.ic_nav_44_search, Z0.search, null, 8, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.OPEN_SEARCH_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPEN_SEARCH_WHITE_ONLY extends NavigationButtonIcon {
        public OPEN_SEARCH_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createPointButton(context0, S0.ic_nav_44_search, Z0.search, Q0.selector_tint_iconlywhite);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.REFRESH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class REFRESH extends NavigationButtonIcon {
        public REFRESH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_refresh, Z0.NavigationBar_string_button_refresh, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.REPORT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class REPORT extends NavigationButtonIcon {
        public REPORT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_report, Z0.report, null, 0, null, 56, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.SAVE_WHITE_ONLY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SAVE_WHITE_ONLY extends NavigationButtonIcon {
        public SAVE_WHITE_ONLY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createProgressableButton(context0, S0.ic_nav_44_download, Z0.save, Q0.ic_only_white, Q0.selector_tint_iconlywhite);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.SUBMIT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SUBMIT extends NavigationButtonIcon {
        public SUBMIT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.createBasicTextButton(context0, 43.330002f, 31.33f, Z0.NavigationBar_string_button_submit);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon.WRITE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonIcon;", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class WRITE extends NavigationButtonIcon {
        public WRITE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonIcon
        public View create(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return NavigationButtonIcon.createImageButton$default(this, context0, S0.ic_nav_44_write, Z0.write, null, 0, null, 56, null);
        }
    }

    private static final a $ENTRIES;
    private static final NavigationButtonIcon[] $VALUES;
    public static final enum NavigationButtonIcon ADD;
    public static final enum NavigationButtonIcon ALL;
    public static final enum NavigationButtonIcon BACK;
    public static final enum NavigationButtonIcon BACK_TRANSPARENT;
    public static final enum NavigationButtonIcon BOOKMARK;
    public static final enum NavigationButtonIcon CANCEL;
    public static final enum NavigationButtonIcon CANCEL_TRANSPARENT;
    public static final enum NavigationButtonIcon CLOSE;
    public static final enum NavigationButtonIcon CLOSE_WHITE_ONLY;
    public static final enum NavigationButtonIcon COMMENT_SEARCH;
    public static final enum NavigationButtonIcon CONFIRM;
    public static final enum NavigationButtonIcon CONFIRM_OCAFE;
    public static final enum NavigationButtonIcon DRAFT;
    public static final enum NavigationButtonIcon EDIT;
    public static final enum NavigationButtonIcon EDIT_IMG;
    public static final enum NavigationButtonIcon FAVORITE;
    public static final enum NavigationButtonIcon FAVORITE_WHITE_ONLY;
    public static final enum NavigationButtonIcon FINISH;
    public static final enum NavigationButtonIcon FINISH_IMG;
    public static final enum NavigationButtonIcon FINISH_IMG_TRANSPARENT;
    public static final enum NavigationButtonIcon INFO_WHITE_ONLY;
    public static final enum NavigationButtonIcon MAKE;
    public static final enum NavigationButtonIcon MENU;
    public static final enum NavigationButtonIcon MENU_TRANSPARENT;
    public static final enum NavigationButtonIcon MORE;
    public static final enum NavigationButtonIcon NOTICE;
    public static final enum NavigationButtonIcon NOTICE_SELECTOR;
    public static final enum NavigationButtonIcon NOTICE_WHITE_ONLY;
    public static final enum NavigationButtonIcon OCAFE_PROFILE;
    public static final enum NavigationButtonIcon OPEN_SEARCH;
    public static final enum NavigationButtonIcon OPEN_SEARCH_WHITE_ONLY;
    public static final enum NavigationButtonIcon REFRESH;
    public static final enum NavigationButtonIcon REPORT;
    public static final enum NavigationButtonIcon SAVE_WHITE_ONLY;
    public static final enum NavigationButtonIcon SUBMIT;
    public static final enum NavigationButtonIcon WRITE;

    private static final NavigationButtonIcon[] $values() [...] // Inlined contents

    static {
        NavigationButtonIcon.BACK = new BACK("BACK", 0);
        NavigationButtonIcon.BACK_TRANSPARENT = new BACK_TRANSPARENT("BACK_TRANSPARENT", 1);
        NavigationButtonIcon.DRAFT = new DRAFT("DRAFT", 2);
        NavigationButtonIcon.CANCEL = new CANCEL("CANCEL", 3);
        NavigationButtonIcon.CANCEL_TRANSPARENT = new CANCEL_TRANSPARENT("CANCEL_TRANSPARENT", 4);
        NavigationButtonIcon.CLOSE = new CLOSE("CLOSE", 5);
        NavigationButtonIcon.CLOSE_WHITE_ONLY = new CLOSE_WHITE_ONLY("CLOSE_WHITE_ONLY", 6);
        NavigationButtonIcon.CONFIRM = new CONFIRM("CONFIRM", 7);
        NavigationButtonIcon.EDIT = new EDIT("EDIT", 8);
        NavigationButtonIcon.EDIT_IMG = new EDIT_IMG("EDIT_IMG", 9);
        NavigationButtonIcon.FINISH = new FINISH("FINISH", 10);
        NavigationButtonIcon.CONFIRM_OCAFE = new CONFIRM_OCAFE("CONFIRM_OCAFE", 11);
        NavigationButtonIcon.FINISH_IMG = new FINISH_IMG("FINISH_IMG", 12);
        NavigationButtonIcon.FINISH_IMG_TRANSPARENT = new FINISH_IMG_TRANSPARENT("FINISH_IMG_TRANSPARENT", 13);
        NavigationButtonIcon.INFO_WHITE_ONLY = new INFO_WHITE_ONLY("INFO_WHITE_ONLY", 14);
        NavigationButtonIcon.MAKE = new MAKE("MAKE", 15);
        NavigationButtonIcon.MENU_TRANSPARENT = new MENU_TRANSPARENT("MENU_TRANSPARENT", 16);
        NavigationButtonIcon.MENU = new MENU("MENU", 17);
        NavigationButtonIcon.MORE = new MORE("MORE", 18);
        NavigationButtonIcon.REFRESH = new REFRESH("REFRESH", 19);
        NavigationButtonIcon.REPORT = new REPORT("REPORT", 20);
        NavigationButtonIcon.SAVE_WHITE_ONLY = new SAVE_WHITE_ONLY("SAVE_WHITE_ONLY", 21);
        NavigationButtonIcon.COMMENT_SEARCH = new COMMENT_SEARCH("COMMENT_SEARCH", 22);
        NavigationButtonIcon.OPEN_SEARCH = new OPEN_SEARCH("OPEN_SEARCH", 23);
        NavigationButtonIcon.OPEN_SEARCH_WHITE_ONLY = new OPEN_SEARCH_WHITE_ONLY("OPEN_SEARCH_WHITE_ONLY", 24);
        NavigationButtonIcon.SUBMIT = new SUBMIT("SUBMIT", 25);
        NavigationButtonIcon.ADD = new ADD("ADD", 26);
        NavigationButtonIcon.FAVORITE = new FAVORITE("FAVORITE", 27);
        NavigationButtonIcon.FAVORITE_WHITE_ONLY = new FAVORITE_WHITE_ONLY("FAVORITE_WHITE_ONLY", 28);
        NavigationButtonIcon.BOOKMARK = new BOOKMARK("BOOKMARK", 29);
        NavigationButtonIcon.NOTICE = new NOTICE("NOTICE", 30);
        NavigationButtonIcon.NOTICE_SELECTOR = new NOTICE_SELECTOR("NOTICE_SELECTOR", 0x1F);
        NavigationButtonIcon.NOTICE_WHITE_ONLY = new NOTICE_WHITE_ONLY("NOTICE_WHITE_ONLY", 0x20);
        NavigationButtonIcon.OCAFE_PROFILE = new OCAFE_PROFILE("OCAFE_PROFILE", 33);
        NavigationButtonIcon.ALL = new ALL("ALL", 34);
        NavigationButtonIcon.WRITE = new WRITE("WRITE", 35);
        NavigationButtonIcon[] arr_navigationButtonIcon = {NavigationButtonIcon.BACK, NavigationButtonIcon.BACK_TRANSPARENT, NavigationButtonIcon.DRAFT, NavigationButtonIcon.CANCEL, NavigationButtonIcon.CANCEL_TRANSPARENT, NavigationButtonIcon.CLOSE, NavigationButtonIcon.CLOSE_WHITE_ONLY, NavigationButtonIcon.CONFIRM, NavigationButtonIcon.EDIT, NavigationButtonIcon.EDIT_IMG, NavigationButtonIcon.FINISH, NavigationButtonIcon.CONFIRM_OCAFE, NavigationButtonIcon.FINISH_IMG, NavigationButtonIcon.FINISH_IMG_TRANSPARENT, NavigationButtonIcon.INFO_WHITE_ONLY, NavigationButtonIcon.MAKE, NavigationButtonIcon.MENU_TRANSPARENT, NavigationButtonIcon.MENU, NavigationButtonIcon.MORE, NavigationButtonIcon.REFRESH, NavigationButtonIcon.REPORT, NavigationButtonIcon.SAVE_WHITE_ONLY, NavigationButtonIcon.COMMENT_SEARCH, NavigationButtonIcon.OPEN_SEARCH, NavigationButtonIcon.OPEN_SEARCH_WHITE_ONLY, NavigationButtonIcon.SUBMIT, NavigationButtonIcon.ADD, NavigationButtonIcon.FAVORITE, NavigationButtonIcon.FAVORITE_WHITE_ONLY, NavigationButtonIcon.BOOKMARK, NavigationButtonIcon.NOTICE, NavigationButtonIcon.NOTICE_SELECTOR, NavigationButtonIcon.NOTICE_WHITE_ONLY, NavigationButtonIcon.OCAFE_PROFILE, NavigationButtonIcon.ALL, NavigationButtonIcon.WRITE};
        NavigationButtonIcon.$VALUES = arr_navigationButtonIcon;
        A.checkNotNullParameter(arr_navigationButtonIcon, "entries");
        NavigationButtonIcon.$ENTRIES = new EnumEntriesList(arr_navigationButtonIcon);
    }

    private NavigationButtonIcon(String s, int v) {
        super(s, v);
    }

    public NavigationButtonIcon(String s, int v, s s1) {
        this(s, v);
    }

    public abstract View create(Context arg1);

    public final TextView createApplyTextButton(Context context0, float f, float f1, int v) {
        A.checkNotNullParameter(context0, "context");
        return this.createTextButton(context0, f, f1, S0.rounded_btn_basic, v, Q0.selector_type1_disabled_type5disable);
    }

    public final TextView createBasicTextButton(Context context0, float f, float f1, int v) {
        A.checkNotNullParameter(context0, "context");
        return this.createTextButton(context0, f, f1, S0.rounded_btn_basic, v, Q0.selector_type1_disabled_type5disable);
    }

    public final View createFavoriteButton(Context context0, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(context0, "context");
        View view0 = new FavoriteButton(context0, null, 0, 6, null);
        int v = D.dp2px(44);
        view0.setLayoutParams(new RelativeLayout.LayoutParams(v, v));
        view0.setContentDescription(context0.getString(Z0.favorite));
        ((AppCompatImageButton)view0).setBackgroundResource(S0.ripple_pressed_shape_oval_nav_icon);
        FavoriteButton.setResourceId$default(((FavoriteButton)view0), (integer1 == null ? S0.ic_nav_44_star_off : ((int)integer1)), (integer0 == null ? S0.ic_nav_44_star_on : ((int)integer0)), 0, 4, null);
        return view0;
    }

    public static View createFavoriteButton$default(NavigationButtonIcon navigationButtonIcon0, Context context0, Integer integer0, Integer integer1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFavoriteButton");
        }
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            integer1 = null;
        }
        return navigationButtonIcon0.createFavoriteButton(context0, integer0, integer1);
    }

    public final View createImageButton(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        return NavigationButtonIcon.createImageButton$default(this, context0, v, v1, null, 0, null, 56, null);
    }

    public final View createImageButton(Context context0, int v, int v1, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        return NavigationButtonIcon.createImageButton$default(this, context0, v, v1, integer0, 0, null, 0x30, null);
    }

    public final View createImageButton(Context context0, int v, int v1, Integer integer0, int v2) {
        A.checkNotNullParameter(context0, "context");
        return NavigationButtonIcon.createImageButton$default(this, context0, v, v1, integer0, v2, null, 0x20, null);
    }

    public final View createImageButton(Context context0, int v, int v1, Integer integer0, int v2, Integer integer1) {
        A.checkNotNullParameter(context0, "context");
        View view0 = new ImageView(context0);
        Resources resources0 = context0.getResources();
        int v3 = integer0 == null ? resources0.getDimensionPixelOffset(R0.navigation_bar_button_size) : ((int)integer0);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(v3, v3);
        relativeLayout$LayoutParams0.rightMargin = v2;
        view0.setLayoutParams(relativeLayout$LayoutParams0);
        ((ImageView)view0).setImageResource(v);
        ((ImageView)view0).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        view0.setContentDescription(resources0.getString(v1));
        view0.setBackgroundResource(S0.ripple_pressed_shape_oval_nav_icon);
        if(integer1 != null) {
            n.setImageTintList(((ImageView)view0), resources0.getColorStateList(((int)integer1), null));
        }
        return view0;
    }

    public static View createImageButton$default(NavigationButtonIcon navigationButtonIcon0, Context context0, int v, int v1, Integer integer0, int v2, Integer integer1, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createImageButton");
        }
        if((v3 & 8) != 0) {
            integer0 = null;
        }
        if((v3 & 16) != 0) {
            v2 = 0;
        }
        if((v3 & 0x20) != 0) {
            integer1 = Q0.selector_tint_ic_1;
        }
        return navigationButtonIcon0.createImageButton(context0, v, v1, integer0, v2, integer1);
    }

    public final View createPointButton(Context context0, int v, int v1, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        View view0 = new d(context0, null, 0, 6, null);
        if(!view0.isInEditMode()) {
            ((d)view0).setBadgeColor(this.getProgressIndicatorColor());
        }
        ((d)view0).setBadgeVisible(false);
        Resources resources0 = context0.getResources();
        int v2 = resources0.getDimensionPixelOffset(R0.navigation_bar_button_size);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(v2, v2);
        relativeLayout$LayoutParams0.rightMargin = 0;
        view0.setLayoutParams(relativeLayout$LayoutParams0);
        ((d)view0).setImageResource(v);
        view0.setContentDescription(resources0.getString(v1));
        ((d)view0).setImageScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if(integer0 != null) {
            n.setImageTintList(((d)view0).getButton(), resources0.getColorStateList(((int)integer0), null));
        }
        return view0;
    }

    public static View createPointButton$default(NavigationButtonIcon navigationButtonIcon0, Context context0, int v, int v1, Integer integer0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPointButton");
        }
        if((v2 & 8) != 0) {
            integer0 = Q0.selector_tint_ic_1;
        }
        return navigationButtonIcon0.createPointButton(context0, v, v1, integer0);
    }

    public final View createProgressableButton(Context context0, int v, int v1, int v2, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        Resources resources0 = context0.getResources();
        View view0 = new ProgressableView(context0, null, 0, 6, null);
        int v3 = resources0.getDimensionPixelOffset(R0.navigation_bar_button_size);
        view0.setLayoutParams(new RelativeLayout.LayoutParams(v3, v3));
        view0.setContentDescription(resources0.getString(v1));
        ImageView imageView0 = new ImageView(context0);
        imageView0.setImageResource(v);
        if(integer0 != null) {
            n.setImageTintList(imageView0, resources0.getColorStateList(((int)integer0), null));
        }
        ((ProgressableView)view0).setView(imageView0);
        ((ProgressableView)view0).setProgressColor(v2);
        return view0;
    }

    public static View createProgressableButton$default(NavigationButtonIcon navigationButtonIcon0, Context context0, int v, int v1, int v2, Integer integer0, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createProgressableButton");
        }
        if((v3 & 8) != 0) {
            v2 = navigationButtonIcon0.getProgressIndicatorColor();
        }
        if((v3 & 16) != 0) {
            integer0 = Q0.selector_tint_ic_1;
        }
        return navigationButtonIcon0.createProgressableButton(context0, v, v1, v2, integer0);
    }

    public final View createSquicleProfileImageButton(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        Resources resources0 = context0.getResources();
        N2 n20 = N2.inflate(LayoutInflater.from(context0));
        n20.squircleImage.setImageResource(v);
        n20.getRoot().setContentDescription(resources0.getString(v1));
        int v2 = resources0.getDimensionPixelOffset(R0.navigation_bar_button_size);
        n20.getRoot().setLayoutParams(new RelativeLayout.LayoutParams(v2, v2));
        View view0 = n20.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    private final TextView createTextButton(Context context0, float f, float f1, int v, int v1, int v2) {
        Resources resources0 = context0.getResources();
        TextView textView0 = new TextView(context0);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(((int)TypedValue.applyDimension(1, f, resources0.getDisplayMetrics())), ((int)TypedValue.applyDimension(1, f1, resources0.getDisplayMetrics())));
        int v3 = resources0.getDimensionPixelOffset(R0.navigation_bar_text_button_margin);
        relativeLayout$LayoutParams0.rightMargin = v3;
        relativeLayout$LayoutParams0.leftMargin = v3;
        textView0.setLayoutParams(relativeLayout$LayoutParams0);
        textView0.setBackgroundResource(v);
        textView0.setGravity(17);
        textView0.setText(resources0.getString(v1));
        textView0.setTextColor(context0.getColor(v2));
        textView0.setTextSize(2, 14.0f);
        textView0.setContentDescription(resources0.getString(v1));
        return textView0;
    }

    public static a getEntries() {
        return NavigationButtonIcon.$ENTRIES;
    }

    private final int getProgressIndicatorColor() {
        return Q0.ic_red;
    }

    public static NavigationButtonIcon valueOf(String s) {
        return (NavigationButtonIcon)Enum.valueOf(NavigationButtonIcon.class, s);
    }

    public static NavigationButtonIcon[] values() {
        return (NavigationButtonIcon[])NavigationButtonIcon.$VALUES.clone();
    }
}

