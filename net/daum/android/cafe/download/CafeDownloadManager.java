package net.daum.android.cafe.download;

import U7.p;
import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleCoroutineScope;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.h0;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.push.DownloadState;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

public final class CafeDownloadManager {
    public static final int $stable;
    public static final d Companion;
    public final Activity a;
    public final LifecycleCoroutineScope b;
    public N0 c;
    public final P d;
    public final P e;
    public final P f;
    public m g;
    public final L h;

    static {
        CafeDownloadManager.Companion = new d(null);
        CafeDownloadManager.$stable = 8;
    }

    public CafeDownloadManager(Activity activity0, LifecycleCoroutineScope lifecycleCoroutineScope0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(lifecycleCoroutineScope0, "lifecycleScope");
        super();
        this.a = activity0;
        this.b = lifecycleCoroutineScope0;
        this.d = f0.MutableStateFlow(0);
        this.e = f0.MutableStateFlow(0);
        this.f = f0.MutableStateFlow(DownloadState.Clear);
        l.launch$default(lifecycleCoroutineScope0, null, null, new p(null) {
            private Object L$0;
            int label;

            {
                CafeDownloadManager.this = cafeDownloadManager0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.download.CafeDownloadManager.1(CafeDownloadManager.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.download.CafeDownloadManager.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v0 = (V)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                j.launchIn(j.onEach(new c(CafeDownloadManager.access$getProgressFlow$p(CafeDownloadManager.this)), new p(null) {
                    int I$0;
                    int label;

                    {
                        CafeDownloadManager.this = cafeDownloadManager0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.download.CafeDownloadManager.1.2(CafeDownloadManager.this, d0);
                        d1.I$0 = ((Number)object0).intValue();
                        return d1;
                    }

                    public final Object invoke(int v, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.download.CafeDownloadManager.1.2)this.create(v, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        int v = this.I$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        m m0 = CafeDownloadManager.access$getFileDownloadListener$p(CafeDownloadManager.this);
                        if(m0 != null) {
                            m0.onProgress(v, ((Number)((StateFlowImpl)CafeDownloadManager.access$getProgressIndexFlow$p(CafeDownloadManager.this)).getValue()).intValue());
                        }
                        return kotlin.L.INSTANCE;
                    }
                }), v0);
                l.launch$default(v0, null, null, new p(null) {
                    int label;

                    {
                        CafeDownloadManager.this = cafeDownloadManager0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.download.CafeDownloadManager.1.3(CafeDownloadManager.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.download.CafeDownloadManager.1.3)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                net.daum.android.cafe.download.CafeDownloadManager.1.3.1 cafeDownloadManager$1$3$10 = new p() {
                                    Object L$0;
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new net.daum.android.cafe.download.CafeDownloadManager.1.3.1(d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((DownloadState)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(DownloadState downloadState0, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.download.CafeDownloadManager.1.3.1)this.create(downloadState0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        DownloadState downloadState0 = (DownloadState)this.L$0;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                if(downloadState0 == DownloadState.Success) {
                                                    this.L$0 = null;
                                                    this.label = 1;
                                                    if(DelayKt.delay(200L, this) == object1) {
                                                        return object1;
                                                    }
                                                }
                                                return kotlin.L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return kotlin.L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                h h0 = j.onEach(CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this), cafeDownloadManager$1$3$10);
                                CafeDownloadManager.1.3.2 cafeDownloadManager$1$3$20 = new CafeDownloadManager.1.3.2(CafeDownloadManager.this);
                                this.label = 1;
                                return h0.collect(cafeDownloadManager$1$3$20, this) == object1 ? object1 : kotlin.L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return kotlin.L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }, 3, null);
                return kotlin.L.INSTANCE;
            }
        }, 3, null);
        this.h = j0.getIO().limitedParallelism(4);
    }

    public final void a(List list0, boolean z) {
        N0 n00 = this.c;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        CafeDownloadManager.startDownloads.1.1 cafeDownloadManager$startDownloads$1$10 = new CafeDownloadManager.startDownloads.1.1(this, list0, z, null);
        N0 n01 = l.launch$default(this.b, null, null, cafeDownloadManager$startDownloads$1$10, 3, null);
        n01.invokeOnCompletion(new o(4));
        this.c = n01;
    }

    public static final Object access$convertUrlToDownloadInfo(CafeDownloadManager cafeDownloadManager0, List list0, boolean z, kotlin.coroutines.d d0) {
        cafeDownloadManager0.getClass();
        return W.coroutineScope(new CafeDownloadManager.convertUrlToDownloadInfo.2(list0, cafeDownloadManager0, z, null), d0);
    }

    public static final void access$copyToPublicStorage(CafeDownloadManager cafeDownloadManager0, List list0) {
        cafeDownloadManager0.getClass();
        long v = System.currentTimeMillis();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            g g0 = (g)((CafeAsyncState)object0).getData();
            if(g0 != null && g0.isDownloadFinished()) {
                arrayList0.add(object0);
            }
        }
        int v1 = 0;
        for(Object object1: arrayList0) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            Object object2 = ((CafeAsyncState)object1).getData();
            A.checkNotNull(object2);
            net.daum.android.cafe.download.l.Companion.copyResultToPublicStorage(((g)object2), v / 1000L);
            ++v1;
        }
        for(Object object3: arrayList0) {
            g g1 = (g)((CafeAsyncState)object3).getData();
            if(g1 != null) {
                net.daum.android.cafe.download.l.Companion.scanDownloadFile(g1);
            }
        }
    }

    public static final Object access$downloadProcess(CafeDownloadManager cafeDownloadManager0, int v, g g0, kotlin.coroutines.d d0) {
        StateFlowImpl stateFlowImpl0 = (StateFlowImpl)cafeDownloadManager0.e;
        if(((Number)stateFlowImpl0.getValue()).intValue() < v) {
            stateFlowImpl0.setValue(O7.a.boxInt(v));
        }
        return new FileDownloadProcess(g0, cafeDownloadManager0.d).execute(d0);
    }

    public static final Activity access$getActivity$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.a;
    }

    public static final g access$getDownloadInfo(CafeDownloadManager cafeDownloadManager0, String s, boolean z) {
        cafeDownloadManager0.getClass();
        net.daum.android.cafe.download.h h0 = new net.daum.android.cafe.download.h();
        if(Zb.h.PATTERN.matcher(s).find()) {
            try {
                s = s + (new URL(s).getQuery() == null ? "?" : "&") + "x-content-disposition=inline";
                goto label_17;
            }
            catch(IOException iOException0) {
            }
            iOException0.printStackTrace();
            goto label_17;
        }
        else {
            Pattern pattern0 = Zb.r.PATTERN;
            if(pattern0.matcher(s).find()) {
                Matcher matcher0 = pattern0.matcher(s);
                if(matcher0.find()) {
                    String s1 = matcher0.group(2);
                    if(s1 != null) {
                        String s2 = s1.substring(0, s1.length() - 4);
                        A.checkNotNullExpressionValue(s2, "substring(...)");
                        s = "https://t1.daumcdn.net/cfile/cafe/" + s2;
                        goto label_17;
                    }
                }
                else {
                    goto label_17;
                }
            }
            else {
            label_17:
                if(N.startsWith$default(s, "http://", false, 2, null)) {
                    s = N.replace$default(s, "http://", "https://", false, 4, null);
                }
            }
        }
        return h0.getDownloadInfo(new e(cafeDownloadManager0, s, z));
    }

    public static final P access$getDownloadStateFlow$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.f;
    }

    public static final m access$getFileDownloadListener$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.g;
    }

