package gb;

import G9.d;
import G9.o;
import Ib.J0;
import Ib.T0;
import Ib.U;
import Ib.b0;
import Ib.m3;
import P4.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences.Editor;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.internal.M;
import com.google.android.material.internal.w;
import com.google.android.material.search.b;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayDeque;
import k6.D;
import k6.S;
import kc.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.l0;
import lc.l;
import m3.k;
import m3.p;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.gallery.PhotoGalleryFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;
import net.daum.android.cafe.activity.cafe.search.suggest.i;
import net.daum.android.cafe.activity.image.ImageCommentView;
import net.daum.android.cafe.activity.myfeed.MyFeedFragment;
import net.daum.android.cafe.activity.myhome.MyHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.e;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayoutComposeView;
import net.daum.android.cafe.widget.SmoothProgressBar;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import o5.j;
import ob.h;
import t9.c;
import u0.u;

public final class m implements Runnable {
    public final int b;
    public final Object c;

    public m(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        U u0 = null;
        switch(this.b) {
            case 0: {
                ((r)this.c).f.smoothScrollToPosition(0);
                return;
            }
            case 1: {
                D d0 = (D)this.c;
                ArrayDeque arrayDeque0 = d0.d;
                __monitor_enter(arrayDeque0);
                try {
                    SharedPreferences.Editor sharedPreferences$Editor0 = d0.a.edit();
                    String s = d0.serialize();
                    sharedPreferences$Editor0.putString(d0.b, s).commit();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(arrayDeque0);
                    throw throwable0;
                }
                __monitor_exit(arrayDeque0);
                return;
            }
            case 2: {
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + ((S)this.c).a.getAction() + " finishing.");
                ((S)this.c).b.trySetResult(null);
                return;
            }
            case 3: {
                l0 l00 = (l0)((Ref.ObjectRef)this.c).element;
                if(l00 != null) {
                    l00.dispose();
                }
                return;
            }
            case 4: {
                ((f)((l)this.c).s).checkToggleAlarm();
                return;
            }
            case 5: {
                ((p)this.c).getClass();
                k k0 = new k(((p)this.c), 3);
                ((n3.r)((p)this.c).d).runCriticalSection(k0);
                return;
            }
            case 6: {
                U u1 = ((BestArticleFragment)this.c).s;
                if(u1 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    u0 = u1;
                }
                u0.fragmentBestArticleLayoutRefreshList.setRefreshing(false);
                return;
            }
            case 7: {
                J0 j00 = ((PhotoGalleryFragment)this.c).o;
                if(j00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    u0 = j00;
                }
                u0.fragmentPhotoArticleLayoutRefresh.setRefreshing(false);
                return;
            }
            case 8: {
                b0 b00 = ((ImageGridArticleFragment)this.c).t;
                if(b00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    u0 = b00;
                }
                u0.fragmentFanmagazineLayoutRefresh.setRefreshing(false);
                return;
            }
            case 9: {
                T0 t00 = ((RecentArticleFragment)this.c).t;
                if(t00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    u0 = t00;
                }
                u0.fragmentRecentArticleLayoutRefreshList.setRefreshing(false);
                return;
            }
            case 10: {
                SearchContentsFragment searchContentsFragment0 = (SearchContentsFragment)this.c;
                i i0 = searchContentsFragment0.u;
                if(i0 == null) {
                    A.throwUninitializedPropertyAccessException("historyView");
                    i0 = null;
                }
                o o0 = searchContentsFragment0.w;
                if(o0 == null) {
                    A.throwUninitializedPropertyAccessException("headerView");
                }
                else {
                    u0 = o0;
                }
                i0.setlayoutTopMargin(((d)u0).getAppbarHeight());
                return;
            }
            case 11: {
                ImageCommentView imageCommentView0 = (ImageCommentView)this.c;
                if(imageCommentView0.f) {
                    m3 m30 = imageCommentView0.b;
                    Drawable drawable0 = m30.getRoot().getBackground();
                    if(drawable0 != null && drawable0 instanceof TransitionDrawable) {
                        ((TransitionDrawable)drawable0).reverseTransition(300);
                    }
                    m30.getRoot().setClickable(false);
                    int v = imageCommentView0.getContext().getColor(Q0.dim_80);
                    m30.llCommentArea.setBackgroundColor(v);
                }
                return;
            }
            case 12: {
                ((MyFeedFragment)this.c).t.setValue(Boolean.TRUE);
                return;
            }
            case 13: {
                ((MyHomeFragment)this.c).u.setValue(Boolean.TRUE);
                return;
            }
            case 14: {
                ((e)this.c).b.getRoot().sendAccessibilityEvent(8);
                return;
            }
            case 15: {
                OcafeInputTextLayoutComposeView.h(((OcafeInputTextLayoutComposeView)this.c));
                return;
            }
            case 16: {
                b b0 = (b)this.c;
                j j0 = b0.b0;
                for(Object object0: j0.a) {
                    ((o5.b)object0).onAnimationStart();
                }
                TextView textView0 = b0.getTextView();
                View view1 = b0.getCenterView();
                View view2 = M.getSecondaryActionMenuItemView(b0);
                AnimatorSet animatorSet0 = new AnimatorSet();
                animatorSet0.setStartDelay(0xFAL);
                ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                valueAnimator0.addUpdateListener(w.alphaListener(new View[]{textView0}));
                TimeInterpolator timeInterpolator0 = a.LINEAR_INTERPOLATOR;
                valueAnimator0.setInterpolator(timeInterpolator0);
                valueAnimator0.setDuration(0xFAL);
                animatorSet0.play(valueAnimator0);
                if(view2 != null) {
                    ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    valueAnimator1.addUpdateListener(w.alphaListener(new View[]{view2}));
                    valueAnimator1.setInterpolator(timeInterpolator0);
                    valueAnimator1.setDuration(0xFAL);
                    animatorSet0.play(valueAnimator1);
                }
                animatorSet0.addListener(new o5.d(j0));
                j0.d = animatorSet0;
                textView0.setAlpha(0.0f);
                if(view2 != null) {
                    view2.setAlpha(0.0f);
                }
                if(view1 != null) {
                    view1.setAlpha(0.0f);
                    view1.setVisibility(0);
                    ValueAnimator valueAnimator2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    valueAnimator2.addUpdateListener(w.alphaListener(new View[]{view1}));
                    valueAnimator2.setInterpolator(timeInterpolator0);
                    valueAnimator2.setDuration((j0.h ? 0xFAL : 0L));
                    valueAnimator2.setStartDelay((j0.h ? 500L : 0L));
                    ValueAnimator valueAnimator3 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                    valueAnimator3.addUpdateListener(w.alphaListener(new View[]{view1}));
                    valueAnimator3.setInterpolator(timeInterpolator0);
                    valueAnimator3.setDuration(0xFAL);
                    valueAnimator3.setStartDelay(750L);
                    AnimatorSet animatorSet1 = new AnimatorSet();
                    animatorSet1.playSequentially(new Animator[]{valueAnimator2, valueAnimator3});
                    j0.e = animatorSet1;
                    animatorSet1.addListener(new o5.e(view1, animatorSet0));
                    animatorSet1.start();
                    return;
                }
                animatorSet0.start();
                return;
            }
            case 17: {
                h.a(((h)this.c));
                return;
            }
            case 18: {
                U4.i i1 = (U4.i)this.c;
                i1.c = false;
                SideSheetBehavior sideSheetBehavior0 = (SideSheetBehavior)i1.e;
                if(sideSheetBehavior0.k != null && sideSheetBehavior0.k.continueSettling(true)) {
                    i1.a(i1.b);
                    return;
                }
                if(sideSheetBehavior0.i == 2) {
                    sideSheetBehavior0.a(i1.b);
                }
                return;
            }
            case 19: {
                c c0 = (c)this.c;
                if(c0.h != null) {
                    c0.hideView();
                }
                return;
            }
            case 20: {
                ((WebView)this.c).scrollTo(0, 0);
                return;
            }
            case 21: {
                ((u)this.c).disconnectFromService();
                return;
            }
            case 22: {
                ((v5.e)this.c).o(true);
                return;
            }
            case 23: {
                boolean z = ((v5.l)this.c).h.isPopupShowing();
                ((v5.l)this.c).o(z);
                ((v5.l)this.c).m = z;
                return;
            }
            case 24: {
                ((TextInputLayout)this.c).e.requestLayout();
                return;
            }
            case 25: {
                ((TextView)this.c).setAlpha(0.0f);
                ((TextView)this.c).animate().alpha(1.0f).setDuration(1200L).start();
                return;
            }
            case 26: {
                ((SmoothProgressBar)this.c).setVisibility(8);
                return;
            }
            default: {
                ProgressableView progressableView0 = (ProgressableView)this.c;
                ProgressBar progressBar0 = progressableView0.d;
                if(progressBar0 != null) {
                    progressBar0.setVisibility(8);
                }
                View view0 = progressableView0.c;
                if(view0 != null) {
                    view0.setVisibility(0);
                }
            }
        }
    }
}

