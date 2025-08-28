package net.daum.android.cafe;

import Dc.c;
import Dc.k;
import androidx.lifecycle.r0;
import cc.d;
import com.google.common.collect.ImmutableMap;
import dagger.internal.a;
import dagger.internal.e;
import dagger.internal.h;
import java.util.Map;
import net.daum.android.cafe.activity.articleview.article.J;
import net.daum.android.cafe.activity.articleview.article.common.q;
import net.daum.android.cafe.activity.cafe.S;
import net.daum.android.cafe.activity.cafe.articlelist.A;
import net.daum.android.cafe.activity.cafe.home.base.m;
import net.daum.android.cafe.activity.comment.v0;
import net.daum.android.cafe.activity.init.f;
import net.daum.android.cafe.activity.myfeed.bookmark.E;
import net.daum.android.cafe.activity.myfeed.o;
import net.daum.android.cafe.activity.notice.I;
import net.daum.android.cafe.activity.notice.cafeaction.r;
import net.daum.android.cafe.activity.notice.chat.v;
import net.daum.android.cafe.activity.notice.ocafe.p;
import net.daum.android.cafe.activity.search.l;
import net.daum.android.cafe.activity.search.result.name.x;
import net.daum.android.cafe.activity.setting.Q0;
import net.daum.android.cafe.activity.write.article.O;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.util.U;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;
import net.daum.android.cafe.v5.domain.usecase.readunread.g;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetCafeTenthUploadFlowUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase;
import net.daum.android.cafe.v5.presentation.screen.home.H;
import net.daum.android.cafe.v5.presentation.screen.ocafe.M;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.i;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.f0;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.j0;
import net.daum.android.cafe.v5.presentation.screen.otable.details.z;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.y;
import net.daum.android.cafe.v5.presentation.screen.otable.home.s;
import net.daum.android.cafe.v5.presentation.screen.otable.j;
import net.daum.android.cafe.v5.presentation.screen.otable.post.D0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.a0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.u;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.t;
import net.daum.android.cafe.v5.presentation.screen.otable.write.G;
import vb.b;

public final class h0 extends J0 {
    public final g0 A;
    public final e A0;
    public final g0 B;
    public final e B0;
    public final g0 C;
    public final e C0;
    public final g0 D;
    public final e D0;
    public final g0 E;
    public final e E0;
    public final g0 F;
    public final e F0;
    public final g0 G;
    public final e G0;
    public final g0 H;
    public final e H0;
    public final g0 I;
    public final e I0;
    public final g0 J;
    public final e J0;
    public final g0 K;
    public final e K0;
    public final g0 L;
    public final e L0;
    public final g0 M;
    public final e M0;
    public final g0 N;
    public final e N0;
    public final e O;
    public final e O0;
    public final g0 P;
    public final e P0;
    public final e Q;
    public final e Q0;
    public final g0 R;
    public final e R0;
    public final g0 S;
    public final g0 T;
    public final g0 U;
    public final g0 V;
    public final g0 W;
    public final g0 X;
    public final g0 Y;
    public final g0 Z;
    public final r0 a;
    public final e a0;
    public final F b;
    public final g0 b0;
    public final g0 c;
    public final g0 c0;
    public final g0 d;
    public final g0 d0;
    public final g0 e;
    public final g0 e0;
    public final e f;
    public final g0 f0;
    public final g0 g;
    public final g0 g0;
    public final g0 h;
    public final g0 h0;
    public final g0 i;
    public final g0 i0;
    public final g0 j;
    public final g0 j0;
    public final e k;
    public final g0 k0;
    public final g0 l;
    public final g0 l0;
    public final e m;
    public final g0 m0;
    public final e n;
    public final g0 n0;
    public final g0 o;
    public final g0 o0;
    public final g0 p;
    public final g0 p0;
    public final e q;
    public final e q0;
    public final g0 r;
    public final g0 r0;
    public final g0 s;
    public final e s0;
    public final g0 t;
    public final e t0;
    public final g0 u;
    public final e u0;
    public final g0 v;
    public final e v0;
    public final e w;
    public final e w0;
    public final g0 x;
    public final e x0;
    public final e y;
    public final e y0;
    public final g0 z;
    public final e z0;

