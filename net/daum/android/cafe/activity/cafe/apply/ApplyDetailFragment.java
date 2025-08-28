package net.daum.android.cafe.activity.cafe.apply;

import Bb.h;
import Hb.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.N0;
import g9.F;
import g9.f;
import g9.w;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.apply.event.c;
import net.daum.android.cafe.activity.cafe.apply.event.d;
import net.daum.android.cafe.activity.cafe.z0;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public class ApplyDetailFragment extends F implements d {
    public ErrorLayout A;
    public a B;
    public b C;
    public boolean D;
    public final f E;
    public static final String TAG = "ApplyDetailFragment";
    public c applyEventBus;
    public O q;
    public w r;
    public View s;
    public View t;
    public View u;
    public String v;
    public boolean w;
    public CafeLayout x;
    public ApplyDetailHeadView y;
    public ApplyQuestionForm z;

    public ApplyDetailFragment() {
        super();
        this.w = false;
        this.D = false;
        this.E = new f(this);
    }

    public final void m() {
        this.B = v.getApplyBoardApi();
        if(this.C != null && !this.C.isDisposed()) {
            return;
        }
        this.u.setVisibility(0);
        this.C = this.B.getApplyDetail(this.q.getGrpCode(), this.r.getFldId(), this.r.getArticleId()).map(new b9.b(3)).observeOn(y7.c.mainThread()).subscribe(new g9.c(this, 1), new g9.c(this, 2));
        this.D = false;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        this.q = (O)new N0(this.requireActivity()).get(O.class);
        w w0 = (w)new N0(this.requireActivity()).get(w.class);
        this.r = w0;
        w0.update(this.getArguments());
        this.x.setNavigationBarTitle(this.r.getTitle());
        if(this.D) {
            this.m();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.D = true;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        if(this.s == null) {
            this.s = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
            this.s = layoutInflater0.inflate(V0.fragment_apply_detail, viewGroup0, false);
        }
        this.x = (CafeLayout)this.s.findViewById(T0.cafe_layout);
        this.t = this.s.findViewById(T0.fragment_apply_detail_wrap);
        this.y = (ApplyDetailHeadView)this.s.findViewById(T0.fragment_apply_detail_profile_wrap);
        ApplyQuestionForm applyQuestionForm0 = (ApplyQuestionForm)this.s.findViewById(T0.fragment_apply_write_modify_form);
        this.z = applyQuestionForm0;
        applyQuestionForm0.setGalleryPhotoEventListener(this);
        this.u = this.s.findViewById(T0.fragment_apply_detail_progress_layout);
        this.x.setOnClickNavigationBarMenuListener(this.E);
        this.x.setOnClickTabBarButtonListener(new g9.d(this));
        ErrorLayout errorLayout0 = (ErrorLayout)this.s.findViewById(T0.fragment_apply_detail_error_layout);
        this.A = errorLayout0;
        errorLayout0.setOnButtonClickListener(new h(this, 21));
        this.y.setListener(new g9.d(this));
        this.u.setVisibility(8);
        this.A.setVisibility(8);
        this.t.setVisibility(0);
        this.A.hide();
        this.x.showTabBar();
        c.launchWithLifecycle(this.applyEventBus, this, new Ac.c(this, 11));
        return this.s;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        if(!this.C.isDisposed()) {
            this.C.dispose();
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.apply.event.d
    public void onGalleryPhotoEvent(String s, int v) {
        t.click((this.w ? Section.level : Section.apply), Page.article_view, Layer.image_2);
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(new ImageItem(s));
        this.q.cafeGoAction(new z0(arrayList0, v));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
    }
}

