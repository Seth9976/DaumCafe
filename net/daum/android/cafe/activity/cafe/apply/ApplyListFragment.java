package net.daum.android.cafe.activity.cafe.apply;

import Bb.h;
import Bd.g;
import Hb.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.N0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import g9.G;
import g9.o;
import g9.p;
import g9.q;
import g9.r;
import g9.w;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Objects;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.apply.event.d;
import net.daum.android.cafe.activity.cafe.apply.event.f;
import net.daum.android.cafe.activity.cafe.f0;
import net.daum.android.cafe.activity.cafe.z0;
import net.daum.android.cafe.db.RecentBoardRepository;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.apply.ApplyHistory;
import net.daum.android.cafe.model.apply.ApplyImage;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import y7.c;

public class ApplyListFragment extends G implements d, f {
    public final a A;
    public b B;
    public final RecentBoardRepository C;
    public boolean D;
    public boolean E;
    public int F;
    public o G;
    public final q H;
    public static boolean I = false;
    public static final int PAGE_LIMIT = 20;
    public static final String TAG = "ApplyListFragment";
    public O q;
    public w r;
    public View s;
    public View t;
    public ProgressLayout u;
    public CafeLayout v;
    public ApplyListHeadView w;
    public TextView x;
    public RecyclerView y;
    public ErrorLayout z;

    public ApplyListFragment() {
        super();
        this.A = v.getApplyBoardApi();
        this.C = new RecentBoardRepository();
        this.D = false;
        this.E = false;
        this.F = 1;
        this.H = new q(this);
    }

    public final String m() {
        String s = this.q.getGrpCode();
        Objects.requireNonNull(s);
        return s;
    }

    public final void n() {
        this.t.setVisibility(0);
        this.z.setVisibility(8);
        this.v.setNavigationBarTitle("");
        this.z.hide();
        this.v.showTabBar();
    }

    public final void o() {
        int v = 0;
        if(this.B != null && !this.B.isDisposed()) {
            return;
        }
        if(this.D && this.z.getVisibility() != 0) {
            this.u.setVisibility(0);
            this.v.hideTabBar();
            this.D = false;
            this.w.open();
        }
        if(this.F > 1) {
            v = this.G.b == null || this.G.b.size() < 2 ? -1 : ((ApplyHistory)this.G.b.get(this.G.b.size() - 1)).getArticleId();
        }
        String s = this.m();
        this.B = this.A.getApplyList(s, this.r.getFldId(), v, 20).map(new b9.b(5)).observeOn(c.mainThread()).subscribe(new p(this, 2), new p(this, 3));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        ApplyListFragment.I = false;
        this.D = true;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        w w0 = (w)new N0(this.requireActivity()).get(w.class);
        this.r = w0;
        w0.update(this.getArguments());
        this.q = (O)new N0(this.requireActivity()).get(O.class);
        View view0 = layoutInflater0.inflate(V0.fragment_apply_list, viewGroup0, false);
        this.s = view0;
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        if(!this.B.isDisposed()) {
            this.B.dispose();
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.apply.event.d
    public void onGalleryPhotoEvent(String s, int v) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.w.getImages()) {
            arrayList0.add(new ImageItem(((ApplyImage)object0).getUrl()));
        }
        t.click((this.E ? Section.level : Section.apply), Page.article_list, Layer.image_3);
        this.q.cafeGoAction(new z0(arrayList0, v));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
    }

    @Override  // net.daum.android.cafe.activity.cafe.apply.event.f
    public void onSelectAnswer(ApplyHistory applyHistory0) {
        t.click((this.E ? Section.level : Section.apply), Page.article_list, Layer.article_title_3);
        this.q.cafeGoAction(new f0(this.r.getFldId(), this.r.getTitle(), applyHistory0.getArticleId()));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        ApplyListHeadView applyListHeadView0 = (ApplyListHeadView)this.s.findViewById(T0.fragment_apply_list_header_view);
        this.w = applyListHeadView0;
        applyListHeadView0.setGalleryPhotoEventListener(this);
        this.y = (RecyclerView)this.s.findViewById(T0.fragment_apply_list_recylerview);
        this.x = (TextView)this.s.findViewById(T0.fragment_apply_list_is_empty);
        this.u = (ProgressLayout)this.s.findViewById(T0.fragment_apply_list_progress_layout);
        CafeLayout cafeLayout0 = (CafeLayout)this.s.findViewById(T0.cafe_layout);
        this.v = cafeLayout0;
        cafeLayout0.setOnClickNavigationBarMenuListener(this.H);
        this.x.setVisibility(8);
        this.v.setOnClickTabBarButtonListener(new g(this, 23));
        this.t = this.s.findViewById(T0.fragment_apply_list_wrap);
        ErrorLayout errorLayout0 = (ErrorLayout)this.s.findViewById(T0.fragment_apply_list_error_layout);
        this.z = errorLayout0;
        errorLayout0.setOnButtonClickListener(new h(this, 23));
        this.n();
        this.u.setVisibility(8);
        o o0 = new o(this.getContext(), this);
        this.G = o0;
        o0.setMoreListener(new r(this));
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.s.getContext(), 1, false);
        this.y.setLayoutManager(linearLayoutManager0);
        this.y.setAdapter(this.G);
        this.F = 1;
        this.o();
    }

    public final void p(ErrorLayoutType errorLayoutType0) {
        this.u.setVisibility(8);
        this.t.setVisibility(8);
        this.z.setVisibility(0);
        this.v.setNavigationBarTitle(this.r.getTitle());
        this.z.show(errorLayoutType0);
        this.v.hideTabBar();
    }
}