    public h0(F f0, n n0, r0 r00) {
        super();
        this.b = f0;
        this.a = r00;
        this.c = new g0(f0, this, 0);
        this.d = new g0(f0, this, 1);
        this.e = new g0(f0, this, 2);
        this.f = a.provider(new g0(f0, this, 4));
        this.g = new g0(f0, this, 3);
        this.h = new g0(f0, this, 5);
        this.i = new g0(f0, this, 6);
        this.j = new g0(f0, this, 7);
        this.k = a.provider(new g0(f0, this, 9));
        this.l = new g0(f0, this, 8);
        this.m = a.provider(new g0(f0, this, 12));
        this.n = a.provider(new g0(f0, this, 11));
        this.o = new g0(f0, this, 10);
        this.p = new g0(f0, this, 13);
        this.q = a.provider(new g0(f0, this, 15));
        this.r = new g0(f0, this, 14);
        this.s = new g0(f0, this, 16);
        this.t = new g0(f0, this, 17);
        this.u = new g0(f0, this, 18);
        this.v = new g0(f0, this, 19);
        this.w = a.provider(new g0(f0, this, 21));
        this.x = new g0(f0, this, 20);
        this.y = a.provider(new g0(f0, this, 23));
        this.z = new g0(f0, this, 22);
        this.A = new g0(f0, this, 24);
        this.B = new g0(f0, this, 25);
        this.C = new g0(f0, this, 26);
        this.D = new g0(f0, this, 27);
        this.E = new g0(f0, this, 28);
        this.F = new g0(f0, this, 29);
        this.G = new g0(f0, this, 30);
        this.H = new g0(f0, this, 0x1F);
        this.I = new g0(f0, this, 0x20);
        this.J = new g0(f0, this, 33);
        this.K = new g0(f0, this, 34);
        this.L = new g0(f0, this, 35);
        this.M = new g0(f0, this, 36);
        this.N = new g0(f0, this, 37);
        this.O = a.provider(new g0(f0, this, 39));
        this.P = new g0(f0, this, 38);
        this.Q = a.provider(new g0(f0, this, 41));
        this.R = new g0(f0, this, 40);
        this.S = new g0(f0, this, 42);
        this.T = new g0(f0, this, 43);
        this.U = new g0(f0, this, 44);
        this.V = new g0(f0, this, 45);
        this.W = new g0(f0, this, 46);
        this.X = new g0(f0, this, 0x2F);
        this.Y = new g0(f0, this, 0x30);
        this.Z = new g0(f0, this, 49);
        this.a0 = a.provider(new g0(f0, this, 51));
        this.b0 = new g0(f0, this, 50);
        this.c0 = new g0(f0, this, 52);
        this.d0 = new g0(f0, this, 53);
        this.e0 = new g0(f0, this, 54);
        this.f0 = new g0(f0, this, 55);
        this.g0 = new g0(f0, this, 56);
        this.h0 = new g0(f0, this, 57);
        this.i0 = new g0(f0, this, 58);
        this.j0 = new g0(f0, this, 59);
        this.k0 = new g0(f0, this, 60);
        this.l0 = new g0(f0, this, 61);
        this.m0 = new g0(f0, this, 62);
        this.n0 = new g0(f0, this, 0x3F);
        this.o0 = new g0(f0, this, 0x40);
        this.p0 = new g0(f0, this, 65);
        this.q0 = a.provider(new g0(f0, this, 67));
        this.r0 = new g0(f0, this, 66);
        this.s0 = h.provider(new g0(f0, this, 68));
        this.t0 = a.provider(new g0(f0, this, 70));
        this.u0 = h.provider(new g0(f0, this, 69));
        this.v0 = a.provider(new g0(f0, this, 72));
        this.w0 = h.provider(new g0(f0, this, 71));
        this.x0 = h.provider(new g0(f0, this, 73));
        this.y0 = h.provider(new g0(f0, this, 74));
        this.z0 = h.provider(new g0(f0, this, 75));
        this.A0 = a.provider(new g0(f0, this, 77));
        this.B0 = h.provider(new g0(f0, this, 76));
        this.C0 = h.provider(new g0(f0, this, 78));
        this.D0 = h.provider(new g0(f0, this, 0x4F));
        this.E0 = h.provider(new g0(f0, this, 80));
        this.F0 = h.provider(new g0(f0, this, 81));
        this.G0 = h.provider(new g0(f0, this, 82));
        this.H0 = h.provider(new g0(f0, this, 83));
        this.I0 = a.provider(new g0(f0, this, 85));
        this.J0 = h.provider(new g0(f0, this, 84));
        this.K0 = h.provider(new g0(f0, this, 86));
        this.L0 = h.provider(new g0(f0, this, 87));
        this.M0 = h.provider(new g0(f0, this, 88));
        this.N0 = h.provider(new g0(f0, this, 89));
        this.O0 = h.provider(new g0(f0, this, 90));
        this.P0 = h.provider(new g0(f0, this, 91));
        this.Q0 = h.provider(new g0(f0, this, 92));
        this.R0 = h.provider(new g0(f0, this, 93));
    }

