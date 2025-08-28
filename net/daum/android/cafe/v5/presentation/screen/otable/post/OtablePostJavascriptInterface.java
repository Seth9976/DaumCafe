package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import U7.p;
import android.webkit.JavascriptInterface;
import androidx.lifecycle.G;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.j;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.t;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.myfeed.subscribe.q;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.m;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;

public final class OtablePostJavascriptInterface implements CafeFlow {
    public static final int $stable = 0;
    public static final h0 Companion = null;
    public static final String INTERFACE_NAME = "CAFE_APP";
    public final CafeBaseFragment a;
    public final i0 b;
    public final b c;
    public final r d;

    static {
        OtablePostJavascriptInterface.Companion = new h0(null);
        OtablePostJavascriptInterface.$stable = 8;
    }

    public OtablePostJavascriptInterface(CafeBaseFragment cafeBaseFragment0, i0 i00) {
        A.checkNotNullParameter(cafeBaseFragment0, "fragment");
        A.checkNotNullParameter(i00, "eventListener");
        super();
        this.a = cafeBaseFragment0;
        this.b = i00;
        this.c = t.Json$default(null, new S(1), 1, null);
        r r0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.d = r0;
        j.launchIn(j.onEach(FlowKt.throttleFirst(r0, 800L), new p(null) {
            Object L$0;
            int label;

            {
                OtablePostJavascriptInterface.this = otablePostJavascriptInterface0;
                super(2, d0);
            }

            public static void a(a a0) {
                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostJavascriptInterface.1.invokeSuspend$lambda$0(a0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostJavascriptInterface.1(OtablePostJavascriptInterface.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(a a0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostJavascriptInterface.1)this.create(a0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                a a0 = (a)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtablePostJavascriptInterface.access$getFragment$p(OtablePostJavascriptInterface.this).runSafely(new net.daum.android.cafe.v5.presentation.screen.otable.post.L(a0, 2));
                return L.INSTANCE;
            }

            private static final void invokeSuspend$lambda$0(a a0) {
                a0.invoke();
            }
        }), G.getLifecycleScope(cafeBaseFragment0));
    }

    public static final CafeBaseFragment access$getFragment$p(OtablePostJavascriptInterface otablePostJavascriptInterface0) {
        return otablePostJavascriptInterface0.a;
    }

    @JavascriptInterface
    public final void downloadAttach(String s) {
        A.checkNotNullParameter(s, "fileSrc");
        d0 d00 = new d0(this, s, 4);
        this.tryEmit(this.d, d00);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(net.daum.android.cafe.v5.presentation.base.t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final b getJson() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(net.daum.android.cafe.v5.presentation.base.t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    @JavascriptInterface
    public final void openAdBanner(String s) {
        A.checkNotNullParameter(s, "adBannerLink");
        d0 d00 = new d0(this, s, 7);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void openAddShot() {
        g0 g00 = new g0(this, 2);
        this.tryEmit(this.d, g00);
    }

    @JavascriptInterface
    public final void openArticleImage(String s, String s1, int v) {
        A.checkNotNullParameter(s, "imageList");
        A.checkNotNullParameter(s1, "imageUrl");
        e0 e00 = new e0(this, s, v, 0);
        this.tryEmit(this.d, e00);
    }

    @JavascriptInterface
    public final void openComment(String s) {
        A.checkNotNullParameter(s, "commentId");
        d0 d00 = new d0(this, s, 1);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void openCommentImage(String s, int v) {
        A.checkNotNullParameter(s, "commentString");
        e0 e00 = new e0(this, s, v, 1);
        this.tryEmit(this.d, e00);
    }

    @JavascriptInterface
    public final void openCommentList(String s) {
        A.checkNotNullParameter(s, "commentSortType");
        d0 d00 = new d0(this, s, 2);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void openPost(String s, String s1) {
        A.checkNotNullParameter(s, "tableId");
        A.checkNotNullParameter(s1, "postId");
        OtablePostJavascriptInterface.openPost$default(this, s, s1, null, 4, null);
    }

    @JavascriptInterface
    public final void openPost(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "tableId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "item");
        q q0 = new q(2, this, s, s1, s2);
        this.tryEmit(this.d, q0);
    }

    public static void openPost$default(OtablePostJavascriptInterface otablePostJavascriptInterface0, String s, String s1, String s2, int v, Object object0) {
        if((v & 4) != 0) {
            s2 = "";
        }
        otablePostJavascriptInterface0.openPost(s, s1, s2);
    }

    @JavascriptInterface
    public final void openProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        d0 d00 = new d0(this, s, 6);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void openSearchByShot(String s) {
        A.checkNotNullParameter(s, "shot");
        d0 d00 = new d0(this, s, 0);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void recommendComment(String s, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        f0 f00 = new f0(this, s, z, 0);
        this.tryEmit(this.d, f00);
    }

    @JavascriptInterface
    public final void recommendPost(String s, boolean z) {
        A.checkNotNullParameter(s, "postId");
        f0 f00 = new f0(this, s, z, 2);
        this.tryEmit(this.d, f00);
    }

    @JavascriptInterface
    public final void refreshComments() {
        g0 g00 = new g0(this, 0);
        this.tryEmit(this.d, g00);
    }

    @JavascriptInterface
    public final void requireAuth() {
        g0 g00 = new g0(this, 4);
        this.tryEmit(this.d, g00);
    }

    @JavascriptInterface
    public final void requireRealName() {
        g0 g00 = new g0(this, 3);
        this.tryEmit(this.d, g00);
    }

    @JavascriptInterface
    public final void showCommentMenu(String s) {
        A.checkNotNullParameter(s, "commentString");
        d0 d00 = new d0(this, s, 5);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void showReplyComment(String s, String s1) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "nickname");
        d0 d00 = new d0(this, s, 3);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void trackTiara(String s) {
        A.checkNotNullParameter(s, "tiaraJson");
        b.Default.getSerializersModule();
        m m0 = (m)b.Default.decodeFromString(m.Companion.serializer(), s);
        ((P)this.b).trackTiara(m0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(net.daum.android.cafe.v5.presentation.base.t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @JavascriptInterface
    public final void unblock(String s) {
        A.checkNotNullParameter(s, "profileId");
        d0 d00 = new d0(this, s, 8);
        this.tryEmit(this.d, d00);
    }

    @JavascriptInterface
    public final void unrecommendPost(String s, boolean z) {
        A.checkNotNullParameter(s, "postId");
        f0 f00 = new f0(this, s, z, 1);
        this.tryEmit(this.d, f00);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(kotlinx.coroutines.flow.e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }

    @JavascriptInterface
    public final void writeComment() {
        g0 g00 = new g0(this, 1);
        this.tryEmit(this.d, g00);
    }
}

