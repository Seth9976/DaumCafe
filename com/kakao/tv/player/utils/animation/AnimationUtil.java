package com.kakao.tv.player.utils.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001A+\u0010\u0006\u001A\u00020\u0005*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001A+\u0010\b\u001A\u00020\u0005*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\b\u0010\u0007\"\u0014\u0010\t\u001A\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Landroid/view/View;", "", "duration", "Lcom/kakao/tv/player/utils/animation/AnimationCallback;", "callback", "Lkotlin/L;", "fadeInView", "(Landroid/view/View;JLcom/kakao/tv/player/utils/animation/AnimationCallback;)V", "fadeOutView", "DURATION_DEFAULT", "J", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class AnimationUtil {
    public static final long DURATION_DEFAULT = 300L;

    public static final void fadeInView(View view0) {
        AnimationUtil.fadeInView$default(view0, 0L, null, 3, null);
    }

    public static final void fadeInView(View view0, long v) {
        AnimationUtil.fadeInView$default(view0, v, null, 2, null);
    }

    public static final void fadeInView(View view0, long v, AnimationCallback animationCallback0) {
        if(view0 != null) {
            view0.setAlpha(0.0f);
            view0.setVisibility(0);
            view0.clearAnimation();
            view0.animate().setDuration(v).setInterpolator(new DecelerateInterpolator()).setListener(new AnimatorListenerAdapter(v, animationCallback0) {
                final AnimationCallback $callback$inlined;
                final long $duration$inlined;

                {
                    this.$duration$inlined = v;
                    this.$callback$inlined = animationCallback0;
                    super();
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                    A.checkNotNullParameter(animator0, "animation");
                    AnimationCallback animationCallback0 = this.$callback$inlined;
                    if(animationCallback0 != null) {
                        animationCallback0.onEnd();
                    }
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                    A.checkNotNullParameter(animator0, "animation");
                    AnimationCallback animationCallback0 = this.$callback$inlined;
                    if(animationCallback0 != null) {
                        animationCallback0.onStart();
                    }
                }
            }).alpha(1.0f).start();
        }
    }

    public static void fadeInView$default(View view0, long v, AnimationCallback animationCallback0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 300L;
        }
        if((v1 & 2) != 0) {
            animationCallback0 = null;
        }
        AnimationUtil.fadeInView(view0, v, animationCallback0);
    }

    public static final void fadeOutView(View view0) {
        AnimationUtil.fadeOutView$default(view0, 0L, null, 3, null);
    }

    public static final void fadeOutView(View view0, long v) {
        AnimationUtil.fadeOutView$default(view0, v, null, 2, null);
    }

    public static final void fadeOutView(View view0, long v, AnimationCallback animationCallback0) {
        if(view0 != null) {
            view0.setAlpha(1.0f);
            view0.setVisibility(0);
            view0.clearAnimation();
            view0.animate().setDuration(v).setInterpolator(new DecelerateInterpolator()).setListener(new AnimatorListenerAdapter(view0, v, animationCallback0) {
                final AnimationCallback $callback$inlined;
                final long $duration$inlined;
                final View $it;

                {
                    this.$it = view0;
                    this.$duration$inlined = v;
                    this.$callback$inlined = animationCallback0;
                    super();
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                    A.checkNotNullParameter(animator0, "animation");
                    this.$it.setVisibility(8);
                    AnimationCallback animationCallback0 = this.$callback$inlined;
                    if(animationCallback0 != null) {
                        animationCallback0.onEnd();
                    }
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                    A.checkNotNullParameter(animator0, "animation");
                    AnimationCallback animationCallback0 = this.$callback$inlined;
                    if(animationCallback0 != null) {
                        animationCallback0.onStart();
                    }
                }
            }).alpha(0.0f).start();
        }
    }

    public static void fadeOutView$default(View view0, long v, AnimationCallback animationCallback0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 300L;
        }
        if((v1 & 2) != 0) {
            animationCallback0 = null;
        }
        AnimationUtil.fadeOutView(view0, v, animationCallback0);
    }
}

