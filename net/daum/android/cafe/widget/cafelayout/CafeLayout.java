package net.daum.android.cafe.widget.cafelayout;

import Q4.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewGroupKt;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;
import net.daum.android.cafe.widget.cafelayout.navigationbar.i;
import net.daum.android.cafe.widget.cafelayout.navigationbar.j;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.c;
import q0.f;
import yd.b;
import zd.a;

@Metadata(d1 = {"\u0000\u00D4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u0012\u00109\u001A\u00020:2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010;\u001A\u00020:2\u0006\u0010<\u001A\u00020=H\u0002J\u0010\u0010>\u001A\u00020:2\u0006\u0010?\u001A\u00020=H\u0002J\u0010\u0010>\u001A\u00020:2\u0006\u0010@\u001A\u00020%H\u0002J\b\u0010A\u001A\u00020:H\u0002J\u0010\u0010B\u001A\u00020:2\u0006\u0010C\u001A\u00020DH\u0016J\b\u0010E\u001A\u00020:H\u0002J\b\u0010F\u001A\u00020.H\u0002J\u0010\u0010G\u001A\u00020:2\b\u0010H\u001A\u0004\u0018\u000101J\u0010\u0010I\u001A\u00020:2\b\u0010H\u001A\u0004\u0018\u000103J\u0010\u0010J\u001A\u00020:2\b\u0010H\u001A\u0004\u0018\u000107J\u0016\u0010L\u001A\u00020:2\u0006\u0010M\u001A\u00020N2\u0006\u0010O\u001A\u00020NJ\u0010\u0010L\u001A\u00020:2\b\u0010P\u001A\u0004\u0018\u00010QJ\u000E\u0010R\u001A\u00020:2\u0006\u0010S\u001A\u00020.J\u0016\u0010T\u001A\u00020:2\u0006\u0010U\u001A\u00020\b2\u0006\u0010V\u001A\u00020.J\b\u0010W\u001A\u00020:H\u0002J\u0006\u0010X\u001A\u00020:J\u0016\u0010Y\u001A\u00020:2\u0006\u0010Z\u001A\u00020[2\u0006\u0010\\\u001A\u00020.J\u000E\u0010`\u001A\u00020:2\u0006\u0010a\u001A\u00020\bJ\u0018\u0010b\u001A\u00020:2\u0006\u0010c\u001A\u00020.2\u0006\u0010d\u001A\u00020.H\u0002J\u000E\u0010f\u001A\u00020:2\u0006\u0010g\u001A\u00020.J\u0016\u0010f\u001A\u00020:2\u0006\u0010g\u001A\u00020.2\u0006\u0010h\u001A\u00020.J\u0006\u0010i\u001A\u00020:J\u0006\u0010j\u001A\u00020:J\u000E\u0010\u001C\u001A\u00020:2\u0006\u0010k\u001A\u00020\u0017J\b\u0010l\u001A\u00020:H\u0002J\b\u0010m\u001A\u00020:H\u0002J\b\u0010n\u001A\u00020:H\u0016J\b\u0010o\u001A\u00020:H\u0016J\u000E\u0010n\u001A\u00020:2\u0006\u0010d\u001A\u00020.J\u000E\u0010o\u001A\u00020:2\u0006\u0010d\u001A\u00020.J$\u0010p\u001A\u0004\u0018\u0001Hq\"\n\b\u0000\u0010q\u0018\u0001*\u00020D2\u0006\u0010r\u001A\u00020sH\u0086\b\u00A2\u0006\u0002\u0010tJ\u0010\u0010u\u001A\u0004\u0018\u00010D2\u0006\u0010r\u001A\u00020sJ\u0006\u0010v\u001A\u00020:J\u000E\u0010w\u001A\u00020:2\u0006\u0010x\u001A\u00020.J\u000E\u0010y\u001A\u00020:2\u0006\u0010z\u001A\u00020\bJ\u0018\u0010y\u001A\u00020:2\u0007\u0010\u0080\u0001\u001A\u00020{2\u0007\u0010\u0081\u0001\u001A\u00020.J\'\u0010\u0082\u0001\u001A\u0004\u0018\u0001Hq\"\n\b\u0000\u0010q\u0018\u0001*\u00020D2\u0007\u0010r\u001A\u00030\u0083\u0001H\u0086\b\u00A2\u0006\u0003\u0010\u0084\u0001J\u0012\u0010\u0085\u0001\u001A\u0004\u0018\u00010D2\u0007\u0010r\u001A\u00030\u0083\u0001J\u0019\u0010\u0086\u0001\u001A\u00020:2\u0007\u0010r\u001A\u00030\u0083\u00012\u0007\u0010\u0087\u0001\u001A\u00020.J\u000F\u0010\u0088\u0001\u001A\u00020:2\u0006\u0010k\u001A\u00020%J\t\u0010\u0089\u0001\u001A\u00020:H\u0002J\t\u0010\u008A\u0001\u001A\u00020:H\u0002J\u0007\u0010\u008B\u0001\u001A\u00020:J\u0012\u0010\u008C\u0001\u001A\u00020:2\u0007\u0010\u008D\u0001\u001A\u00020\bH\u0002J\u0007\u0010\u008E\u0001\u001A\u00020:R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u0013\u0010\u001E\u001A\u0004\u0018\u00010\u001F8F\u00A2\u0006\u0006\u001A\u0004\b \u0010!R\u0010\u0010\"\u001A\u0004\u0018\u00010#X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010&\u001A\u00020%2\u0006\u0010$\u001A\u00020%@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0013\u0010)\u001A\u0004\u0018\u00010*8F\u00A2\u0006\u0006\u001A\u0004\b+\u0010,R\u0014\u0010-\u001A\u00020.8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b-\u0010/R\u0010\u00100\u001A\u0004\u0018\u000101X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u00102\u001A\u0004\u0018\u000103X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u00104\u001A\u000201X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u00105\u001A\u000203X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u00106\u001A\u0004\u0018\u000107X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u00108\u001A\u000207X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010K\u001A\u00020.2\u0006\u0010$\u001A\u00020.@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\bK\u0010/R\u0011\u0010]\u001A\u00020\b8F\u00A2\u0006\u0006\u001A\u0004\b^\u0010_R\u0011\u0010e\u001A\u00020.8F\u00A2\u0006\u0006\u001A\u0004\be\u0010/R$\u0010|\u001A\u00020{2\u0006\u0010$\u001A\u00020{8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b}\u0010~\"\u0004\by\u0010\u007F\u00A8\u0006\u008F\u0001"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarController;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsingToolbarLayout", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "customHeader", "Landroid/widget/LinearLayout;", "customHeaderTopMargin", "Landroid/widget/Space;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "defaultScrollFlags", "navigationBarTemplate", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "navigationBar", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "getNavigationBar", "()Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "setNavigationBar", "(Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;)V", "navigationBarTitleTextView", "Landroid/widget/TextView;", "getNavigationBarTitleTextView", "()Landroid/widget/TextView;", "tabBar", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/CafeSimpleBottomTabBar;", "value", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "currentTabBarTemplate", "getCurrentTabBarTemplate", "()Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBarTemplate;", "subTabBar", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "getSubTabBar", "()Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar;", "isTabBarVisible", "", "()Z", "afterClickNavigationBarMenuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "afterClickNavigationBarTitleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "onClickNavigationBarButtonListener", "onClickNavigationBarTitleListener", "onClickTabBarButtonListener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/sub/SubTabBar$ClickListener;", "onClickTabBarListener", "initNavigationTabBar", "", "initNavigationBar", "navigationTemplateName", "", "initTabBar", "tabBarTemplateName", "tabBarTemplate", "initAccessibility", "onViewAdded", "child", "Landroid/view/View;", "repositionTabBar", "needTabBarPadding", "setOnClickNavigationBarMenuListener", "listener", "setOnClickNavigationBarTitleListener", "setOnClickTabBarButtonListener", "isCollapsed", "addFoldableHeaderOffsetChangedListener", "runnableWhenCollapse", "Ljava/lang/Runnable;", "runnableWhenOpen", "offsetChangeListener", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "setCollapseEnable", "enable", "addAppbarTopPadding", "statusBarHeight", "needAppbarHeightChange", "changeTabbarHeightOveralyContainStatusBar", "setAppBarHeightToWrapContent", "setFoldableHeader", "view", "Lnet/daum/android/cafe/activity/cafe/home/view/common/FoldableFrameLayout;", "isOverlay", "customHeaderHeight", "getCustomHeaderHeight", "()I", "setCollapseModeForCustomHeader", "collapseMode", "expandAppbar", "expanded", "isAnimate", "isExpendedAppbar", "setExpandAppBar", "isExpand", "animate", "overlayNavigationBar", "transparentAppbarLayout", "template", "updateNavigationBar", "removeNavigationBar", "showNavigationBar", "hideNavigationBar", "findNavigationButtonByType", "T", "type", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonType;", "(Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonType;)Landroid/view/View;", "findNavigationButtonByType_Java", "hideNavigationBarWhenEmptyTitle", "setNavigationBarBorderVisible", "isVisible", "setNavigationBarTitle", "titleResId", "", "navigationBarTitle", "getNavigationBarTitle", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "title", "isReplaceFullSpaceToHalfSpace", "findSubTabBarButtonByType", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/TabBarButton$Type;", "(Lnet/daum/android/cafe/widget/cafelayout/tabbar/TabBarButton$Type;)Landroid/view/View;", "findTabBarButtonByType_Java", "setTabBarButtonEnabled", "enabled", "setTabBar", "updateTabBar", "removeTabBar", "showTabBar", "setContentBottomPadding", "bottom", "hideTabBar", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeLayout extends CoordinatorLayout implements j {
    public static final int $stable = 8;
    public final CollapsingToolbarLayout A;
    public final AppBarLayout B;
    public final LinearLayout C;
    public final Space D;
    public final Toolbar E;
    public final int F;
    public NavigationBarTemplate G;
    public i H;
    public a I;
    public SubTabBarTemplate J;
    public e K;
    public g L;
    public final net.daum.android.cafe.v5.presentation.screen.otable.restricted.e M;
    public final yd.a N;
    public c O;
    public final yd.a P;
    public boolean Q;

    public CafeLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        NavigationBarTemplate navigationBarTemplate0 = NavigationBarTemplate.NONE;
        this.G = navigationBarTemplate0;
        this.J = SubTabBarTemplate.NONE;
        net.daum.android.cafe.v5.presentation.screen.otable.restricted.e e0 = new net.daum.android.cafe.v5.presentation.screen.otable.restricted.e(this, 4);
        this.M = e0;
        yd.a a0 = new yd.a(this);
        this.N = a0;
        this.P = new yd.a(this);
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CafeLayout);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        String s = typedArray0.getString(b1.CafeLayout_navigationbar_template);
        String s1 = "";
        if(s == null) {
            s = "";
        }
        if(!this.isInEditMode()) {
            View.inflate(this.getContext(), V0.cafelayout_appbar, this);
            this.C = (LinearLayout)this.findViewById(T0.cafe_layout_appbar_expand_custom_view);
            this.D = (Space)this.findViewById(T0.cafe_layout_appbar_expand_custom_view_navi_margin);
            Toolbar toolbar0 = (Toolbar)this.findViewById(T0.cafe_layout_toolbar);
            toolbar0.setPadding(0, 0, 0, 0);
            toolbar0.setContentInsetsAbsolute(0, 0);
            this.E = toolbar0;
            CollapsingToolbarLayout collapsingToolbarLayout0 = (CollapsingToolbarLayout)this.findViewById(T0.cafe_layout_collapsing_toolbar_layout);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = collapsingToolbarLayout0.getLayoutParams();
            A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            this.F = ((Q4.g)viewGroup$LayoutParams0).getScrollFlags();
            this.A = collapsingToolbarLayout0;
            this.B = (AppBarLayout)this.findViewById(T0.cafe_layout_appbar);
            NavigationBarTemplate navigationBarTemplate1 = NavigationBarTemplate.Companion.getTemplateByName(s);
            this.G = navigationBarTemplate1;
            if(navigationBarTemplate1 != navigationBarTemplate0 && !this.isInEditMode()) {
                NavigationBarTemplate navigationBarTemplate2 = this.G;
                Context context1 = this.getContext();
                A.checkNotNullExpressionValue(context1, "getContext(...)");
                this.H = navigationBarTemplate2.create(context1, e0, a0);
            }
            this.p();
        }
        String s2 = typedArray0.getString(b1.CafeLayout_tabbar_template);
        if(s2 != null) {
            s1 = s2;
        }
        this.o(SubTabBarTemplate.Companion.getTemplateByName(s1));
        typedArray0.recycle();
        Toolbar toolbar1 = this.E;
        if(toolbar1 != null) {
            int v1 = toolbar1.getId();
            LinearLayout linearLayout0 = this.C;
            if(linearLayout0 != null) {
                linearLayout0.setAccessibilityTraversalAfter(v1);
            }
        }
    }

    public CafeLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void addAppbarTopPadding(int v, boolean z) {
        AppBarLayout appBarLayout0 = this.B;
        Toolbar toolbar0 = this.E;
        if(appBarLayout0 != null && toolbar0 != null) {
            int v1 = this.getResources().getDimensionPixelSize(R0.navigation_bar_height);
            if(z) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = appBarLayout0.getLayoutParams();
                if(viewGroup$LayoutParams0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                viewGroup$LayoutParams0.height += v;
                appBarLayout0.setLayoutParams(viewGroup$LayoutParams0);
            }
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = toolbar0.getLayoutParams();
            if(viewGroup$LayoutParams1 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            viewGroup$LayoutParams1.height = v1 + v;
            toolbar0.setLayoutParams(viewGroup$LayoutParams1);
            toolbar0.setPadding(0, v, 0, 0);
        }
    }

    public final void addFoldableHeaderOffsetChangedListener(Q4.i i0) {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            appBarLayout0.addOnOffsetChangedListener(i0);
        }
    }

    public final void addFoldableHeaderOffsetChangedListener(Runnable runnable0, Runnable runnable1) {
        A.checkNotNullParameter(runnable0, "runnableWhenCollapse");
        A.checkNotNullParameter(runnable1, "runnableWhenOpen");
        this.addFoldableHeaderOffsetChangedListener(new b(this, runnable0, runnable1));
    }

    public final View findNavigationButtonByType(NavigationButtonType navigationButtonType0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        i i0 = this.getNavigationBar();
        View view0 = i0 == null ? null : i0.findButtonByType(navigationButtonType0);
        A.reifiedOperationMarker(2, "T");
        return view0;
    }

    public final View findNavigationButtonByType_Java(NavigationButtonType navigationButtonType0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        return this.H == null ? null : this.H.findButtonByType(navigationButtonType0);
    }

    public final View findSubTabBarButtonByType(TabBarButton.Type tabBarButton$Type0) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
        View view0 = e0 == null ? null : e0.findButtonByType(tabBarButton$Type0);
        A.reifiedOperationMarker(2, "T");
        return view0;
    }

    public final View findTabBarButtonByType_Java(TabBarButton.Type tabBarButton$Type0) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
        return e0 == null ? null : e0.findButtonByType(tabBarButton$Type0);
    }

    public final SubTabBarTemplate getCurrentTabBarTemplate() {
        return this.J;
    }

    public final int getCustomHeaderHeight() {
        return this.C == null ? 0 : this.C.getMeasuredHeight();
    }

    public final i getNavigationBar() {
        return this.H;
    }

    public final CharSequence getNavigationBarTitle() {
        TextView textView0 = this.getNavigationBarTitleTextView();
        if(textView0 != null) {
            CharSequence charSequence0 = textView0.getText();
            if(charSequence0 != null) {
                return charSequence0;
            }
        }
        return "";
    }

    public final TextView getNavigationBarTitleTextView() {
        return this.H == null ? null : this.H.getTitleTextView();
    }

    public final net.daum.android.cafe.widget.cafelayout.tabbar.sub.e getSubTabBar() {
        return this.I == null ? null : this.I.getSubTabBar();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.j
    public void hideNavigationBar() {
        this.hideNavigationBar(true);
    }

    public final void hideNavigationBar(boolean z) {
        this.n(false, z);
    }

    public final void hideNavigationBarWhenEmptyTitle() {
        if(this.getNavigationBarTitle().length() == 0) {
            this.hideNavigationBar();
        }
    }

    public final void hideTabBar() {
        if(this.J != SubTabBarTemplate.NONE) {
            net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
            if(e0 != null && e0.getVisibility() == 0) {
                net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e1 = this.getSubTabBar();
                if(e1 != null) {
                    e1.setVisibility(8);
                    this.setContentBottomPadding(0);
                }
            }
        }
    }

    public final boolean isCollapsed() {
        return this.Q;
    }

    public final boolean isExpendedAppbar() {
        if(this.G != NavigationBarTemplate.NONE) {
            return this.B == null ? false : net.daum.android.cafe.extension.b.isExpanded(this.B);
        }
        return false;
    }

    public final void n(boolean z, boolean z1) {
        if(this.G == NavigationBarTemplate.NONE) {
            return;
        }
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            CollapsingToolbarLayout collapsingToolbarLayout0 = this.A;
            if(collapsingToolbarLayout0 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = collapsingToolbarLayout0.getLayoutParams();
                if(viewGroup$LayoutParams0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
                ((Q4.g)viewGroup$LayoutParams0).setScrollFlags((z ? 2 : 8) | 17);
                collapsingToolbarLayout0.setLayoutParams(((Q4.g)viewGroup$LayoutParams0));
            }
            appBarLayout0.setExpanded(z, z1);
        }
    }

    public final void o(SubTabBarTemplate subTabBarTemplate0) {
        this.J = subTabBarTemplate0;
        SubTabBarTemplate subTabBarTemplate1 = SubTabBarTemplate.NONE;
        if(subTabBarTemplate0 == subTabBarTemplate1) {
            return;
        }
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        a a0 = new a(context0, null, 0, 6, null);
        a0.setId(T0.cafe_layout_tabbar_wrapper);
        f f0 = new f(-1, -2);
        f0.gravity = 80;
        a0.setLayoutParams(f0);
        a0.setTabBar(this.J, this.P);
        this.I = a0;
        this.addView(a0);
        if(this.J != subTabBarTemplate1) {
            net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
            if(e0 != null) {
                e0.measure(0, 0);
                this.setContentBottomPadding(e0.getMeasuredHeight());
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
        A.checkNotNullParameter(view0, "child");
        super.onViewAdded(view0);
        a a0 = this.I;
        if(a0 != null) {
            this.bringChildToFront(a0);
        }
        net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
        int v = 0;
        if(e0 != null && e0.getVisibility() == 0) {
            net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e1 = this.getSubTabBar();
            if(e1 != null) {
                v = e1.getMeasuredHeight();
            }
        }
        this.setContentBottomPadding(v);
    }

    public final void overlayNavigationBar() {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            this.bringChildToFront(appBarLayout0);
        }
    }

    public final void p() {
        int v = 8;
        if(this.G == NavigationBarTemplate.NONE) {
            AppBarLayout appBarLayout2 = this.B;
            if(appBarLayout2 != null) {
                appBarLayout2.setVisibility(8);
            }
        }
        else {
            i i0 = this.H;
            if(i0 != null) {
                Toolbar toolbar0 = this.E;
                if(toolbar0 != null) {
                    toolbar0.removeAllViews();
                }
                Toolbar toolbar1 = this.E;
                if(toolbar1 != null) {
                    toolbar1.addView(i0);
                }
                if(i0.useStatusbarPadding()) {
                    AppBarLayout appBarLayout0 = this.B;
                    if(appBarLayout0 != null && this.E != null) {
                        int v1 = this.getResources().getDimensionPixelSize(R0.navigation_bar_height) + z0.getStatusBarHeight();
                        appBarLayout0.getLayoutParams().height = v1;
                        A.checkNotNull(this.E);
                        this.E.getLayoutParams().height = v1;
                    }
                }
                i0.measure(0, 0);
            }
            AppBarLayout appBarLayout1 = this.B;
            if(appBarLayout1 != null) {
                if(this.H != null) {
                    v = 0;
                }
                appBarLayout1.setVisibility(v);
            }
        }
    }

    public final void setAppBarHeightToWrapContent() {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            appBarLayout0.setLayoutParams(new f(-1, -2));
        }
    }

    public final void setCollapseEnable(boolean z) {
        CollapsingToolbarLayout collapsingToolbarLayout0 = this.A;
        if(collapsingToolbarLayout0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = collapsingToolbarLayout0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            }
            ((Q4.g)viewGroup$LayoutParams0).setScrollFlags((z ? this.F : 0));
            collapsingToolbarLayout0.setLayoutParams(((Q4.g)viewGroup$LayoutParams0));
        }
    }

    public final void setCollapseModeForCustomHeader(int v) {
        LinearLayout linearLayout0 = this.C;
        if(linearLayout0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = linearLayout0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            }
            ((l)viewGroup$LayoutParams0).setCollapseMode(v);
            linearLayout0.setLayoutParams(((l)viewGroup$LayoutParams0));
        }
    }

    private final void setContentBottomPadding(int v) {
        for(Object object0: ViewGroupKt.getChildren(this)) {
            View view0 = (View)object0;
            if(view0.getId() != T0.cafe_layout_appbar && view0.getId() != T0.cafe_layout_tabbar_wrapper) {
                view0.setPadding(0, 0, 0, v);
            }
        }
    }

    public final void setExpandAppBar(boolean z) {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            appBarLayout0.setExpanded(z);
        }
    }

    public final void setExpandAppBar(boolean z, boolean z1) {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            appBarLayout0.setExpanded(z, z1);
        }
    }

    public final void setFoldableHeader(w9.c c0, boolean z) {
        A.checkNotNullParameter(c0, "view");
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = appBarLayout0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
            ((f)viewGroup$LayoutParams0).height = -2;
            appBarLayout0.setLayoutParams(((f)viewGroup$LayoutParams0));
        }
        Space space0 = this.D;
        if(space0 != null) {
            space0.setVisibility((z ? 8 : 0));
        }
        LinearLayout linearLayout0 = this.C;
        if(linearLayout0 != null) {
            linearLayout0.setVisibility(0);
        }
        LinearLayout linearLayout1 = this.C;
        if(linearLayout1 != null) {
            linearLayout1.addView(c0);
        }
    }

    public final void setNavigationBar(NavigationBarTemplate navigationBarTemplate0) {
        A.checkNotNullParameter(navigationBarTemplate0, "template");
        Toolbar toolbar0 = this.E;
        if(toolbar0 != null && (this.H == null ? null : this.H.getParent()) == toolbar0) {
            toolbar0.removeView(this.H);
            this.G = NavigationBarTemplate.NONE;
            this.H = null;
        }
        if(navigationBarTemplate0 == NavigationBarTemplate.NONE) {
            return;
        }
        this.G = navigationBarTemplate0;
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        this.H = navigationBarTemplate0.create(context0, this.M, this.N);
        this.p();
    }

    public final void setNavigationBar(i i0) {
        this.H = i0;
    }

    public final void setNavigationBarBorderVisible(boolean z) {
        i i0 = this.H;
        if(i0 != null) {
            i0.setBorderVisible(z);
        }
    }

    public final void setNavigationBarTitle(int v) {
        String s = this.getContext().getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.setNavigationBarTitle(s);
    }

    public final void setNavigationBarTitle(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "value");
        this.setNavigationBarTitle(charSequence0, true);
    }

    public final void setNavigationBarTitle(CharSequence charSequence0, boolean z) {
        A.checkNotNullParameter(charSequence0, "title");
        if(charSequence0.length() > 0) {
            if(z) {
                charSequence0 = z.replaceFullSpaceToHalfSpace(U.fromHtml$default(charSequence0.toString(), null, 1, null).toString());
            }
            TextView textView0 = this.getNavigationBarTitleTextView();
            if(textView0 != null) {
                textView0.setText(charSequence0);
            }
        }
    }

    public final void setOnClickNavigationBarMenuListener(e e0) {
        this.K = e0;
    }

    public final void setOnClickNavigationBarTitleListener(g g0) {
        this.L = g0;
    }

    public final void setOnClickTabBarButtonListener(c c0) {
        this.O = c0;
    }

    public final void setTabBar(SubTabBarTemplate subTabBarTemplate0) {
        A.checkNotNullParameter(subTabBarTemplate0, "template");
        SubTabBarTemplate subTabBarTemplate1 = SubTabBarTemplate.NONE;
        this.J = subTabBarTemplate1;
        a a0 = this.I;
        if(a0 != null) {
            a0.setTemplate(subTabBarTemplate1);
        }
        this.setContentBottomPadding(0);
        if(subTabBarTemplate0 == subTabBarTemplate1) {
            return;
        }
        a a1 = this.I;
        if(a1 == null) {
            this.o(subTabBarTemplate0);
        }
        else {
            this.J = subTabBarTemplate0;
            a1.setTabBar(subTabBarTemplate0, this.P);
            if(this.J != subTabBarTemplate1) {
                net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
                if(e0 != null) {
                    e0.measure(0, 0);
                    this.setContentBottomPadding(e0.getMeasuredHeight());
                }
            }
        }
    }

    public final void setTabBarButtonEnabled(TabBarButton.Type tabBarButton$Type0, boolean z) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
        if(e0 != null) {
            View view0 = e0.findButtonByType(tabBarButton$Type0);
            if(view0 != null) {
                view0.setEnabled(z);
            }
        }
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.j
    public void showNavigationBar() {
        this.showNavigationBar(true);
    }

    public final void showNavigationBar(boolean z) {
        this.n(true, z);
    }

    public final void showTabBar() {
        if(this.J != SubTabBarTemplate.NONE) {
            net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e0 = this.getSubTabBar();
            if(e0 == null || e0.getVisibility() != 0) {
                net.daum.android.cafe.widget.cafelayout.tabbar.sub.e e1 = this.getSubTabBar();
                if(e1 != null) {
                    e1.setVisibility(0);
                    e1.measure(0, 0);
                    this.setContentBottomPadding(e1.getMeasuredHeight());
                }
            }
        }
    }

    public final void transparentAppbarLayout() {
        AppBarLayout appBarLayout0 = this.B;
        if(appBarLayout0 != null) {
            appBarLayout0.setBackgroundResource(Q0.transparent);
        }
    }
}

