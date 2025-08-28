package net.daum.android.cafe.activity.cafe.menu.view;

import Ib.e3;
import U7.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import n1.c;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.m0;
import net.daum.android.cafe.activity.cafe.o0;
import net.daum.android.cafe.activity.cafe.u0;
import net.daum.android.cafe.activity.cafe.v0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.d0;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0019\u001A\u00020\u0014H\u0002J\b\u0010\u001A\u001A\u00020\u0014H\u0002J\b\u0010\u001B\u001A\u00020\u0014H\u0002J\b\u0010\u001C\u001A\u00020\u0014H\u0002J\b\u0010\u001D\u001A\u00020\u0014H\u0002J\u0006\u0010\u001E\u001A\u00020\u0014J\u001E\u0010\u001F\u001A\u00020\u00142\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020#J\u000E\u0010%\u001A\u00020\u00142\u0006\u0010 \u001A\u00020!R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuTitleBar;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cafeActivityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getCafeActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "cafeActivityViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lnet/daum/android/cafe/databinding/ViewCafeMenuTitlebarBinding;", "onClickClose", "Lkotlin/Function0;", "", "getOnClickClose", "()Lkotlin/jvm/functions/Function0;", "setOnClickClose", "(Lkotlin/jvm/functions/Function0;)V", "initOnClickListener", "onHomeClick", "onChatClick", "onSearchClick", "onManageClick", "sendAccessibilityEventOnCloseButton", "updateCafeOpenChatInfo", "member", "Lnet/daum/android/cafe/model/Member;", "isGuest", "", "isUseChat", "updateMember", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeMenuTitleBar extends RelativeLayout {
    public static final int $stable = 8;
    public final ViewModelLazy b;
    public final e3 c;
    public a d;

    public CafeMenuTitleBar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeMenuTitleBar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeMenuTitleBar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        net.daum.android.cafe.activity.cafe.menu.view.CafeMenuTitleBar.special..inlined.viewModels.default.1 cafeMenuTitleBar$special$$inlined$viewModels$default$10 = new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.b = new ViewModelLazy(G.getOrCreateKotlinClass(O.class), new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, cafeMenuTitleBar$special$$inlined$viewModels$default$10, new a(((ComponentActivity)context0)) {
            final a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        e3 e30 = e3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(e30, "inflate(...)");
        this.c = e30;
        f f0 = new f(this, 0);
        e30.closeButton.setOnClickListener(f0);
        A.checkNotNullExpressionValue(e30.homeButton, "homeButton");
        net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 1);
        ViewKt.onClick$default(e30.homeButton, 0L, 0, false, false, false, a0, 0x1F, null);
        f f1 = new f(this, 1);
        e30.chatButton.setOnClickListener(f1);
        f f2 = new f(this, 2);
        e30.searchButton.setOnClickListener(f2);
        f f3 = new f(this, 3);
        e30.manageButton.setOnClickListener(f3);
    }

    public CafeMenuTitleBar(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static void a(CafeMenuTitleBar cafeMenuTitleBar0) {
        cafeMenuTitleBar0.getCafeActivityViewModel().cafeGoAction(v0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.search_btn, null, null, null, 56, null);
    }

    public static void b(CafeMenuTitleBar cafeMenuTitleBar0) {
        cafeMenuTitleBar0.getCafeActivityViewModel().cafeGoAction(o0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.chat_btn, null, null, null, 56, null);
    }

    public static L c(CafeMenuTitleBar cafeMenuTitleBar0) {
        cafeMenuTitleBar0.getCafeActivityViewModel().cafeGoAction(m0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.home_btn, null, null, null, 56, null);
        return L.INSTANCE;
    }

    public static void d(CafeMenuTitleBar cafeMenuTitleBar0) {
        cafeMenuTitleBar0.getCafeActivityViewModel().cafeGoAction(u0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.management_btn, null, null, null, 56, null);
    }

    private final O getCafeActivityViewModel() {
        return (O)this.b.getValue();
    }

    public final a getOnClickClose() {
        return this.d;
    }

    public final void sendAccessibilityEventOnCloseButton() {
        this.c.closeButton.sendAccessibilityEvent(8);
    }

    public final void setOnClickClose(a a0) {
        this.d = a0;
    }

    public final void updateCafeOpenChatInfo(Member member0, boolean z, boolean z1) {
        A.checkNotNullParameter(member0, "member");
        boolean z2 = z1 && (!z || d0.INSTANCE.hasAdminOrAdminViewPerm(member0));
        ViewKt.setVisibleOrGone(this.c.chatButton, z2);
    }

    public final void updateMember(Member member0) {
        A.checkNotNullParameter(member0, "member");
        boolean z = member0.isAdmin() || d0.INSTANCE.hasAdminOrAdminViewPerm(member0);
        ViewKt.setVisibleOrGone(this.c.manageButton, z);
    }
}