    public final CafeApiCoroutineConverter a() {
        return new CafeApiCoroutineConverter(((RetrofitManager)this.b.Q.get()));
    }

    public final d b() {
        return new d(((net.daum.android.cafe.feature.login.domain.repository.a)this.b.i.get()));
    }

    public final GetUserSideMenuUseCase c() {
        return new GetUserSideMenuUseCase(((Dc.h)this.m.get()), ((OcafeUserStatusController)this.b.w.get()));
    }

    public final KeFilesUploadUseCase d() {
        return new KeFilesUploadUseCase(((b)this.b.B.get()), ((U)this.b.K.get()), new net.daum.android.cafe.v5.domain.usecase.upload.keditor.a(((Dc.d)this.t0.get()), new GetCafeTenthUploadFlowUseCase(((Dc.d)this.t0.get())), new GetCafeUploadArticleVideoUploadFlowUseCase(((Dc.d)this.t0.get()))), new net.daum.android.cafe.v5.domain.usecase.upload.keditor.e(((k)this.b.A.get()), new GetOtableTenthUploadFlowUseCase(((k)this.b.A.get())), new GetOtableUploadPostVideoFlowUseCase(((k)this.b.A.get()))));
    }

    public final o e() {
        return new o(((net.daum.android.cafe.activity.d)this.b.P.get()));
    }

    public final net.daum.android.cafe.v5.domain.usecase.block.h f() {
        return new net.daum.android.cafe.v5.domain.usecase.block.h(((Dc.h)this.m.get()));
    }

    public final net.daum.android.cafe.activity.popular.read.d g() {
        return new net.daum.android.cafe.activity.popular.read.d(new net.daum.android.cafe.v5.domain.usecase.readunread.a(((c)this.f.get())), new g(((c)this.f.get())), new net.daum.android.cafe.v5.domain.usecase.readunread.b(((c)this.f.get())), new net.daum.android.cafe.v5.domain.usecase.readunread.e(((c)this.f.get())));
    }

    @Override  // net.daum.android.cafe.J0
    public Map getHiltViewModelAssistedMap() {
        return dagger.internal.c.of(ImmutableMap.builderWithExpectedSize(22).put(J.lazyClassKeyName, this.s0.get()).put(O.lazyClassKeyName, this.u0.get()).put(net.daum.android.cafe.activity.notice.cafeaction.o.lazyClassKeyName, this.w0.get()).put(v.lazyClassKeyName, this.x0.get()).put(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.n.lazyClassKeyName, this.y0.get()).put(t.lazyClassKeyName, this.z0.get()).put(f0.lazyClassKeyName, this.B0.get()).put(net.daum.android.cafe.v5.presentation.screen.otable.details.o.lazyClassKeyName, this.C0.get()).put(s.lazyClassKeyName, this.D0.get()).put(Q.lazyClassKeyName, this.E0.get()).put(net.daum.android.cafe.v5.presentation.screen.otable.details.modify.n.lazyClassKeyName, this.F0.get()).put(y.lazyClassKeyName, this.G0.get()).put(D0.lazyClassKeyName, this.H0.get()).put(u.lazyClassKeyName, this.J0.get()).put(net.daum.android.cafe.v5.presentation.screen.otable.search.Q.lazyClassKeyName, this.K0.get()).put(z.lazyClassKeyName, this.L0.get()).put(j0.lazyClassKeyName, this.M0.get()).put(net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.s.lazyClassKeyName, this.N0.get()).put(G.lazyClassKeyName, this.O0.get()).put(l.lazyClassKeyName, this.P0.get()).put(x.lazyClassKeyName, this.Q0.get()).put(net.daum.android.cafe.activity.search.result.post.t.lazyClassKeyName, this.R0.get()).build());
    }

