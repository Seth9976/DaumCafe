package Ab;

import Bd.l;
import G9.o;
import O2.e;
import T9.b;
import W1.F;
import X1.d;
import Y1.a;
import Ya.c;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.Surface;
import android.widget.EditText;
import androidx.collection.v;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.n1;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.o0;
import androidx.work.CoroutineWorker;
import androidx.work.impl.Q;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.p0;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.x;
import androidx.work.z;
import com.airbnb.lottie.C;
import com.google.android.exoplayer2.source.hls.n;
import com.google.android.exoplayer2.source.hls.r;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.internal.V;
import com.google.common.util.concurrent.l1;
import com.kakao.adfit.ads.media.MediaAdView;
import com.kakao.adfit.b.f;
import com.kakao.emoticon.ui.widget.EmptyRetryView;
import com.kakao.keditor.widget.KeditorEditText;
import java.io.InputStream;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.Semaphore;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import net.daum.android.cafe.activity.comment.commentfind.view.CommentFindView;
import net.daum.android.cafe.activity.search.view.SearchBar;
import net.daum.android.cafe.widget.commentwriter.CommentWriterView;
import r3.S;
import r3.f0;
import w2.j;

public final class k implements Runnable {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        long[] arr_v6;
        AndroidContentCaptureManager androidContentCaptureManager3;
        int[] arr_v2;
        AndroidContentCaptureManager androidContentCaptureManager2;
        v v7;
        int v = 0;
        switch(this.b) {
            case 0: {
                ((Runnable)this.c).run();
                return;
            }
            case 1: {
                CommentWriterView.a(((CommentWriterView)this.c));
                return;
            }
            case 2: {
                ((l)this.c).b.requestLayout();
                return;
            }
            case 3: {
                o.c(((o)this.c));
                return;
            }
            case 4: {
                ((e)(((Drawable)this.c))).stop();
                ((e)(((Drawable)this.c))).setLoopCount(10);
                ((e)(((Drawable)this.c))).start();
                return;
            }
            case 5: {
                ((CommentFindView)this.c).d.hideKeyboard();
                ((CommentFindView)this.c).displayMoveBar(true);
                return;
            }
            case 6: {
                b.a(((b)this.c));
                return;
            }
            case 7: {
                SearchBar.a(((SearchBar)this.c));
                return;
            }
            case 8: {
                ConstraintTrackingWorker constraintTrackingWorker0 = (ConstraintTrackingWorker)this.c;
                A.checkNotNullParameter(constraintTrackingWorker0, "this$0");
                if(!constraintTrackingWorker0.e.isCancelled()) {
                    String s1 = constraintTrackingWorker0.getInputData().getString("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                    z z0 = z.get();
                    A.checkNotNullExpressionValue(z0, "get()");
                    if(s1 != null && s1.length() != 0) {
                        x x0 = constraintTrackingWorker0.getWorkerFactory().createWorkerWithDefaultFallback(constraintTrackingWorker0.getApplicationContext(), s1, constraintTrackingWorker0.b);
                        constraintTrackingWorker0.f = x0;
                        if(x0 == null) {
                            z0.debug(a.a, "No worker to delegate to.");
                            A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                            a.access$setFailed(constraintTrackingWorker0.e);
                            return;
                        }
                        Q q0 = Q.getInstance(constraintTrackingWorker0.getApplicationContext());
                        A.checkNotNullExpressionValue(q0, "getInstance(applicationContext)");
                        L l0 = q0.getWorkDatabase().workSpecDao();
                        String s2 = constraintTrackingWorker0.getId().toString();
                        A.checkNotNullExpressionValue(s2, "id.toString()");
                        K k0 = ((p0)l0).getWorkSpec(s2);
                        if(k0 == null) {
                            A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                            a.access$setFailed(constraintTrackingWorker0.e);
                            return;
                        }
                        U1.o o0 = q0.getTrackers();
                        A.checkNotNullExpressionValue(o0, "workManagerImpl.trackers");
                        WorkConstraintsTracker workConstraintsTracker0 = new WorkConstraintsTracker(o0);
                        kotlinx.coroutines.L l1 = ((d)q0.getWorkTaskExecutor()).getTaskCoroutineDispatcher();
                        A.checkNotNullExpressionValue(l1, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
                        k k1 = new k(WorkConstraintsTrackerKt.listen(workConstraintsTracker0, k0, l1, constraintTrackingWorker0), 9);
                        F f0 = new F();
                        constraintTrackingWorker0.e.addListener(k1, f0);
                        if(workConstraintsTracker0.areAllConstraintsMet(k0)) {
                            z0.debug(a.a, "Constraints met for delegate " + s1);
                            try {
                                x x1 = constraintTrackingWorker0.f;
                                A.checkNotNull(x1);
                                l1 l10 = x1.startWork();
                                A.checkNotNullExpressionValue(l10, "delegate!!.startWork()");
                                l10.addListener(new Bd.e(11, constraintTrackingWorker0, l10), constraintTrackingWorker0.getBackgroundExecutor());
                            }
                            catch(Throwable throwable0) {
                                z0.debug(a.a, "Delegated worker " + s1 + " threw exception in startWork.", throwable0);
                                Object object0 = constraintTrackingWorker0.c;
                                __monitor_enter(object0);
                                try {
                                    if(constraintTrackingWorker0.d) {
                                        z0.debug(a.a, "Constraints were unmet, Retrying.");
                                        A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                                        a.access$setRetry(constraintTrackingWorker0.e);
                                    }
                                    else {
                                        A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                                        a.access$setFailed(constraintTrackingWorker0.e);
                                    }
                                }
                                catch(Throwable throwable1) {
                                    __monitor_exit(object0);
                                    throw throwable1;
                                }
                                __monitor_exit(object0);
                            }
                            return;
                        }
                        z0.debug(a.a, "Constraints not met for delegate " + s1 + ". Requesting retry.");
                        A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                        a.access$setRetry(constraintTrackingWorker0.e);
                        return;
                    }
                    z0.error(a.a, "No worker to delegate to.");
                    A.checkNotNullExpressionValue(constraintTrackingWorker0.e, "future");
                    a.access$setFailed(constraintTrackingWorker0.e);
                }
                return;
            }
            case 9: {
                A.checkNotNullParameter(((N0)this.c), "$job");
                ((N0)this.c).cancel(null);
                return;
            }
            case 10: {
                ((CarouselLayoutManager)this.c).v();
                return;
            }
            case 11: {
                RecyclerView recyclerView0 = ((c)this.c).i;
                if(recyclerView0 != null) {
                    recyclerView0.scrollToPosition(0);
                }
                return;
            }
            case 12: {
                androidx.compose.material.ripple.k.setRippleState$lambda$2(((androidx.compose.material.ripple.k)this.c));
                return;
            }
            case 13: {
                AndroidContentCaptureManager androidContentCaptureManager0 = (AndroidContentCaptureManager)this.c;
                if(androidContentCaptureManager0.isEnabled$ui_release()) {
                    AndroidComposeView androidComposeView0 = androidContentCaptureManager0.b;
                    X0.measureAndLayout$default(androidComposeView0, false, 1, null);
                    androidContentCaptureManager0.d(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager0.p);
                    androidContentCaptureManager0.b(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager0.p);
                    v v1 = androidContentCaptureManager0.getCurrentSemanticsNodes$ui_release();
                    int[] arr_v = v1.keys;
                    long[] arr_v1 = v1.metadata;
                    int v2 = arr_v1.length - 2;
                    androidx.collection.Q q1 = androidContentCaptureManager0.o;
                    if(v2 >= 0) {
                        AndroidContentCaptureManager androidContentCaptureManager1 = androidContentCaptureManager0;
                        while(true) {
                            long v3 = arr_v1[v];
                            if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_181;
                            }
                            int v4 = 8 - (~(v - v2) >>> 0x1F);
                            int v5 = 0;
                            while(v5 < v4) {
                                if((v3 & 0xFFL) < 0x80L) {
                                    int v6 = arr_v[(v << 3) + v5];
                                    n1 n10 = (n1)q1.get(v6);
                                    o1 o10 = (o1)v1.get(v6);
                                    SemanticsNode semanticsNode0 = o10 == null ? null : o10.getSemanticsNode();
                                    if(semanticsNode0 == null) {
                                        throw androidx.compose.ui.contentcapture.a.y("no value for specified key");
                                    }
                                    if(n10 == null) {
                                        for(Object object1: semanticsNode0.getUnmergedConfig$ui_release()) {
                                            Object object2 = ((Map.Entry)object1).getKey();
                                            u u0 = u.INSTANCE;
                                            if(A.areEqual(object2, u0.getText())) {
                                                List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getText());
                                                androidContentCaptureManager1.c(semanticsNode0.getId(), String.valueOf((list0 == null ? null : ((i)s0.firstOrNull(list0)))));
                                            }
                                        }
                                        v7 = v1;
                                        androidContentCaptureManager2 = androidContentCaptureManager1;
                                    }
                                    else {
                                        v7 = v1;
                                        androidContentCaptureManager2 = androidContentCaptureManager1;
                                        for(Object object3: semanticsNode0.getUnmergedConfig$ui_release()) {
                                            SemanticsPropertyKey semanticsPropertyKey0 = (SemanticsPropertyKey)((Map.Entry)object3).getKey();
                                            u u1 = u.INSTANCE;
                                            if(A.areEqual(semanticsPropertyKey0, u1.getText())) {
                                                List list1 = (List)SemanticsConfigurationKt.getOrNull(n10.getUnmergedConfig(), u1.getText());
                                                i i1 = list1 == null ? null : ((i)s0.firstOrNull(list1));
                                                List list2 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u1.getText());
                                                i i2 = list2 == null ? null : ((i)s0.firstOrNull(list2));
                                                if(!A.areEqual(i1, i2)) {
                                                    androidContentCaptureManager2.c(semanticsNode0.getId(), String.valueOf(i2));
                                                }
                                            }
                                        }
                                    }
                                    arr_v2 = arr_v;
                                }
                                else {
                                    v7 = v1;
                                    arr_v2 = arr_v;
                                    androidContentCaptureManager2 = androidContentCaptureManager1;
                                }
                                v3 >>= 8;
                                ++v5;
                                androidContentCaptureManager1 = androidContentCaptureManager2;
                                v1 = v7;
                                arr_v = arr_v2;
                            }
                            v v8 = v1;
                            int[] arr_v3 = arr_v;
                            androidContentCaptureManager3 = androidContentCaptureManager1;
                            if(v4 == 8) {
                                goto label_184;
                            label_181:
                                v8 = v1;
                                arr_v3 = arr_v;
                                androidContentCaptureManager3 = androidContentCaptureManager1;
                            label_184:
                                if(v != v2) {
                                    ++v;
                                    androidContentCaptureManager1 = androidContentCaptureManager3;
                                    v1 = v8;
                                    arr_v = arr_v3;
                                    continue;
                                }
                            }
                            break;
                        }
                    }
                    else {
                        androidContentCaptureManager3 = androidContentCaptureManager0;
                    }
                    q1.clear();
                    v v9 = androidContentCaptureManager3.getCurrentSemanticsNodes$ui_release();
                    int[] arr_v4 = v9.keys;
                    Object[] arr_object = v9.values;
                    long[] arr_v5 = v9.metadata;
                    int v10 = arr_v5.length - 2;
                    if(v10 >= 0) {
                        int v11 = 0;
                        while(true) {
                            long v12 = arr_v5[v11];
                            if((~v12 << 7 & v12 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_217;
                            }
                            int v13 = 8 - (~(v11 - v10) >>> 0x1F);
                            int v14 = 0;
                            while(v14 < v13) {
                                if((v12 & 0xFFL) < 0x80L) {
                                    int v15 = (v11 << 3) + v14;
                                    arr_v6 = arr_v5;
                                    q1.set(arr_v4[v15], new n1(((o1)arr_object[v15]).getSemanticsNode(), androidContentCaptureManager3.getCurrentSemanticsNodes$ui_release()));
                                }
                                else {
                                    arr_v6 = arr_v5;
                                }
                                v12 >>= 8;
                                ++v14;
                                arr_v5 = arr_v6;
                            }
                            long[] arr_v7 = arr_v5;
                            if(v13 == 8) {
                                goto label_218;
                            label_217:
                                arr_v7 = arr_v5;
                            label_218:
                                if(v11 != v10) {
                                    ++v11;
                                    arr_v5 = arr_v7;
                                    continue;
                                }
                                androidContentCaptureManager3.p = new n1(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager3.getCurrentSemanticsNodes$ui_release());
                                androidContentCaptureManager3.q = false;
                                return;
                            }
                            break;
                        }
                    }
                    androidContentCaptureManager3.p = new n1(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager3.getCurrentSemanticsNodes$ui_release());
                    androidContentCaptureManager3.q = false;
                }
                return;
            }
            case 14: {
                ((U7.a)this.c).invoke();
                return;
            }
            case 15: {
                o0.access$invalidated(((o0)this.c));
                return;
            }
            case 16: {
                CoroutineWorker.a(((CoroutineWorker)this.c));
                return;
            }
            case 17: {
                j.closeQuietly(((com.airbnb.lottie.parser.moshi.b)this.c));
                return;
            }
            case 18: {
                j.closeQuietly(((InputStream)this.c));
                return;
            }
            case 19: {
                C c0 = (C)this.c;
                Semaphore semaphore0 = c0.P;
                t2.e e0 = c0.s;
                if(e0 != null) {
                    try {
                        semaphore0.acquire();
                        e0.setProgress(c0.c.getAnimatedValueAbsolute());
                        goto label_248;
                    }
                    catch(InterruptedException unused_ex) {
                        goto label_248;
                    }
                    catch(Throwable throwable2) {
                    }
                    semaphore0.release();
                    throw throwable2;
                label_248:
                    semaphore0.release();
                    return;
                }
                return;
            }
            case 20: {
                ((com.airbnb.lottie.L)this.c).a();
                return;
            }
            case 21: {
                ((n)(((r)this.c))).onPrepared();
                return;
            }
            case 22: {
                V.requestFocusAndShowKeyboard(((EditText)this.c), false);
                return;
            }
            case 23: {
                MediaAdView.a(((MediaAdView)this.c));
                return;
            }
            case 24: {
                f.d(((f)this.c));
                return;
            }
            case 25: {
                ((EmptyRetryView)this.c).findViewById(B6.e.iv_reload).setBackgroundResource(B6.d.btn_reload);
                ((EmptyRetryView)this.c).c.clearAnimation();
                ((EmptyRetryView)this.c).c.setVisibility(8);
                return;
            }
            case 26: {
                KeditorEditText.requestPendingFocusAndSelection$lambda$1(((KeditorEditText)this.c));
                return;
            }
            case 27: {
                ((com.google.firebase.installations.a)this.c).a(false);
                return;
            }
            case 28: {
                ((f4.c)this.c).d(false);
                return;
            }
            default: {
                g4.i i0 = (g4.i)this.c;
                Surface surface0 = i0.i;
                if(surface0 != null) {
                    S s0 = i0.j;
                    if(s0 != null) {
                        ((f0)s0).clearVideoSurface(surface0);
                    }
                    SurfaceTexture surfaceTexture0 = i0.h;
                    Surface surface1 = i0.i;
                    if(surfaceTexture0 != null) {
                        surfaceTexture0.release();
                    }
                    if(surface1 != null) {
                        surface1.release();
                    }
                    i0.h = null;
                    i0.i = null;
                }
            }
        }
    }
}

