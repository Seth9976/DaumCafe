package net.daum.android.cafe.activity.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010!\u001A\u00020\"H\u0002J3\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020%2\f\u0010&\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E2\u0006\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u001FH\u0002\u00A2\u0006\u0002\u0010*J+\u0010+\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030,2\f\u0010&\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E2\u0006\u0010\'\u001A\u00020(H\u0002\u00A2\u0006\u0002\u0010-J&\u0010.\u001A\u0004\u0018\u00010\u001C2\u0006\u0010/\u001A\u0002002\b\u00101\u001A\u0004\u0018\u0001022\b\u00103\u001A\u0004\u0018\u000104H\u0016J\u001A\u00105\u001A\u00020\"2\u0006\u00106\u001A\u00020\u001C2\b\u00103\u001A\u0004\u0018\u000104H\u0016J\b\u00107\u001A\u00020\"H\u0002J\b\u00108\u001A\u00020\"H\u0002J\b\u00109\u001A\u00020\"H\u0002J\b\u0010:\u001A\u00020\"H\u0002J\u0006\u0010;\u001A\u00020\"J\b\u0010<\u001A\u00020\"H\u0002J\b\u0010=\u001A\u00020\"H\u0002J\b\u0010>\u001A\u00020\"H\u0002R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001C\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u001C\u0010\u0010\u001A\u0004\u0018\u00010\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000FR\u001C\u0010\u0013\u001A\u0004\u0018\u00010\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000FR\u001C\u0010\u0016\u001A\u0004\u0018\u00010\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000FR\u0010\u0010\u0019\u001A\u0004\u0018\u00010\u001AX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010 \u00A8\u0006@"}, d2 = {"Lnet/daum/android/cafe/activity/setting/BoardSettingFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "cafeLayout", "Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "getCafeLayout", "()Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "setCafeLayout", "(Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;)V", "allowPreviewCheckBox", "Lnet/daum/android/cafe/widget/setting/general/GeneralSettingCheckBoxItemView;", "getAllowPreviewCheckBox", "()Lnet/daum/android/cafe/widget/setting/general/GeneralSettingCheckBoxItemView;", "setAllowPreviewCheckBox", "(Lnet/daum/android/cafe/widget/setting/general/GeneralSettingCheckBoxItemView;)V", "hideNotiArticleCheckBox", "getHideNotiArticleCheckBox", "setHideNotiArticleCheckBox", "showBoardCorrectUserLevelCheckBox", "getShowBoardCorrectUserLevelCheckBox", "setShowBoardCorrectUserLevelCheckBox", "hideRecentBoardCheckBox", "getHideRecentBoardCheckBox", "setHideRecentBoardCheckBox", "articleTitleFontSize", "Lnet/daum/android/cafe/widget/setting/general/GeneralSettingValueItemView;", "contentView", "Landroid/view/View;", "fontSizeList", "", "", "[Ljava/lang/String;", "afterSetContentView", "", "showSelectDialog", "cafeLayouthangeListener", "Landroid/content/DialogInterface$OnClickListener;", "items", "position", "", "title", "(Landroid/content/DialogInterface$OnClickListener;[Ljava/lang/String;ILjava/lang/String;)V", "getShareAdapter", "Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "([Ljava/lang/String;I)Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onClickAllowPrrview", "onClickHideNotiArticle", "onClickShowBoardCorrectUserLevel", "onClickRecentBoard", "doAfterViews", "initListener", "setDefaultReadSetting", "settingCheckedChangeListener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class f extends CafeBaseFragment {
    public static final int $stable;
    public static final e Companion;
    public CafeLayout h;
    public GeneralSettingCheckBoxItemView i;
    public GeneralSettingCheckBoxItemView j;
    public GeneralSettingCheckBoxItemView k;
    public GeneralSettingCheckBoxItemView l;
    public GeneralSettingValueItemView m;
    public View n;
    public String[] o;
    public static final String p;

    static {
        f.Companion = new e(null);
        f.$stable = 8;
        String s = f.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        f.p = s;
    }

    public f() {
        super();
    }

    public static final String access$getTAG$cp() {
        return f.p;
    }

    public final void doAfterViews() {
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = this.i;
        if(generalSettingCheckBoxItemView0 != null) {
            generalSettingCheckBoxItemView0.setChecked(SettingManager.isAllowPreviewSetting());
        }
        GeneralSettingValueItemView generalSettingValueItemView0 = this.m;
        if(generalSettingValueItemView0 != null) {
            String[] arr_s = this.o;
            if(arr_s == null) {
                A.throwUninitializedPropertyAccessException("fontSizeList");
                arr_s = null;
            }
            generalSettingValueItemView0.setValue(arr_s[SettingManager.getArticleTitleFontSizeSetting()]);
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.j;
        if(generalSettingCheckBoxItemView1 != null) {
            generalSettingCheckBoxItemView1.setChecked(!SettingManager.isHideNoticeSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.k;
        if(generalSettingCheckBoxItemView2 != null) {
            generalSettingCheckBoxItemView2.setChecked(SettingManager.isReadRolecodeSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3 = this.l;
        if(generalSettingCheckBoxItemView3 != null) {
            generalSettingCheckBoxItemView3.setChecked(SettingManager.isHideRecentBoardSetting());
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView4 = this.i;
        if(generalSettingCheckBoxItemView4 != null) {
            generalSettingCheckBoxItemView4.setOnCheckChanged(new a(0));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView5 = this.j;
        if(generalSettingCheckBoxItemView5 != null) {
            generalSettingCheckBoxItemView5.setOnCheckChanged(new a(1));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView6 = this.k;
        if(generalSettingCheckBoxItemView6 != null) {
            generalSettingCheckBoxItemView6.setOnCheckChanged(new a(2));
        }
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView7 = this.l;
        if(generalSettingCheckBoxItemView7 != null) {
            generalSettingCheckBoxItemView7.setOnCheckChanged(new a(3));
        }
        CafeLayout cafeLayout0 = this.h;
        if(cafeLayout0 != null) {
            cafeLayout0.setOnClickNavigationBarMenuListener(new d(this, 0));
        }
    }

    public final GeneralSettingCheckBoxItemView getAllowPreviewCheckBox() {
        return this.i;
    }

    public final CafeLayout getCafeLayout() {
        return this.h;
    }

    public final GeneralSettingCheckBoxItemView getHideNotiArticleCheckBox() {
        return this.j;
    }

    public final GeneralSettingCheckBoxItemView getHideRecentBoardCheckBox() {
        return this.l;
    }

    public final GeneralSettingCheckBoxItemView getShowBoardCorrectUserLevelCheckBox() {
        return this.k;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.n = view0;
        if(view0 == null) {
            this.n = layoutInflater0.inflate(V0.fragment_board_setting, viewGroup0, false);
        }
        return this.n;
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
        this.o = new String[]{s, s1, s2};
        View view1 = null;
        this.j = this.n == null ? null : ((GeneralSettingCheckBoxItemView)this.n.findViewById(T0.view_setting_hide_noti_article));
        this.i = this.n == null ? null : ((GeneralSettingCheckBoxItemView)this.n.findViewById(T0.view_setting_allow_preview));
        this.m = this.n == null ? null : ((GeneralSettingValueItemView)this.n.findViewById(T0.view_setting_article_title_font_size));
        this.k = this.n == null ? null : ((GeneralSettingCheckBoxItemView)this.n.findViewById(T0.view_setting_show_board_correct_user_level));
        this.h = this.n == null ? null : ((CafeLayout)this.n.findViewById(T0.cafe_layout));
        this.l = this.n == null ? null : ((GeneralSettingCheckBoxItemView)this.n.findViewById(T0.view_setting_hide_recent_board));
        GeneralSettingValueItemView generalSettingValueItemView0 = this.m;
        if(generalSettingValueItemView0 != null) {
            generalSettingValueItemView0.setOnClickListener(new c(this, 0));
        }
        View view2 = this.n == null ? null : this.n.findViewById(T0.view_setting_show_board_correct_user_level);
        if(view2 != null) {
            view2.setOnClickListener(new c(this, 1));
        }
        View view3 = this.n == null ? null : this.n.findViewById(T0.view_setting_hide_noti_article);
        if(view3 != null) {
            view3.setOnClickListener(new c(this, 2));
        }
        View view4 = this.n == null ? null : this.n.findViewById(T0.view_setting_hide_recent_board);
        if(view4 != null) {
            view4.setOnClickListener(new c(this, 3));
        }
        View view5 = this.n;
        if(view5 != null) {
            view1 = view5.findViewById(T0.view_setting_allow_preview);
        }
        if(view1 != null) {
            view1.setOnClickListener(new c(this, 4));
        }
        this.doAfterViews();
    }

    public final void setAllowPreviewCheckBox(GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0) {
        this.i = generalSettingCheckBoxItemView0;
    }

    public final void setCafeLayout(CafeLayout cafeLayout0) {
        this.h = cafeLayout0;
    }

    public final void setHideNotiArticleCheckBox(GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0) {
        this.j = generalSettingCheckBoxItemView0;
    }

    public final void setHideRecentBoardCheckBox(GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0) {
        this.l = generalSettingCheckBoxItemView0;
    }

    public final void setShowBoardCorrectUserLevelCheckBox(GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0) {
        this.k = generalSettingCheckBoxItemView0;
    }
}

