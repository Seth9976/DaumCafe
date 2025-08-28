package Xa;

import Qb.m;
import Qb.z;
import Wa.e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import v7.N;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0002/0B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FH\u0016J&\u0010 \u001A\u0004\u0018\u00010\u00062\u0006\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FH\u0016J\u001A\u0010%\u001A\u00020\u001D2\u0006\u0010&\u001A\u00020\u00062\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FH\u0016J\b\u0010\'\u001A\u00020\u001DH\u0002J\b\u0010(\u001A\u00020\u001DH\u0016J\b\u0010)\u001A\u00020\u0018H\u0002J\b\u0010*\u001A\u00020\u001DH\u0002J\b\u0010+\u001A\u00020\u001DH\u0002J\u001C\u0010,\u001A\u00020\u001D2\b\u0010-\u001A\u0004\u0018\u00010\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014H\u0002J\b\u0010.\u001A\u00020\u001DH\u0002R\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001A\u0004\u0018\u00010\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001A\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u00061"}, d2 = {"Lnet/daum/android/cafe/activity/select/fragment/CountSelectFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/select/PushStateCheckable;", "<init>", "()V", "contentView", "Landroid/view/View;", "listview", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lnet/daum/android/cafe/activity/select/fragment/CountSelectListAdapter;", "progressLayout", "Lnet/daum/android/cafe/widget/progressdialog/ProgressLayout;", "errorLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayout;", "headerWrapper", "Landroid/widget/FrameLayout;", "selectedCafe", "Lnet/daum/android/cafe/model/Cafe;", "selectedBoard", "Lnet/daum/android/cafe/model/Board;", "selectedCount", "", "needAlreadyAddedBoards", "", "confirmBtn", "closeBtn", "needPushOffAlert", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "noticePushOff", "setNeedPushOffAlert", "isEnablePush", "initModuleAfterLoadAlreadyDatas", "initModule", "setHeaderData", "cafe", "initArgs", "FragmentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class l extends CafeBaseFragment implements e {
    public static final int $stable = 0;
    public static final i Companion = null;
    public static final String RESULT_FOR_COUNT_SELECT = "RESULT_FOR_COUNT_SELECT";
    public static final String SELECTED_COUNT = "SELECTED_COUNT";
    public View h;
    public RecyclerView i;
    public n j;
    public ProgressLayout k;
    public ErrorLayout l;
    public FrameLayout m;
    public Cafe n;
    public Board o;
    public int p;
    public boolean q;
    public View r;
    public View s;
    public boolean t;
    public static final String u;

    static {
        l.Companion = new i(null);
        l.$stable = 8;
        l.u = l.class.getSimpleName();
    }

    public l() {
        super();
    }

    public static final String access$getTAG$cp() {
        return l.u;
    }

    public final void l() {
        Cafe cafe0 = this.n;
        Board board0 = this.o;
        String s = null;
        View view0 = LayoutInflater.from(this.getContext()).inflate(V0.fragment_searchable_select_header_board_info, null, false);
        View view1 = view0.findViewById(T0.fragment_searchable_select_board_header_cafe_icon);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.ImageView");
        View view2 = view0.findViewById(T0.fragment_searchable_select_board_header_cafe_name);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        View view3 = view0.findViewById(T0.fragment_searchable_select_board_header_board_name);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        m.loadBitmap$default(((ImageView)view1), c.convertImageSize((cafe0 == null ? null : cafe0.getIconImage()), new g(100, 100).stillImage()), z.Companion.getProfileCircleIcon(), null, null, 12, null);
        ((TextView)view2).setText((cafe0 == null ? null : cafe0.getEscapedGrpname()));
        if(board0 != null) {
            s = board0.getName();
        }
        ((TextView)view3).setText(s);
        FrameLayout frameLayout0 = this.m;
        if(frameLayout0 != null) {
            frameLayout0.setVisibility(0);
        }
        FrameLayout frameLayout1 = this.m;
        if(frameLayout1 != null) {
            frameLayout1.removeAllViews();
        }
        FrameLayout frameLayout2 = this.m;
        if(frameLayout2 != null) {
            frameLayout2.addView(view0);
        }
        List list0 = h0.listOf(Arrays.copyOf(new Integer[]{50, 100, 300, 500}, 4));
        int v = list0.indexOf(this.p);
        n n0 = new n();
        this.j = n0;
        n0.setData(list0);
        n n1 = this.j;
        if(n1 != null) {
            if(v < 0) {
                v = 1;
            }
            n1.setSelectedPosition(v);
        }
        RecyclerView recyclerView0 = this.i;
        if(recyclerView0 != null) {
            recyclerView0.setLayoutManager(new LinearLayoutManager(this.getContext()));
        }
        RecyclerView recyclerView1 = this.i;
        if(recyclerView1 != null) {
            recyclerView1.setAdapter(this.j);
        }
        View view4 = this.r;
        if(view4 != null) {
            view4.setOnClickListener(new Xa.g(this, 2));
        }
    }

    public final void m() {
        ErrorLayout errorLayout0 = this.l;
        if(errorLayout0 != null) {
            errorLayout0.hide();
        }
        ProgressLayout progressLayout0 = this.k;
        if(progressLayout0 != null) {
            progressLayout0.show();
        }
        RetrofitManager retrofitManager0 = new RetrofitManager();
        N n0 = v.getCafeApi().getHotplyListSingle();
        A.checkNotNullExpressionValue(n0, "getHotplyListSingle(...)");
        retrofitManager0.subscribe(n0, new h(this, 0), new h(this, 1));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            if(bundle1.containsKey("SelectedCafe")) {
                try {
                    this.n = (Cafe)bundle1.getSerializable("SelectedCafe");
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(bundle1.containsKey("SelectedCafeInBoard")) {
                try {
                    this.o = (Board)bundle1.getSerializable("SelectedCafeInBoard");
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(bundle1.containsKey("SelectedCount")) {
                try {
                    this.p = bundle1.getInt("SelectedCount");
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(bundle1.containsKey("needAlreadyAddedBoards")) {
                try {
                    this.q = bundle1.getBoolean("needAlreadyAddedBoards");
                }
                catch(ClassCastException unused_ex) {
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.h = view0;
        if(view0 == null) {
            this.h = layoutInflater0.inflate(V0.fragment_count_select, viewGroup0, false);
        }
        return this.h;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.s = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_select_btn_close);
        this.r = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_select_btn_confirm);
        View view1 = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_select_info_header);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.m = (FrameLayout)view1;
        View view2 = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_list);
        A.checkNotNull(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.i = (RecyclerView)view2;
        View view3 = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_progress);
        A.checkNotNull(view3, "null cannot be cast to non-null type net.daum.android.cafe.widget.progressdialog.ProgressLayout");
        this.k = (ProgressLayout)view3;
        View view4 = this.h == null ? null : this.h.findViewById(T0.fragment_hotply_count_error_layout);
        A.checkNotNull(view4, "null cannot be cast to non-null type net.daum.android.cafe.widget.errorlayout.ErrorLayout");
        this.l = (ErrorLayout)view4;
        View view5 = this.s;
        if(view5 != null) {
            view5.setOnClickListener(new Xa.g(this, 0));
        }
        ErrorLayout errorLayout0 = this.l;
        if(errorLayout0 != null) {
            errorLayout0.setOnButtonClickListener(new Xa.g(this, 1));
        }
        if(this.q) {
            this.m();
        }
        else {
            this.l();
        }
        if(this.t && (!SettingManager.isPushSetting() || !SettingManager.isPushHotply())) {
            Context context0 = this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            new xd.m(context0, 0, 2, null).setTitle(Z0.HotplyNotiSettingFragment_hotply_alert_not_allow_push).setPositiveButton(Z0.ok, new k()).setCancelable(true).show();  // 初始化器: Lwd/a;-><init>()V
        }
    }

    @Override  // Wa.e
    public void setNeedPushOffAlert() {
        this.t = true;
    }
}

