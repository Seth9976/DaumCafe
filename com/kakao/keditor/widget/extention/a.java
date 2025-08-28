package com.kakao.keditor.widget.extention;

import N4.k;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.Vibrator;
import android.text.Spanned;
import android.view.Surface;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.kakao.tv.player.adid.AdvertisingIdClient;
import g4.i;
import h4.o;
import h4.p;
import ia.q;
import j4.Y;
import j4.l;
import j4.m;
import java.util.concurrent.CopyOnWriteArrayList;
import k4.v;
import k4.w;
import kotlin.L;
import kotlinx.coroutines.r;
import l.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment;
import net.daum.android.cafe.activity.profile.view.z;
import net.daum.android.cafe.activity.setting.g0;
import net.daum.android.cafe.activity.setting.h0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.u;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import o9.b;
import r3.C;
import r3.S;
import r3.W;
import r3.f0;
import r3.h;
import r3.x;
import s9.c;
import t3.n;

public final class a implements Runnable {
    public final int b;
    public final Object c;
    public final Object d;

    public a(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override
    public final void run() {
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                ItemTouchHelperCallback.onFinishDrag$lambda$2(((ItemTouchHelperCallback)object1), ((z1)object0));
                return;
            }
            case 1: {
                AdvertisingIdClient.a(((AdvertisingIdClient)object1), ((Context)object0));
                return;
            }
            case 2: {
                SurfaceTexture surfaceTexture0 = ((i)object1).h;
                Surface surface0 = ((i)object1).i;
                ((i)object1).h = (SurfaceTexture)object0;
                Surface surface1 = new Surface(((SurfaceTexture)object0));
                ((i)object1).i = surface1;
                S s0 = ((i)object1).j;
                if(s0 != null) {
                    ((f0)s0).setVideoSurface(surface1);
                }
                if(surfaceTexture0 != null) {
                    surfaceTexture0.release();
                }
                if(surface0 != null) {
                    surface0.release();
                }
                return;
            }
            case 3: {
                ((o)object1).getClass();
                ((p)object0).b();
                return;
            }
            case 4: {
                TextView textView0 = ((q)object1).g;
                if(textView0 != null) {
                    textView0.announceForAccessibility(((Spanned)object0));
                }
                return;
            }
            case 5: {
                if(!((m)object1).c) {
                    ((l)object0).sendTo(((m)object1).b);
                }
                return;
            }
            case 6: {
                ((w)Y.castNonNull(((v)object1).b)).onRenderedFirstFrame(((Surface)object0));
                return;
            }
            case 7: {
                ((w)Y.castNonNull(((v)object1).b)).onVideoInputFormatChanged(((Format)object0));
                return;
            }
            case 8: {
                k k0 = (k)object0;
                k6.v v0 = (k6.v)object1;
                v0.getClass();
                try {
                    k0.setResult(v0.blockingDownload());
                }
                catch(Exception exception0) {
                    k0.setException(exception0);
                }
                return;
            }
            case 9: {
                ((r)object1).resumeUndispatched(((kotlinx.coroutines.rx2.l)object0), L.INSTANCE);
                return;
            }
            case 10: {
                Runnable runnable0 = (Runnable)object0;
                ((A)object1).getClass();
                try {
                    runnable0.run();
                }
                catch(Throwable throwable0) {
                    ((A)object1).a();
                    throw throwable0;
                }
                ((A)object1).a();
                return;
            }
            case 11: {
                ((JobInfoSchedulerService)object1).jobFinished(((JobParameters)object0), false);
                return;
            }
            case 12: {
                CafeArticleViewFragment.access$getPresenter(((CafeArticleViewFragment)object1)).unblockMemberFromComment(((String)object0));
                u.click(CafeArticleViewFragment.access$getBoard(((CafeArticleViewFragment)object1)), Page.comment_view, Layer.unblock_btn);
                return;
            }
            case 13: {
                ((NoticeCafeActionFragment)object1).getBinding().viewPager.setCurrentItem(((MyNoticeCafeActionSubTab)object0).ordinal(), false);
                return;
            }
            case 14: {
                ((z)object1).d.setChecked(((boolean)(true ^ ((Boolean)object0).booleanValue())));
                return;
            }
            case 15: {
                Context context0 = ((h0)object1).getContext();
                Vibrator vibrator0 = null;
                Object object2 = context0 == null ? null : context0.getSystemService("vibrator");
                if(object2 instanceof Vibrator) {
                    vibrator0 = (Vibrator)object2;
                }
                if(vibrator0 != null) {
                    vibrator0.vibrate(100L);
                }
                x0.showToast(((g0)object0).a.getContext(), Z0.NotiSettingFragment_noti_self_test_toast_success);
                return;
            }
            case 16: {
                ((CafeNewBaseAppCompatActivity)object1).onReceiveNotification(((NotiData)object0));
                return;
            }
            case 17: {
                OtablePostFragment.access$showCommentMoreMenu(((OtablePostFragment)object1), ((OtablePostComment)object0));
                CafeBaseFragment.clickCode$default(((OtablePostFragment)object1), Layer.comment_more_btn, null, null, null, 14, null);
                return;
            }
            case 18: {
                OcafeInputTextLayout.c(((OcafeInputTextLayout)object1), ((InputMethodManager)object0));
                return;
            }
            case 19: {
                String s1 = ((Article)object0).getGrpid();
                String s2 = ((Article)object0).getUserid();
                Block block0 = ((Article)object0).getBlock();
                kotlin.jvm.internal.A.checkNotNull(block0);
                Unblock unblock0 = new Unblock(s1, s2, block0.getBlockId());
                ((b)object1).d.invoke(unblock0);
                return;
            }
            case 20: {
                x.b(((CopyOnWriteArrayList)object1), ((h)object0));
                return;
            }
            case 21: {
                W w0 = (W)object0;
                ((C)object1).getClass();
                try {
                    C.b(w0);
                    return;
                }
                catch(ExoPlaybackException exoPlaybackException0) {
                    j4.v.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", exoPlaybackException0);
                    throw new RuntimeException(exoPlaybackException0);
                }
            }
            case 22: {
                String s3 = ((Article)object0).getGrpid();
                String s4 = ((Article)object0).getUserid();
                Block block1 = ((Article)object0).getBlock();
                kotlin.jvm.internal.A.checkNotNull(block1);
                Unblock unblock1 = new Unblock(s3, s4, block1.getBlockId());
                ((c)object1).d.invoke(unblock1);
                return;
            }
            case 23: {
                ((n)Y.castNonNull(((t3.m)object1).b)).onAudioInputFormatChanged(((Format)object0));
                return;
            }
            case 24: {
                int v1 = ((Q0)object0).getItemCount();
                ((v9.r)object1).i.bannerPager.setCurrentItem((((v9.r)object1).i.bannerPager.getCurrentItem() + 1) % v1, true);
                return;
            }
            case 25: {
                int v2 = ((Q0)object0).getItemCount();
                ((v9.v)object1).c.bannerPager.setCurrentItem((((v9.v)object1).c.bannerPager.getCurrentItem() + 1) % v2, true);
                return;
            }
            default: {
                ((w0.q)object1).onFontRetrieved(((Typeface)object0));
            }
        }
    }
}

