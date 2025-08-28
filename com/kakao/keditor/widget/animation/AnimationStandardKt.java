package com.kakao.keditor.widget.animation;

import U7.a;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001A5\u0010\t\u001A\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0010\b\u0002\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n\u001A?\u0010\r\u001A\u00020\b*\u00020\u00002\b\b\u0002\u0010\u000B\u001A\u00020\u00012\u0006\u0010\f\u001A\u00020\u00012\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0010\b\u0002\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000E\u001A=\u0010\u0011\u001A\u00020\b*\u00020\u00002\u0006\u0010\u000F\u001A\u00020\u00012\u0006\u0010\u0010\u001A\u00020\u00012\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0010\b\u0002\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u000E\"\u0014\u0010\u0012\u001A\u00020\u00038\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/view/View;", "", "scale", "", "duration", "Lkotlin/Function0;", "Lkotlin/L;", "afterAnimation", "Landroid/animation/Animator;", "animateToScale", "(Landroid/view/View;FJLU7/a;)Landroid/animation/Animator;", "from", "to", "animateToAlpha", "(Landroid/view/View;FFJLU7/a;)Landroid/animation/Animator;", "fromY", "toY", "animateToMoveY", "DEFAULT_ANIM_DURATION", "J", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class AnimationStandardKt {
    public static final long DEFAULT_ANIM_DURATION = 400L;

    public static void a(ValueAnimator valueAnimator0, View view0) {
        AnimationStandardKt.animateToMoveY$lambda$5$lambda$4(view0, valueAnimator0);
    }

    public static final Animator animateToAlpha(View view0, float f, float f1, long v, a a0) {
        A.checkNotNullParameter(view0, "<this>");
        Animator animator0 = ValueAnimator.ofFloat(new float[]{view0.getScaleX(), f1});
        ((ValueAnimator)animator0).setDuration(v);
        ((ValueAnimator)animator0).addUpdateListener(new com.kakao.keditor.widget.animation.a(view0, 2));
        animator0.addListener(new Animator.AnimatorListener(view0, f1, a0) {
            final a $afterAnimation;
            final View $this_animateToAlpha;
            final float $to;

            {
                this.$this_animateToAlpha = view0;
                this.$to = f;
                this.$afterAnimation = a0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.$this_animateToAlpha.setAlpha(this.$to);
                a a0 = this.$afterAnimation;
                if(a0 != null) {
                    a0.invoke();
                }
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }
        });
        ((ValueAnimator)animator0).start();
        A.checkNotNullExpressionValue(animator0, "apply(...)");
        return animator0;
    }

    public static Animator animateToAlpha$default(View view0, float f, float f1, long v, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = view0.getAlpha();
        }
        if((v1 & 4) != 0) {
            v = 400L;
        }
        if((v1 & 8) != 0) {
            a0 = null;
        }
        return AnimationStandardKt.animateToAlpha(view0, f, f1, v, a0);
    }

    private static final void animateToAlpha$lambda$3$lambda$2(View view0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(view0, "$this_animateToAlpha");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        view0.setAlpha(((float)(((Float)object0))));
    }

    public static final Animator animateToMoveY(View view0, float f, float f1, long v, a a0) {
        A.checkNotNullParameter(view0, "<this>");
        Animator animator0 = ValueAnimator.ofFloat(new float[]{f, f1});
        ((ValueAnimator)animator0).setDuration(v);
        ((ValueAnimator)animator0).addUpdateListener(new com.kakao.keditor.widget.animation.a(view0, 1));
        animator0.addListener(new Animator.AnimatorListener(view0, f1, a0) {
            final a $afterAnimation;
            final View $this_animateToMoveY;
            final float $toY;

            {
                this.$this_animateToMoveY = view0;
                this.$toY = f;
                this.$afterAnimation = a0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.$this_animateToMoveY.setY(this.$toY);
                a a0 = this.$afterAnimation;
                if(a0 != null) {
                    a0.invoke();
                }
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }
        });
        ((ValueAnimator)animator0).start();
        A.checkNotNullExpressionValue(animator0, "apply(...)");
        return animator0;
    }

    public static Animator animateToMoveY$default(View view0, float f, float f1, long v, a a0, int v1, Object object0) {
        if((v1 & 4) != 0) {
            v = 400L;
        }
        if((v1 & 8) != 0) {
            a0 = null;
        }
        return AnimationStandardKt.animateToMoveY(view0, f, f1, v, a0);
    }

    private static final void animateToMoveY$lambda$5$lambda$4(View view0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(view0, "$this_animateToMoveY");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        view0.setY(((float)(((Float)object0))));
    }

    public static final Animator animateToScale(View view0, float f, long v, a a0) {
        A.checkNotNullParameter(view0, "<this>");
        Animator animator0 = ValueAnimator.ofFloat(new float[]{view0.getScaleX(), f});
        ((ValueAnimator)animator0).setDuration(v);
        ((ValueAnimator)animator0).addUpdateListener(new com.kakao.keditor.widget.animation.a(view0, 0));
        animator0.addListener(new Animator.AnimatorListener(view0, f, a0) {
            final a $afterAnimation;
            final float $scale;
            final View $this_animateToScale;

            {
                this.$this_animateToScale = view0;
                this.$scale = f;
                this.$afterAnimation = a0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.$this_animateToScale.setScaleX(this.$scale);
                this.$this_animateToScale.setScaleY(this.$scale);
                a a0 = this.$afterAnimation;
                if(a0 != null) {
                    a0.invoke();
                }
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
            }
        });
        ((ValueAnimator)animator0).start();
        A.checkNotNullExpressionValue(animator0, "apply(...)");
        return animator0;
    }

    public static Animator animateToScale$default(View view0, float f, long v, a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 400L;
        }
        if((v1 & 4) != 0) {
            a0 = null;
        }
        return AnimationStandardKt.animateToScale(view0, f, v, a0);
    }

    private static final void animateToScale$lambda$1$lambda$0(View view0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(view0, "$this_animateToScale");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        view0.setScaleX(((float)(((Float)object0))));
        view0.setScaleY(view0.getScaleX());
    }

    public static void b(ValueAnimator valueAnimator0, View view0) {
        AnimationStandardKt.animateToAlpha$lambda$3$lambda$2(view0, valueAnimator0);
    }

    public static void c(ValueAnimator valueAnimator0, View view0) {
        AnimationStandardKt.animateToScale$lambda$1$lambda$0(view0, valueAnimator0);
    }
}

