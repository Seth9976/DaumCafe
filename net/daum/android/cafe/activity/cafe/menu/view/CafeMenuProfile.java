package net.daum.android.cafe.activity.cafe.menu.view;

import Ea.d;
import Ib.d3;
import O2.e;
import Qb.m;
import Qb.z;
import U7.a;
import android.content.Context;
import android.text.Spanned;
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
import kotlin.text.N;
import n1.c;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.s0;
import net.daum.android.cafe.activity.cafe.w0;
import net.daum.android.cafe.activity.cafe.x0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.model.Member;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001A\u00020\u0015H\u0002J\b\u0010\u0016\u001A\u00020\u0015H\u0002J\b\u0010\u0017\u001A\u00020\u0015H\u0002J\b\u0010\u0018\u001A\u00020\u0015H\u0002J\u000E\u0010\u0019\u001A\u00020\u00152\u0006\u0010\u001A\u001A\u00020\u001BJ\u0016\u0010\u0019\u001A\u00020\u00152\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001DJ\b\u0010\u001F\u001A\u00020\u0015H\u0002J\u0010\u0010 \u001A\u00020\u00152\u0006\u0010\u001E\u001A\u00020\u001DH\u0002J\u0010\u0010!\u001A\u00020\u001D2\u0006\u0010\"\u001A\u00020\u001DH\u0002J\u0006\u0010#\u001A\u00020\u0015R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001A\u0004\u0018\u00010\u0013X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuProfile;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cafeActivityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getCafeActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "cafeActivityViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lnet/daum/android/cafe/databinding/ViewCafeMenuProfileBinding;", "profileGif", "Lcom/bumptech/glide/load/resource/gif/GifDrawable;", "initOnClickListener", "", "onProfileClick", "onEditClick", "onJoinClick", "updateMember", "member", "Lnet/daum/android/cafe/model/Member;", "userName", "", "profileImage", "setContentDescription", "setProfileImage", "setUrlPrefix", "source", "replayProfileGif", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeMenuProfile extends RelativeLayout {
    public static final int $stable = 8;
    public final ViewModelLazy b;
    public final d3 c;
    public e d;

    public CafeMenuProfile(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeMenuProfile(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeMenuProfile(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        net.daum.android.cafe.activity.cafe.menu.view.CafeMenuProfile.special..inlined.viewModels.default.1 cafeMenuProfile$special$$inlined$viewModels$default$10 = new a() {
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
        }, cafeMenuProfile$special$$inlined$viewModels$default$10, new a(((ComponentActivity)context0)) {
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
        d3 d30 = d3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(d30, "inflate(...)");
        this.c = d30;
        A.checkNotNullExpressionValue(d30.profileLayout, "profileLayout");
        net.daum.android.cafe.activity.cafe.menu.view.e e0 = new net.daum.android.cafe.activity.cafe.menu.view.e(this, 0);
        ViewKt.onClick$default(d30.profileLayout, 0L, 0, false, false, false, e0, 0x1F, null);
        A.checkNotNullExpressionValue(d30.joinButton, "joinButton");
        net.daum.android.cafe.activity.cafe.menu.view.e e1 = new net.daum.android.cafe.activity.cafe.menu.view.e(this, 1);
        ViewKt.onClick$default(d30.joinButton, 0L, 0, false, false, false, e1, 0x1F, null);
        A.checkNotNullExpressionValue(d30.editButton, "editButton");
        net.daum.android.cafe.activity.cafe.menu.view.e e2 = new net.daum.android.cafe.activity.cafe.menu.view.e(this, 2);
        ViewKt.onClick$default(d30.editButton, 0L, 0, false, false, false, e2, 0x1F, null);
    }

    public CafeMenuProfile(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static L a(CafeMenuProfile cafeMenuProfile0) {
        cafeMenuProfile0.getCafeActivityViewModel().cafeGoAction(s0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.join_btn, null, null, null, 56, null);
        return L.INSTANCE;
    }

    public static L b(CafeMenuProfile cafeMenuProfile0) {
        cafeMenuProfile0.getCafeActivityViewModel().cafeGoAction(new w0());
        t.click$default(Section.cafe, Page.slide_menu, Layer.member_profile, null, null, null, 56, null);
        return L.INSTANCE;
    }

    public static L c(CafeMenuProfile cafeMenuProfile0) {
        cafeMenuProfile0.getCafeActivityViewModel().cafeGoAction(x0.INSTANCE);
        t.click$default(Section.cafe, Page.slide_menu, Layer.member_edit_btn, null, null, null, 56, null);
        return L.INSTANCE;
    }

    public final void d() {
        CharSequence charSequence0 = this.c.userNameText.getText();
        CharSequence charSequence1 = this.c.roleNameText.getText();
        String s = this.getContext().getString(Z0.view_cafe_menu_profile_content_description, new Object[]{charSequence0, charSequence1});
        this.c.profileLayout.setContentDescription(s);
    }

    private final O getCafeActivityViewModel() {
        return (O)this.b.getValue();
    }

    public final void replayProfileGif() {
        e e0 = this.d;
        if(e0 != null) {
            e0.stop();
            e0.setLoopCount(10);
            e0.start();
        }
    }

    private final void setProfileImage(String s) {
        int v = s.length();
        d3 d30 = this.c;
        if(v > 0) {
            if(N.startsWith$default(s, "//", false, 2, null)) {
                s = "https:" + s;
            }
            A.checkNotNullExpressionValue(d30.profileImage, "profileImage");
            String s1 = ProfileImageType.MEDIUM.getProfileImageUrl(s);
            z z0 = z.Companion.getProfileCircleIcon();
            d d0 = new d(this, 7);
            m.loadImage$default(d30.profileImage, s1, z0, d0, null, null, 24, null);
            return;
        }
        d30.profileImage.setImageResource(S0.img_default_98_cafe_circle);
    }

    public final void updateMember(String s, String s1) {
        A.checkNotNullParameter(s, "userName");
        A.checkNotNullParameter(s1, "profileImage");
        if(s.length() > 0) {
            Spanned spanned0 = U.fromHtml$default(s, null, 1, null);
            this.c.userNameText.setText(spanned0);
        }
        if(s1.length() > 0) {
            this.setProfileImage(s1);
        }
        this.d();
    }

    public final void updateMember(Member member0) {
        A.checkNotNullParameter(member0, "member");
        boolean z = member0.isGuest();
        ViewKt.setVisibleOrGone(this.c.profileLayout, !z);
        boolean z1 = member0.isGuest();
        ViewKt.setVisibleOrGone(this.c.joinLayout, z1);
        String s = member0.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        Spanned spanned0 = U.fromHtml$default(s, null, 1, null);
        this.c.userNameText.setText(spanned0);
        String s1 = member0.getRolename();
        A.checkNotNullExpressionValue(s1, "getRolename(...)");
        Spanned spanned1 = U.fromHtml$default(s1, null, 1, null);
        this.c.roleNameText.setText(spanned1);
        String s2 = member0.getUserProfileImg();
        A.checkNotNullExpressionValue(s2, "getUserProfileImg(...)");
        this.setProfileImage(s2);
        this.d();
    }
}