    public static final L access$getParallelDispatcher$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.h;
    }

    public static final P access$getProgressFlow$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.d;
    }

    public static final P access$getProgressIndexFlow$p(CafeDownloadManager cafeDownloadManager0) {
        return cafeDownloadManager0.e;
    }

    public static final void access$removeTemporaryFiles(CafeDownloadManager cafeDownloadManager0, List list0) {
        cafeDownloadManager0.getClass();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            CafeAsyncState cafeAsyncState0 = (CafeAsyncState)object0;
            g g0 = (g)cafeAsyncState0.getData();
            if(g0 == null || g0.isDownloadFinished()) {
                g g1 = (g)cafeAsyncState0.getData();
                if(g1 != null && g1.isSaveToPublicScope()) {
                    arrayList0.add(object0);
                }
            }
            else {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            g g2 = (g)((CafeAsyncState)object1).getData();
            net.daum.android.cafe.download.l.Companion.deleteFileUrl((g2 == null ? null : g2.getTemporaryFileUri()));
        }
    }

    public static final void access$setDestFileUri(CafeDownloadManager cafeDownloadManager0, List list0) {
        cafeDownloadManager0.getClass();
        for(Object object0: list0) {
            g g0 = (g)((CafeAsyncState)object0).getData();
            if(g0 != null) {
                g0.setDestFileUri(g0.getTemporaryFileUri());
            }
        }
    }

    public final void download(String s) {
        if(s == null) {
            return;
        }
        this.g = new net.daum.android.cafe.download.p(this.a);
        this.a(kotlin.collections.f0.listOf(s), true);
    }

    public final void downloadAll(List list0) {
        A.checkNotNullParameter(list0, "urls");
        net.daum.android.cafe.download.a a0 = new net.daum.android.cafe.download.a(this, 0);
        this.g = new net.daum.android.cafe.download.o(this.a, list0, a0);
        new xd.m(this.a, 0, 2, null).setTitle(this.a.getResources().getString(Z0.ImageViewerActivity_multi_download_confirm_title, new Object[]{list0.size()})).setMessage(Z0.ImageViewerActivity_multi_download_confirm_message).setPositiveButton(Z0.ok, new Bb.m(21, this, list0)).setNegativeButton(Z0.cancel, new G(14)).setCancelable(true).show();
    }

    public final void downloadAndShareImage(String s) {
        if(s == null) {
            return;
        }
        net.daum.android.cafe.download.a a0 = new net.daum.android.cafe.download.a(this, 1);
        this.g = new net.daum.android.cafe.download.r(this.a, a0);
        this.a(kotlin.collections.f0.listOf(s), false);
    }

    public final void migrate() {
        if(DataStoreManager.getIntSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", 0) >= 3) {
            return;
        }
        Intent intent0 = new Intent(this.a, net.daum.android.cafe.download.j.class);
        this.a.startService(intent0);
    }
}

