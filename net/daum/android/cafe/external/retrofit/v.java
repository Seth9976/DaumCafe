package net.daum.android.cafe.external.retrofit;

import F7.a;
import G7.j;
import Hb.A;
import Hb.B;
import Hb.C;
import Hb.c;
import Hb.f;
import Hb.g;
import Hb.k;
import Hb.m;
import Hb.q;
import Hb.s;
import Hb.t;
import Hb.u;
import Hb.w;
import Hb.x;
import Hb.y;
import Hb.z;
import Sb.b;
import U7.l;
import com.google.gson.d;
import com.google.gson.e;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.external.retrofit.converter.gson.MyNoticeListCompatAdapter;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;
import okhttp3.j0;
import pe.i;
import retrofit2.f0;
import retrofit2.r;

public final class v {
    public static final int $stable;
    public static final v INSTANCE;
    public static final j0 a;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.a = j0.Companion.get("application/json; charset=utf-8");
        a.setErrorHandler(new n(new o(13), 2));
        v.$stable = 8;
    }

    public static Object a(String s, Class class0, boolean z, boolean z1, l l0) {
        e e0 = new e();
        MyNoticeListCompatAdapter myNoticeListCompatAdapter0 = new MyNoticeListCompatAdapter();
        d d0 = e0.registerTypeAdapter(NoticeCafeItemCompat.class, myNoticeListCompatAdapter0).create();
        return new f0().baseUrl(s).client(new net.daum.android.cafe.external.retrofit.a().createForCafe(z, z1)).addConverterFactory(new Hb.o()).addConverterFactory(((r)l0.invoke(new Sb.d(new b(d0))))).addCallAdapterFactory(i.createWithScheduler(j.io())).addCallAdapterFactory(new net.daum.android.cafe.external.retrofit.d()).build().create(class0);
    }

    public static Object b(v v0, Class class0) {
        v0.getClass();
        return v.a(net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl(), class0, true, false, new o(12));
    }

    public static Object c(Class class0) {
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl();
        d d0 = new e().create();
        return new f0().baseUrl(s).client(new net.daum.android.cafe.external.retrofit.a().createForUpload()).addConverterFactory(new Sb.d(new b(d0))).addCallAdapterFactory(i.createWithScheduler(j.io())).addCallAdapterFactory(new net.daum.android.cafe.external.retrofit.d()).build().create(class0);
    }

    public static Object d(Class class0) {
        return new f0().baseUrl(net.daum.android.cafe.dao.base.a.INSTANCE.getOcafeUrl()).client(net.daum.android.cafe.external.retrofit.a.createForOtable$default(new net.daum.android.cafe.external.retrofit.a(), false, 1, null)).addConverterFactory(Tb.d.Companion.create()).addCallAdapterFactory(i.createWithScheduler(j.io())).addCallAdapterFactory(new net.daum.android.cafe.external.retrofit.d()).build().create(class0);
    }

    public final j0 getAPPLICATION_JSON() {
        return v.a;
    }

    public static final Hb.a getApplyBoardApi() {
        return (Hb.a)v.b(v.INSTANCE, Hb.a.class);
    }

    public static void getApplyBoardApi$annotations() {
    }

    public final ub.a getArticleDraftApi() {
        return (ub.a)v.b(this, ub.a.class);
    }

    public final c getArticleListApi() {
        return (c)v.b(this, c.class);
    }

    public final ub.b getArticleWriteApi() {
        return (ub.b)v.b(this, ub.b.class);
    }

    public final Hb.d getBlockMemberApi() {
        return (Hb.d)v.b(this, Hb.d.class);
    }

    public static final ma.a getBookmarkApi() {
        return (ma.a)v.b(v.INSTANCE, ma.a.class);
    }

    public static void getBookmarkApi$annotations() {
    }

    public static final Hb.e getCafeApi() {
        return (Hb.e)v.b(v.INSTANCE, Hb.e.class);
    }

    public static void getCafeApi$annotations() {
    }

    public static final f getCafeAppCommonApi() {
        v.INSTANCE.getClass();
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl();
        o o0 = new o(12);
        return (f)v.a(s, f.class, false, false, o0);
    }

    public static void getCafeAppCommonApi$annotations() {
    }

    public final ub.c getCafeKeFileUploadApi() {
        return (ub.c)v.c(ub.c.class);
    }

    public static final g getChatApi() {
        return (g)v.b(v.INSTANCE, g.class);
    }

    public static void getChatApi$annotations() {
    }

    public static final R9.a getCommentsApi() {
        return (R9.a)v.b(v.INSTANCE, R9.a.class);
    }

    public static void getCommentsApi$annotations() {
    }

    public static final aa.b getCreateCafeApi() {
        return (aa.b)v.b(v.INSTANCE, aa.b.class);
    }

    public static void getCreateCafeApi$annotations() {
    }

    public final net.daum.android.cafe.activity.cafe.home.view.fancafe.api.a getFanCafeApi() {
        return (net.daum.android.cafe.activity.cafe.home.view.fancafe.api.a)v.b(this, net.daum.android.cafe.activity.cafe.home.view.fancafe.api.a.class);
    }

    public final net.daum.android.cafe.favorite.r getFavoriteApi() {
        return (net.daum.android.cafe.favorite.r)v.b(this, net.daum.android.cafe.favorite.r.class);
    }

    public static final pc.b getFileUploadApi() {
        v.INSTANCE.getClass();
        return (pc.b)v.c(pc.b.class);
    }

    public static void getFileUploadApi$annotations() {
    }

    public final Hb.i getFriendApi() {
        return (Hb.i)v.b(this, Hb.i.class);
    }

    public final ub.d getGrammarCheckerApi() {
        return (ub.d)v.b(this, ub.d.class);
    }

    public final Cc.a getHomeApi() {
        return (Cc.a)v.b(this, Cc.a.class);
    }

    public final Hb.j getHotArticleApi() {
        return (Hb.j)v.b(this, Hb.j.class);
    }

    public static final k getInterestArticleApi() {
        return (k)v.b(v.INSTANCE, k.class);
    }

    public static void getInterestArticleApi$annotations() {
    }

    public static final Hb.l getJoinApi() {
        return (Hb.l)v.b(v.INSTANCE, Hb.l.class);
    }

    public static void getJoinApi$annotations() {
    }

    public final m getKeywordAlimAPi() {
        return (m)v.b(this, m.class);
    }

    public static final c9.a getManagementApi() {
        return (c9.a)v.b(v.INSTANCE, c9.a.class);
    }

    public static void getManagementApi$annotations() {
    }

    public static final q getMemoWriteApi() {
        return (q)v.b(v.INSTANCE, q.class);
    }

    public static void getMemoWriteApi$annotations() {
    }

    public final Hb.r getMsgboxApi() {
        if(v.b(this, Hb.r.class) != null) {
            throw new ClassCastException();
        }
        return null;
    }

    public final s getMyFeedApi() {
        return (s)v.b(this, s.class);
    }

    public static final t getMyHomeApi() {
        return (t)v.b(v.INSTANCE, t.class);
    }

    public static void getMyHomeApi$annotations() {
    }

    public final u getMyNoticeApi() {
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl();
        o o0 = new o(14);
        return (u)v.a(s, u.class, true, true, o0);
    }

    public final Hb.v getNoticeChatApi() {
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl();
        o o0 = new o(14);
        return (Hb.v)v.a(s, Hb.v.class, true, true, o0);
    }

    public final net.daum.android.cafe.push.a getNotificationApi() {
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl();
        o o0 = new o(12);
        return (net.daum.android.cafe.push.a)v.a(s, net.daum.android.cafe.push.a.class, false, false, o0);
    }

    public final Cc.b getOcafeApi() {
        return (Cc.b)v.d(Cc.b.class);
    }

    public final Cc.c getOcafeCompatApi() {
        return (Cc.c)v.d(Cc.c.class);
    }

    public final Cc.d getOcafeDevApi() {
        if(v.d(Cc.d.class) != null) {
            throw new ClassCastException();
        }
        return null;
    }

    public final Cc.e getOcafeSearchApi() {
        return (Cc.e)v.d(Cc.e.class);
    }

    public final Cc.f getOcafeUploadApi() {
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getOcafeUrl();
        return (Cc.f)new f0().baseUrl(s).client(new net.daum.android.cafe.external.retrofit.a().createForUpload()).addConverterFactory(Tb.d.Companion.create()).addCallAdapterFactory(i.createWithScheduler(j.io())).addCallAdapterFactory(new net.daum.android.cafe.external.retrofit.d()).build().create(Cc.f.class);
    }

    public static final B9.b getOpenChatRoomApi() {
        return (B9.b)v.b(v.INSTANCE, B9.b.class);
    }

    public static void getOpenChatRoomApi$annotations() {
    }

    public final ub.e getOpengraphLoaderApi() {
        return (ub.e)v.b(this, ub.e.class);
    }

    public final w getPageApi() {
        return (w)v.b(this, w.class);
    }

    public static final Ia.a getPopularApi() {
        return (Ia.a)v.b(v.INSTANCE, Ia.a.class);
    }

    public static void getPopularApi$annotations() {
    }

    public final x getProfileApi() {
        return (x)v.b(this, x.class);
    }

    public static final y getScheduleApi() {
        return (y)v.b(v.INSTANCE, y.class);
    }

    public static void getScheduleApi$annotations() {
    }

    public static final z getSearchApi() {
        return (z)v.b(v.INSTANCE, z.class);
    }

    public static void getSearchApi$annotations() {
    }

    public final E9.a getSearchContentsApi() {
        return (E9.a)v.b(this, E9.a.class);
    }

    public final A getTipOffApi() {
        return (A)v.b(this, A.class);
    }

    public final B getUserApi() {
        return (B)v.b(this, B.class);
    }

    public static final C getV5SearchApi() {
        v.INSTANCE.getClass();
        return (C)new f0().baseUrl(net.daum.android.cafe.dao.base.a.INSTANCE.getCafeUrl()).client(net.daum.android.cafe.external.retrofit.a.createForCafe$default(new net.daum.android.cafe.external.retrofit.a(), true, false, 2, null)).addConverterFactory(Tb.d.Companion.create()).addCallAdapterFactory(i.createWithScheduler(j.io())).build().create(C.class);
    }

    public static void getV5SearchApi$annotations() {
    }
}