    @Override  // net.daum.android.cafe.J0
    public Map getHiltViewModelMap() {
        return dagger.internal.c.of(ImmutableMap.builderWithExpectedSize(57).put(A.lazyClassKeyName, this.c).put(E.lazyClassKeyName, this.d).put(S.lazyClassKeyName, this.e).put(q.lazyClassKeyName, this.g).put(m.lazyClassKeyName, this.h).put(net.daum.android.cafe.v5.presentation.screen.ocafe.certified.e.lazyClassKeyName, this.i).put(net.daum.android.cafe.v5.presentation.screen.ocafe.certified.k.lazyClassKeyName, this.j).put(v0.lazyClassKeyName, this.l).put(net.daum.android.cafe.v5.presentation.screen.home.create.o.lazyClassKeyName, this.o).put(net.daum.android.cafe.activity.homemain.u.lazyClassKeyName, this.p).put(H.lazyClassKeyName, this.r).put(f.lazyClassKeyName, this.s).put(net.daum.android.cafe.activity.myfeed.x.lazyClassKeyName, this.t).put(I.lazyClassKeyName, this.u).put(r.lazyClassKeyName, this.v).put(net.daum.android.cafe.activity.notice.chat.y.lazyClassKeyName, this.x).put(p.lazyClassKeyName, this.z).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.g.lazyClassKeyName, this.A).put(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.q.lazyClassKeyName, this.B).put(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.z.lazyClassKeyName, this.C).put(net.daum.android.cafe.v5.presentation.screen.drawer.I.lazyClassKeyName, this.D).put(j.lazyClassKeyName, this.E).put(net.daum.android.cafe.v5.presentation.screen.ocafe.latest.y.lazyClassKeyName, this.F).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.g.lazyClassKeyName, this.G).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.k.lazyClassKeyName, this.H).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.r.lazyClassKeyName, this.I).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.A.lazyClassKeyName, this.J).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.g.lazyClassKeyName, this.K).put(i.lazyClassKeyName, this.L).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.k.lazyClassKeyName, this.M).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.p.lazyClassKeyName, this.N).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.o.lazyClassKeyName, this.P).put(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.d.lazyClassKeyName, this.R).put(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.q.lazyClassKeyName, this.S).put(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.A.lazyClassKeyName, this.T).put(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.u.lazyClassKeyName, this.U).put(M.lazyClassKeyName, this.V).put(net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.b.lazyClassKeyName, this.W).put(net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.b.lazyClassKeyName, this.X).put(net.daum.android.cafe.v5.presentation.screen.otable.restricted.m.lazyClassKeyName, this.Y).put(a0.lazyClassKeyName, this.Z).put(net.daum.android.cafe.v5.presentation.screen.otable.search.g0.lazyClassKeyName, this.b0).put(net.daum.android.cafe.v5.presentation.screen.otable.O.lazyClassKeyName, this.c0).put(net.daum.android.cafe.v5.presentation.screen.otable.write.setting.j.lazyClassKeyName, this.d0).put(net.daum.android.cafe.activity.popular.view.j.lazyClassKeyName, this.e0).put(net.daum.android.cafe.activity.popular.view.popularpageselect.h.lazyClassKeyName, this.f0).put(net.daum.android.cafe.activity.popular.table.v.lazyClassKeyName, this.g0).put(net.daum.android.cafe.activity.profile.m.lazyClassKeyName, this.h0).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.f.lazyClassKeyName, this.i0).put(net.daum.android.cafe.activity.cafe.articlelist.read.g.lazyClassKeyName, this.j0).put(net.daum.android.cafe.activity.search.result.comment.l.lazyClassKeyName, this.k0).put(net.daum.android.cafe.activity.cafe.search.x.lazyClassKeyName, this.l0).put(net.daum.android.cafe.activity.search.main.g.lazyClassKeyName, this.m0).put(Q0.lazyClassKeyName, this.n0).put(net.daum.android.cafe.activity.myfeed.subscribe.J.lazyClassKeyName, this.o0).put(net.daum.android.cafe.activity.write.article.h0.lazyClassKeyName, this.p0).put(net.daum.android.cafe.activity.write.memo.p.lazyClassKeyName, this.r0).build());
    }

    public final net.daum.android.cafe.v5.domain.usecase.post.i h() {
        return new net.daum.android.cafe.v5.domain.usecase.post.i(((Dc.h)this.m.get()));
    }
}

