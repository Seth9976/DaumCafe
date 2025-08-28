package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import db.o;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;
import xd.m;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0017\u0018\u0000 G2\u00020\u0001:\u0004DEFGB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001D\u001A\u00020\u001EH\u0002J&\u0010\u001F\u001A\u0004\u0018\u00010\u001C2\u0006\u0010 \u001A\u00020!2\b\u0010\"\u001A\u0004\u0018\u00010#2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J\u001A\u0010&\u001A\u00020\u001E2\u0006\u0010\'\u001A\u00020\u001C2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J\b\u0010(\u001A\u00020\u001EH\u0002J\b\u0010)\u001A\u00020\u001EH\u0002J\b\u0010*\u001A\u00020\u001EH\u0002J\b\u0010+\u001A\u00020\u001EH\u0002J\b\u0010,\u001A\u00020\u001EH\u0002J\b\u0010-\u001A\u00020\u001EH\u0002J\b\u0010.\u001A\u00020\u001EH\u0002J\b\u0010/\u001A\u00020\u001EH\u0002J\u0006\u00100\u001A\u00020\u001EJ\b\u00101\u001A\u00020\u001EH\u0002J\b\u00102\u001A\u00020\u001EH\u0002J\b\u00103\u001A\u00020\u001EH\u0002J\b\u00104\u001A\u00020\u001EH\u0002J5\u00105\u001A\u00020\u001E2\b\u00106\u001A\u0004\u0018\u0001072\f\u00108\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u00109\u001A\u00020:2\u0006\u0010;\u001A\u00020\u0018H\u0002\u00A2\u0006\u0002\u0010<J+\u0010=\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030>2\f\u00108\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u00109\u001A\u00020:H\u0002\u00A2\u0006\u0002\u0010?J\u0018\u0010@\u001A\u00020\u001E2\u0006\u0010A\u001A\u00020\u00182\u0006\u0010B\u001A\u00020CH\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\b\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\n\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001A\b\u0018\u00010\u0011R\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001A\b\u0018\u00010\u0013R\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001A\b\u0018\u00010\u0015R\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082.\u00A2\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082.\u00A2\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006H"}, d2 = {"Lnet/daum/android/cafe/activity/setting/ReadSettingFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "cafeLayout", "Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "showOriginalImageCheckBox", "Lnet/daum/android/cafe/widget/setting/general/GeneralSettingCheckBoxItemView;", "slideCheckBox", "reduceTitleCheckBox", "boldCheckBox", "articleFontSize", "Lnet/daum/android/cafe/widget/setting/general/GeneralSettingValueItemView;", "commentFontSize", "contentOnlyCheckBox", "articleImageSize", "articleFontSizeChangeListener", "Lnet/daum/android/cafe/activity/setting/ReadSettingFragment$ArticleFontSizeChangeListener;", "commentFontSizeChangeListener", "Lnet/daum/android/cafe/activity/setting/ReadSettingFragment$CommentFontSizeChangeListener;", "articleImageSizeChangeListener", "Lnet/daum/android/cafe/activity/setting/ReadSettingFragment$ArticleImageSizeChangeListener;", "fontSizeList", "", "", "[Ljava/lang/String;", "imageSizeList", "contentView", "Landroid/view/View;", "afterSetContentView", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onClickShowOriginalImage", "onClickReduceTitleSize", "onClickBold", "onClickSlide", "onClickContentOnly", "selectArticleFontSize", "selectCommentFontSize", "selectArticleImageSize", "doAfterViews", "initListener", "setDefaultReadSetting", "initCheckedChangeListener", "settingCheckedChangeListener", "showSelectDialog", "cafeLayoutChangeListener", "Landroid/content/DialogInterface$OnClickListener;", "items", "position", "", "title", "(Landroid/content/DialogInterface$OnClickListener;[Ljava/lang/String;ILjava/lang/String;)V", "getShareAdapter", "Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "([Ljava/lang/String;I)Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "sendSettingChangeLog", "actionType", "changeValue", "", "ArticleFontSizeChangeListener", "CommentFontSizeChangeListener", "ArticleImageSizeChangeListener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class t0 extends CafeBaseFragment {
    public static final int $stable;
    public static final s0 Companion;
    public CafeLayout h;
    public GeneralSettingCheckBoxItemView i;
    public GeneralSettingCheckBoxItemView j;
    public GeneralSettingCheckBoxItemView k;
    public GeneralSettingCheckBoxItemView l;
    public GeneralSettingValueItemView m;
    public GeneralSettingValueItemView n;
    public GeneralSettingCheckBoxItemView o;
    public GeneralSettingValueItemView p;
    public p0 q;
    public r0 r;
    public q0 s;
    public String[] t;
    public String[] u;
    public View v;
    public static final String w;

    static {
        t0.Companion = new s0(null);
        t0.$stable = 8;
        String s = t0.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        t0.w = s;
    }

    public t0() {
        super();
    }

    public static final GeneralSettingValueItemView access$getArticleFontSize$p(t0 t00) {
        return t00.m;
    }

    public static final GeneralSettingValueItemView access$getArticleImageSize$p(t0 t00) {
        return t00.p;
    }

    public static final GeneralSettingValueItemView access$getCommentFontSize$p(t0 t00) {
        return t00.n;
    }

    public static final String[] access$getFontSizeList$p(t0 t00) {
        return t00.t;
    }

    public static final String[] access$getImageSizeList$p(t0 t00) {
        return t00.u;
    }

    public static final String access$getTAG$cp() {
        return t0.w;
    }

    public final void doAfterViews() {
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = this.i;
        if(generalSettingCheckBoxItemView0 != null) {
            generalSettingCheckBoxItemView0.setChecked(SettingManager.isOriginalImageSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.j;
        if(generalSettingCheckBoxItemView1 != null) {
            generalSettingCheckBoxItemView1.setChecked(SettingManager.isSlideArticleSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.k;
        if(generalSettingCheckBoxItemView2 != null) {
            generalSettingCheckBoxItemView2.setChecked(SettingManager.isReduceTitleSizeSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3 = this.l;
        if(generalSettingCheckBoxItemView3 != null) {
            generalSettingCheckBoxItemView3.setChecked(SettingManager.isBoldFontSetting());
        }
        GeneralSettingValueItemView generalSettingValueItemView0 = this.m;
        String[] arr_s = null;
        if(generalSettingValueItemView0 != null) {
            String[] arr_s1 = this.t;
            if(arr_s1 == null) {
                A.throwUninitializedPropertyAccessException("fontSizeList");
                arr_s1 = null;
            }
            generalSettingValueItemView0.setValue(arr_s1[SettingManager.getArticleFontSizeSetting()]);
        }
        GeneralSettingValueItemView generalSettingValueItemView1 = this.n;
        if(generalSettingValueItemView1 != null) {
            String[] arr_s2 = this.t;
            if(arr_s2 == null) {
                A.throwUninitializedPropertyAccessException("fontSizeList");
                arr_s2 = null;
            }
            generalSettingValueItemView1.setValue(arr_s2[SettingManager.getCommentFontSizeSetting()]);
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView4 = this.o;
        if(generalSettingCheckBoxItemView4 != null) {
            generalSettingCheckBoxItemView4.setChecked(SettingManager.isContentOnlySetting());
        }
        GeneralSettingValueItemView generalSettingValueItemView2 = this.p;
        if(generalSettingValueItemView2 != null) {
            String[] arr_s3 = this.u;
            if(arr_s3 == null) {
                A.throwUninitializedPropertyAccessException("imageSizeList");
            }
            else {
                arr_s = arr_s3;
            }
            generalSettingValueItemView2.setValue(arr_s[SettingManager.getArticleImageSize()]);
        }
        this.q = new p0(this);
        this.r = new r0(this);
        this.s = new q0(this);
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView5 = this.i;
        if(generalSettingCheckBoxItemView5 != null) {
            generalSettingCheckBoxItemView5.setOnCheckChanged(new a(8));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView6 = this.j;
        if(generalSettingCheckBoxItemView6 != null) {
            generalSettingCheckBoxItemView6.setOnCheckChanged(new o0(this, 0));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView7 = this.k;
        if(generalSettingCheckBoxItemView7 != null) {
            generalSettingCheckBoxItemView7.setOnCheckChanged(new o0(this, 1));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView8 = this.l;
        if(generalSettingCheckBoxItemView8 != null) {
            generalSettingCheckBoxItemView8.setOnCheckChanged(new o0(this, 2));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView9 = this.o;
        if(generalSettingCheckBoxItemView9 != null) {
            generalSettingCheckBoxItemView9.setOnCheckChanged(new o0(this, 3));
        }
        CafeLayout cafeLayout0 = this.h;
        if(cafeLayout0 != null) {
            cafeLayout0.setOnClickNavigationBarMenuListener(new d(this, 9));
        }
    }

    public final void l(DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s, int v, String s) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        m m0 = new m(context0, 0, 2, null).setTitle(s);
        db.m m1 = new db.m();
        m1.initialize(this.getActivity(), o.getBuilder());
        m1.setItem(arr_s);
        m1.setSelectedPosition(v);
        m0.setAdapter(m1, dialogInterface$OnClickListener0).show();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.v = view0;
        if(view0 == null) {
            this.v = layoutInflater0.inflate(V0.fragment_read_setting, viewGroup0, false);
        }
        return this.v;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        String s = this.requireContext().getResources().getString(Z0.ReadSettingFragment_font_size_big);
        A.checkNotNullExpressionValue(s, "getString(...)");
        String s1 = this.requireContext().getResources().getString(Z0.ReadSettingFragment_font_size_normal);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        String s2 = this.requireContext().getResources().getString(Z0.ReadSettingFragment_font_size_small);
        A.checkNotNullExpressionValue(s2, "getString(...)");
        this.t = new String[]{s, s1, s2};
        String s3 = this.requireContext().getResources().getString(Z0.ReadSettingFragment_image_quailty_high);
        A.checkNotNullExpressionValue(s3, "getString(...)");
        String s4 = this.requireContext().getResources().getString(Z0.ReadSettingFragment_image_quailty_standard);
        A.checkNotNullExpressionValue(s4, "getString(...)");
        this.u = new String[]{s3, s4};
        GeneralSettingValueItemView generalSettingValueItemView0 = null;
        this.j = this.v == null ? null : ((GeneralSettingCheckBoxItemView)this.v.findViewById(T0.view_setting_article_slide));
        this.k = this.v == null ? null : ((GeneralSettingCheckBoxItemView)this.v.findViewById(T0.view_setting_reduce_title_size));
        this.l = this.v == null ? null : ((GeneralSettingCheckBoxItemView)this.v.findViewById(T0.view_setting_article_text_bold));
        this.n = this.v == null ? null : ((GeneralSettingValueItemView)this.v.findViewById(T0.view_setting_comment_font_size));
        this.o = this.v == null ? null : ((GeneralSettingCheckBoxItemView)this.v.findViewById(T0.view_setting_show_content_only));
        this.m = this.v == null ? null : ((GeneralSettingValueItemView)this.v.findViewById(T0.view_setting_article_font_size));
        this.i = this.v == null ? null : ((GeneralSettingCheckBoxItemView)this.v.findViewById(T0.view_setting_show_original_image));
        this.h = this.v == null ? null : ((CafeLayout)this.v.findViewById(T0.cafe_layout));
        View view1 = this.v;
        if(view1 != null) {
            generalSettingValueItemView0 = (GeneralSettingValueItemView)view1.findViewById(T0.view_setting_article_image_size);
        }
        this.p = generalSettingValueItemView0;
        View view2 = this.v;
        if(view2 != null) {
            View view3 = view2.findViewById(T0.view_setting_article_image_size);
            if(view3 != null) {
                view3.setOnClickListener(new n0(this, 4));
            }
        }
        View view4 = this.v;
        if(view4 != null) {
            View view5 = view4.findViewById(T0.view_setting_show_content_only);
            if(view5 != null) {
                view5.setOnClickListener(new n0(this, 5));
            }
        }
        View view6 = this.v;
        if(view6 != null) {
            View view7 = view6.findViewById(T0.view_setting_article_slide);
            if(view7 != null) {
                view7.setOnClickListener(new n0(this, 6));
            }
        }
        View view8 = this.v;
        if(view8 != null) {
            View view9 = view8.findViewById(T0.view_setting_reduce_title_size);
            if(view9 != null) {
                view9.setOnClickListener(new n0(this, 7));
            }
        }
        View view10 = this.v;
        if(view10 != null) {
            View view11 = view10.findViewById(T0.view_setting_article_text_bold);
            if(view11 != null) {
                view11.setOnClickListener(new n0(this, 0));
            }
        }
        View view12 = this.v;
        if(view12 != null) {
            View view13 = view12.findViewById(T0.view_setting_comment_font_size);
            if(view13 != null) {
                view13.setOnClickListener(new n0(this, 1));
            }
        }
        View view14 = this.v;
        if(view14 != null) {
            View view15 = view14.findViewById(T0.view_setting_article_font_size);
            if(view15 != null) {
                view15.setOnClickListener(new n0(this, 2));
            }
        }
        View view16 = this.v;
        if(view16 != null) {
            View view17 = view16.findViewById(T0.view_setting_show_original_image);
            if(view17 != null) {
                view17.setOnClickListener(new n0(this, 3));
            }
        }
        this.doAfterViews();
    }
}

