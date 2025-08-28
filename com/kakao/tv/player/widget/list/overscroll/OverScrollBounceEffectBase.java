package com.kakao.tv.player.widget.list.overscroll;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\b&\u0018\u0000 [2\u00020\u00012\u00020\u0002:\b\\][^_`abB\'\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u00A2\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0017H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010!\u001A\u00020\u00142\u0006\u0010 \u001A\u00020\u001FH\u0004\u00A2\u0006\u0004\b!\u0010\"J\r\u0010#\u001A\u00020\u0014\u00A2\u0006\u0004\b#\u0010$J\u000F\u0010%\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b%\u0010$J\u000F\u0010\'\u001A\u00020&H$\u00A2\u0006\u0004\b\'\u0010(J\u000F\u0010*\u001A\u00020)H$\u00A2\u0006\u0004\b*\u0010+J\u001F\u0010.\u001A\u00020\u00142\u0006\u0010,\u001A\u00020\u000B2\u0006\u0010-\u001A\u00020\u0005H$\u00A2\u0006\u0004\b.\u0010/J\'\u00100\u001A\u00020\u00142\u0006\u0010,\u001A\u00020\u000B2\u0006\u0010-\u001A\u00020\u00052\u0006\u0010\u000E\u001A\u00020\rH$\u00A2\u0006\u0004\b0\u00101R\u001A\u00103\u001A\u0002028\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\b3\u00104\u001A\u0004\b5\u00106R\u001E\u00108\u001A\u000607R\u00020\u00008\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010;R\u001E\u0010=\u001A\u00060<R\u00020\u00008\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@R\u001E\u0010B\u001A\u00060AR\u00020\u00008\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\bB\u0010C\u001A\u0004\bD\u0010ER\"\u0010F\u001A\u00020\u001F8\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bF\u0010G\u001A\u0004\b\u001B\u0010H\"\u0004\bI\u0010\"R\"\u0010J\u001A\u00020\u00128\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bJ\u0010K\u001A\u0004\bL\u0010M\"\u0004\bN\u0010\u0016R\"\u0010O\u001A\u00020\u00178\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010\u0019R\"\u0010T\u001A\u00020\u00058\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bT\u0010U\u001A\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010Z\u00A8\u0006c"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase;", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScroll;", "Landroid/view/View$OnTouchListener;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "viewAdapter", "", "decelerateFactor", "touchDragRatioFwd", "touchDragRatioBck", "<init>", "(Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;FFF)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;", "listener", "Lkotlin/L;", "setOverScrollStateListener", "(Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;)V", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;", "setOverScrollUpdateListener", "(Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;)V", "", "getCurrentState", "()I", "getView", "()Landroid/view/View;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "state", "issueStateTransition", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;)V", "attach", "()V", "detach", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "createMotionAttributes", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "createAnimationAttributes", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "view", "offset", "translateView", "(Landroid/view/View;F)V", "translateViewAndEvent", "(Landroid/view/View;FLandroid/view/MotionEvent;)V", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollStartAttributes;", "startAttr", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollStartAttributes;", "getStartAttr", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollStartAttributes;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IdleState;", "idleState", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IdleState;", "getIdleState", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IdleState;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollingState;", "overScrollingState", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollingState;", "getOverScrollingState", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollingState;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$BounceBackState;", "bounceBackState", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$BounceBackState;", "getBounceBackState", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$BounceBackState;", "currentState", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "setCurrentState", "stateListener", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;", "getStateListener", "()Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;", "setStateListener", "updateListener", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;", "getUpdateListener", "()Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;", "setUpdateListener", "velocity", "F", "getVelocity", "()F", "setVelocity", "(F)V", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "Companion", "AnimationAttributes", "BounceBackState", "IDecoratorState", "IdleState", "MotionAttributes", "OverScrollStartAttributes", "OverScrollingState", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class OverScrollBounceEffectBase implements View.OnTouchListener, IOverScroll {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\b$\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR0\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u000B\u0010\f\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\"\u0010\u0011\u001A\u00020\n8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001A\u00020\n8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001A\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lkotlin/L;", "init", "(Landroid/view/View;)V", "Landroid/util/Property;", "", "property", "Landroid/util/Property;", "getProperty", "()Landroid/util/Property;", "setProperty", "(Landroid/util/Property;)V", "absOffset", "F", "getAbsOffset", "()F", "setAbsOffset", "(F)V", "maxOffset", "getMaxOffset", "setMaxOffset", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static abstract class AnimationAttributes {
        private float absOffset;
        private float maxOffset;
        private Property property;

        public AnimationAttributes() {
            super();
        }

        public final float getAbsOffset() {
            return this.absOffset;
        }

        public final float getMaxOffset() {
            return this.maxOffset;
        }

        public final Property getProperty() {
            return this.property;
        }

        public abstract void init(View arg1);

        public final void setAbsOffset(float f) {
            this.absOffset = f;
        }

        public final void setMaxOffset(float f) {
            this.maxOffset = f;
        }

        public final void setProperty(Property property0) {
            this.property = property0;
        }
    }

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0084\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000F\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\t\u0010\nJ\'\u0010\u0011\u001A\u00020\u00102\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0016\u001A\u00020\u0001H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001F\u0010\u001EJ\u0017\u0010!\u001A\u00020\u00172\u0006\u0010 \u001A\u00020\bH\u0016\u00A2\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001A\u00020\u00172\u0006\u0010 \u001A\u00020#H\u0016\u00A2\u0006\u0004\b$\u0010%J\u0017\u0010&\u001A\u00020\u00172\u0006\u0010 \u001A\u00020\bH\u0016\u00A2\u0006\u0004\b&\u0010\"J\u0017\u0010\'\u001A\u00020\u00172\u0006\u0010 \u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\'\u0010\"J\u0017\u0010(\u001A\u00020\u00172\u0006\u0010 \u001A\u00020\bH\u0016\u00A2\u0006\u0004\b(\u0010\"R\u0014\u0010*\u001A\u00020)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001A\u00020.8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u00103\u001A\u00020\r8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b1\u00102\u00A8\u00064"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$BounceBackState;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "", "mDecelerateFactor", "<init>", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase;F)V", "Landroid/animation/Animator;", "createAnimator", "()Landroid/animation/Animator;", "Landroid/view/View;", "view", "", "slowdownDuration", "slowdownEndOffset", "Landroid/animation/ObjectAnimator;", "createSlowdownAnimator", "(Landroid/view/View;IF)Landroid/animation/ObjectAnimator;", "startOffset", "createBounceBackAnimator", "(F)Landroid/animation/ObjectAnimator;", "fromState", "Lkotlin/L;", "handleEntryTransition", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;)V", "Landroid/view/MotionEvent;", "event", "", "handleMoveTouchEvent", "(Landroid/view/MotionEvent;)Z", "handleUpOrCancelTouchEvent", "animation", "onAnimationEnd", "(Landroid/animation/Animator;)V", "Landroid/animation/ValueAnimator;", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "onAnimationStart", "onAnimationCancel", "onAnimationRepeat", "Landroid/view/animation/Interpolator;", "bounceBackInterpolator", "Landroid/view/animation/Interpolator;", "doubleDecelerateFactor", "F", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "animAttributes", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "getStateId", "()I", "stateId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class BounceBackState implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, IDecoratorState {
        private final AnimationAttributes animAttributes;
        private final Interpolator bounceBackInterpolator;
        private final float doubleDecelerateFactor;
        private final float mDecelerateFactor;

        public BounceBackState(OverScrollBounceEffectBase overScrollBounceEffectBase0, float f) {
            OverScrollBounceEffectBase.this = overScrollBounceEffectBase0;
            super();
            this.mDecelerateFactor = f;
            this.bounceBackInterpolator = new DecelerateInterpolator();
            this.doubleDecelerateFactor = f * 2.0f;
            this.animAttributes = overScrollBounceEffectBase0.createAnimationAttributes();
        }

        private final Animator createAnimator() {
            View view0 = OverScrollBounceEffectBase.this.viewAdapter.getView();
            this.animAttributes.init(view0);
            float f = 0.0f;
            if(OverScrollBounceEffectBase.this.getVelocity() != 0.0f && (OverScrollBounceEffectBase.this.getVelocity() >= 0.0f || !OverScrollBounceEffectBase.this.getStartAttr().getDir()) && (OverScrollBounceEffectBase.this.getVelocity() <= 0.0f || OverScrollBounceEffectBase.this.getStartAttr().getDir())) {
                float f1 = -OverScrollBounceEffectBase.this.getVelocity() / this.mDecelerateFactor;
                if(f1 >= 0.0f) {
                    f = f1;
                }
                float f2 = this.animAttributes.getAbsOffset() + OverScrollBounceEffectBase.this.getVelocity() * -OverScrollBounceEffectBase.this.getVelocity() / this.doubleDecelerateFactor;
                ObjectAnimator objectAnimator0 = this.createSlowdownAnimator(view0, ((int)f), f2);
                ObjectAnimator objectAnimator1 = this.createBounceBackAnimator(f2);
                Animator animator0 = new AnimatorSet();
                ((AnimatorSet)animator0).playSequentially(new Animator[]{objectAnimator0, objectAnimator1});
                return animator0;
            }
            return this.createBounceBackAnimator(this.animAttributes.getAbsOffset());
        }

        private final ObjectAnimator createBounceBackAnimator(float f) {
            ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(OverScrollBounceEffectBase.this.viewAdapter.getView(), this.animAttributes.getProperty(), new float[]{OverScrollBounceEffectBase.this.getStartAttr().getAbsOffset()});
            A.checkNotNullExpressionValue(objectAnimator0, "bounceBackAnim");
            objectAnimator0.setDuration(((long)Math.max(((int)(Math.abs(f) / this.animAttributes.getMaxOffset() * 800.0f)), 200)));
            objectAnimator0.setInterpolator(this.bounceBackInterpolator);
            objectAnimator0.addUpdateListener(this);
            return objectAnimator0;
        }

        private final ObjectAnimator createSlowdownAnimator(View view0, int v, float f) {
            ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(view0, this.animAttributes.getProperty(), new float[]{f});
            A.checkNotNullExpressionValue(objectAnimator0, "slowdownAnim");
            objectAnimator0.setDuration(((long)v));
            objectAnimator0.setInterpolator(this.bounceBackInterpolator);
            objectAnimator0.addUpdateListener(this);
            return objectAnimator0;
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public int getStateId() [...] // Inlined contents

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public void handleEntryTransition(IDecoratorState overScrollBounceEffectBase$IDecoratorState0) {
            A.checkNotNullParameter(overScrollBounceEffectBase$IDecoratorState0, "fromState");
            int v = overScrollBounceEffectBase$IDecoratorState0.getStateId();
            OverScrollBounceEffectBase.this.getStateListener().onOverScrollStateChange(OverScrollBounceEffectBase.this, v, 3);
            Animator animator0 = this.createAnimator();
            animator0.addListener(this);
            animator0.start();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleMoveTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            return true;
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleUpOrCancelTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            return true;
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationCancel(Animator animator0) {
            A.checkNotNullParameter(animator0, "animation");
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationEnd(Animator animator0) {
            A.checkNotNullParameter(animator0, "animation");
            IdleState overScrollBounceEffectBase$IdleState0 = OverScrollBounceEffectBase.this.getIdleState();
            OverScrollBounceEffectBase.this.issueStateTransition(overScrollBounceEffectBase$IdleState0);
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationRepeat(Animator animator0) {
            A.checkNotNullParameter(animator0, "animation");
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationStart(Animator animator0) {
            A.checkNotNullParameter(animator0, "animation");
        }

        @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            A.checkNotNullParameter(valueAnimator0, "animation");
            IOverScrollUpdateListener iOverScrollUpdateListener0 = OverScrollBounceEffectBase.this.getUpdateListener();
            OverScrollBounceEffectBase overScrollBounceEffectBase0 = OverScrollBounceEffectBase.this;
            Object object0 = valueAnimator0.getAnimatedValue();
            if(!(object0 instanceof Float)) {
                object0 = null;
            }
            iOverScrollUpdateListener0.onOverScrollUpdate(overScrollBounceEffectBase0, 3, (((Float)object0) == null ? 0.0f : ((float)(((Float)object0)))));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0084T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\bX\u0084T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$Companion;", "", "()V", "DEFAULT_DECELERATE_FACTOR", "", "DEFAULT_TOUCH_DRAG_MOVE_RATIO_BCK", "DEFAULT_TOUCH_DRAG_MOVE_RATIO_FWD", "MAX_BOUNCE_BACK_DURATION_MS", "", "MIN_BOUNCE_BACK_DURATION_MS", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bd\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0000H&¢\u0006\u0004\b\n\u0010\u000BR\u0014\u0010\u000F\u001A\u00020\f8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\r\u0010\u000E¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "", "Landroid/view/MotionEvent;", "event", "", "handleMoveTouchEvent", "(Landroid/view/MotionEvent;)Z", "handleUpOrCancelTouchEvent", "fromState", "Lkotlin/L;", "handleEntryTransition", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;)V", "", "getStateId", "()I", "stateId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface IDecoratorState {
        int getStateId();

        void handleEntryTransition(IDecoratorState arg1);

        boolean handleMoveTouchEvent(MotionEvent arg1);

        boolean handleUpOrCancelTouchEvent(MotionEvent arg1);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0084\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0014\u001A\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IdleState;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "<init>", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase;)V", "Landroid/view/MotionEvent;", "event", "", "handleMoveTouchEvent", "(Landroid/view/MotionEvent;)Z", "handleUpOrCancelTouchEvent", "fromState", "Lkotlin/L;", "handleEntryTransition", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;)V", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "moveAttr", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "", "getStateId", "()I", "stateId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class IdleState implements IDecoratorState {
        private final MotionAttributes moveAttr;

        public IdleState(OverScrollBounceEffectBase overScrollBounceEffectBase0) {
            OverScrollBounceEffectBase.this = overScrollBounceEffectBase0;
            super();
            this.moveAttr = overScrollBounceEffectBase0.createMotionAttributes();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public int getStateId() [...] // Inlined contents

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public void handleEntryTransition(IDecoratorState overScrollBounceEffectBase$IDecoratorState0) {
            A.checkNotNullParameter(overScrollBounceEffectBase$IDecoratorState0, "fromState");
            int v = overScrollBounceEffectBase$IDecoratorState0.getStateId();
            OverScrollBounceEffectBase.this.getStateListener().onOverScrollStateChange(OverScrollBounceEffectBase.this, v, 0);
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleMoveTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            View view0 = OverScrollBounceEffectBase.this.viewAdapter.getView();
            if(!this.moveAttr.init(view0, motionEvent0)) {
                return false;
            }
            if(OverScrollBounceEffectBase.this.viewAdapter.isInAbsoluteStart() && this.moveAttr.getDir() && OverScrollBounceEffectBase.this.getDisableDragFwd()) {
                return false;
            }
            if(OverScrollBounceEffectBase.this.viewAdapter.isInAbsoluteEnd() && !this.moveAttr.getDir() && OverScrollBounceEffectBase.this.getDisableDragBck()) {
                return false;
            }
            if(OverScrollBounceEffectBase.this.viewAdapter.isInAbsoluteStart() && this.moveAttr.getDir() || OverScrollBounceEffectBase.this.viewAdapter.isInAbsoluteEnd() && !this.moveAttr.getDir()) {
                int v = motionEvent0.getPointerId(0);
                OverScrollBounceEffectBase.this.getStartAttr().setPointerId(v);
                OverScrollBounceEffectBase.this.getStartAttr().setAbsOffset(this.moveAttr.getAbsOffset());
                OverScrollBounceEffectBase.this.getStartAttr().setDir(this.moveAttr.getDir());
                OverScrollBounceEffectBase.this.issueStateTransition(OverScrollBounceEffectBase.this.getOverScrollingState());
                return OverScrollBounceEffectBase.this.getOverScrollingState().handleMoveTouchEvent(motionEvent0);
            }
            return false;
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleUpOrCancelTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            return false;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b$\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u0016H&R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR\u001A\u0010\f\u001A\u00020\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "", "()V", "absOffset", "", "getAbsOffset", "()F", "setAbsOffset", "(F)V", "deltaOffset", "getDeltaOffset", "setDeltaOffset", "dir", "", "getDir", "()Z", "setDir", "(Z)V", "init", "view", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static abstract class MotionAttributes {
        private float absOffset;
        private float deltaOffset;
        private boolean dir;

        public MotionAttributes() {
            super();
        }

        public final float getAbsOffset() {
            return this.absOffset;
        }

        public final float getDeltaOffset() {
            return this.deltaOffset;
        }

        public final boolean getDir() {
            return this.dir;
        }

        public abstract boolean init(View arg1, MotionEvent arg2);

        public final void setAbsOffset(float f) {
            this.absOffset = f;
        }

        public final void setDeltaOffset(float f) {
            this.deltaOffset = f;
        }

        public final void setDir(boolean z) {
            this.dir = z;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001A\u0010\u000F\u001A\u00020\u0010X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollStartAttributes;", "", "()V", "absOffset", "", "getAbsOffset", "()F", "setAbsOffset", "(F)V", "dir", "", "getDir", "()Z", "setDir", "(Z)V", "pointerId", "", "getPointerId", "()I", "setPointerId", "(I)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class OverScrollStartAttributes {
        private float absOffset;
        private boolean dir;
        private int pointerId;

        public OverScrollStartAttributes() {
            super();
        }

        public final float getAbsOffset() {
            return this.absOffset;
        }

        public final boolean getDir() {
            return this.dir;
        }

        public final int getPointerId() {
            return this.pointerId;
        }

        public final void setAbsOffset(float f) {
            this.absOffset = f;
        }

        public final void setDir(boolean z) {
            this.dir = z;
        }

        public final void setPointerId(int v) {
            this.pointerId = v;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0084\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\f\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0001H\u0016¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0012\u001A\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00148\u0016@RX\u0096\u000E¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001AR\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$OverScrollingState;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;", "", "touchDragRatioFwd", "touchDragRatioBck", "<init>", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase;FF)V", "Landroid/view/MotionEvent;", "event", "", "handleMoveTouchEvent", "(Landroid/view/MotionEvent;)Z", "handleUpOrCancelTouchEvent", "fromState", "Lkotlin/L;", "handleEntryTransition", "(Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$IDecoratorState;)V", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "moveAttr", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "", "<set-?>", "stateId", "I", "getStateId", "()I", "F", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class OverScrollingState implements IDecoratorState {
        private final MotionAttributes moveAttr;
        private int stateId;
        private final float touchDragRatioBck;
        private final float touchDragRatioFwd;

        public OverScrollingState(OverScrollBounceEffectBase overScrollBounceEffectBase0, float f, float f1) {
            OverScrollBounceEffectBase.this = overScrollBounceEffectBase0;
            super();
            this.touchDragRatioFwd = f;
            this.touchDragRatioBck = f1;
            this.moveAttr = overScrollBounceEffectBase0.createMotionAttributes();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public int getStateId() {
            return this.stateId;
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public void handleEntryTransition(IDecoratorState overScrollBounceEffectBase$IDecoratorState0) {
            A.checkNotNullParameter(overScrollBounceEffectBase$IDecoratorState0, "fromState");
            this.stateId = OverScrollBounceEffectBase.this.getStartAttr().getDir() ? 1 : 2;
            int v = overScrollBounceEffectBase$IDecoratorState0.getStateId();
            OverScrollBounceEffectBase.this.getStateListener().onOverScrollStateChange(OverScrollBounceEffectBase.this, v, this.getStateId());
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleMoveTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            if(OverScrollBounceEffectBase.this.getStartAttr().getPointerId() != motionEvent0.getPointerId(0)) {
                OverScrollBounceEffectBase.this.issueStateTransition(OverScrollBounceEffectBase.this.getBounceBackState());
                return true;
            }
            View view0 = OverScrollBounceEffectBase.this.viewAdapter.getView();
            if(!this.moveAttr.init(view0, motionEvent0)) {
                return true;
            }
            boolean z = OverScrollBounceEffectBase.this.getStartAttr().getDir();
            float f = this.moveAttr.getDeltaOffset() / (this.moveAttr.getDir() == z ? this.touchDragRatioFwd : this.touchDragRatioBck);
            float f1 = this.moveAttr.getAbsOffset() + f;
            if(OverScrollBounceEffectBase.this.getStartAttr().getDir() && !this.moveAttr.getDir() && f1 <= OverScrollBounceEffectBase.this.getStartAttr().getAbsOffset() || !OverScrollBounceEffectBase.this.getStartAttr().getDir() && this.moveAttr.getDir() && f1 >= OverScrollBounceEffectBase.this.getStartAttr().getAbsOffset()) {
                float f2 = OverScrollBounceEffectBase.this.getStartAttr().getAbsOffset();
                OverScrollBounceEffectBase.this.translateViewAndEvent(view0, f2, motionEvent0);
                OverScrollBounceEffectBase.this.getUpdateListener().onOverScrollUpdate(OverScrollBounceEffectBase.this, this.getStateId(), 0.0f);
                OverScrollBounceEffectBase.this.issueStateTransition(OverScrollBounceEffectBase.this.getIdleState());
                return true;
            }
            if(view0.getParent() != null) {
                view0.getParent().requestDisallowInterceptTouchEvent(true);
            }
            long v = motionEvent0.getEventTime() - motionEvent0.getHistoricalEventTime(0);
            if(v > 0L) {
                OverScrollBounceEffectBase.this.setVelocity(f / ((float)v));
            }
            OverScrollBounceEffectBase.this.translateView(view0, f1);
            OverScrollBounceEffectBase.this.getUpdateListener().onOverScrollUpdate(OverScrollBounceEffectBase.this, this.getStateId(), f1);
            return true;
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$IDecoratorState
        public boolean handleUpOrCancelTouchEvent(MotionEvent motionEvent0) {
            A.checkNotNullParameter(motionEvent0, "event");
            OverScrollBounceEffectBase.this.issueStateTransition(OverScrollBounceEffectBase.this.getBounceBackState());
            return false;
        }
    }

    public static final Companion Companion = null;
    public static final float DEFAULT_DECELERATE_FACTOR = -2.0f;
    public static final float DEFAULT_TOUCH_DRAG_MOVE_RATIO_BCK = 1.0f;
    public static final float DEFAULT_TOUCH_DRAG_MOVE_RATIO_FWD = 3.0f;
    protected static final int MAX_BOUNCE_BACK_DURATION_MS = 800;
    protected static final int MIN_BOUNCE_BACK_DURATION_MS = 200;
    private final BounceBackState bounceBackState;
    private IDecoratorState currentState;
    private final IdleState idleState;
    private final OverScrollingState overScrollingState;
    private final OverScrollStartAttributes startAttr;
    private IOverScrollStateListener stateListener;
    private IOverScrollUpdateListener updateListener;
    private float velocity;
    private final IOverScrollAdapter viewAdapter;

    static {
        OverScrollBounceEffectBase.Companion = new Companion(null);
    }

    public OverScrollBounceEffectBase(IOverScrollAdapter iOverScrollAdapter0, float f, float f1, float f2) {
        A.checkNotNullParameter(iOverScrollAdapter0, "viewAdapter");
        super();
        this.viewAdapter = iOverScrollAdapter0;
        this.startAttr = new OverScrollStartAttributes();
        this.stateListener = new OverScrollStateListenerStub();
        this.updateListener = new OverScrollUpdateListenerStub();
        this.bounceBackState = new BounceBackState(this, f);
        this.overScrollingState = new OverScrollingState(this, f1, f2);
        IdleState overScrollBounceEffectBase$IdleState0 = new IdleState(this);
        this.idleState = overScrollBounceEffectBase$IdleState0;
        this.currentState = overScrollBounceEffectBase$IdleState0;
        this.attach();
    }

    public final void attach() {
        this.getView().setOnTouchListener(this);
        this.getView().setOverScrollMode(2);
    }

    public abstract AnimationAttributes createAnimationAttributes();

    public abstract MotionAttributes createMotionAttributes();

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public void detach() {
        if(this.currentState != this.idleState) {
            PlayerLog.w("Decorator detached while over-scroll is in effect. You might want to add a precondition of that getCurrentState()==STATE_IDLE, first.", new Object[0]);
        }
        this.getView().setOnTouchListener(null);
        this.getView().setOverScrollMode(0);
    }

    public final BounceBackState getBounceBackState() {
        return this.bounceBackState;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public int getCurrentState() {
        return this.currentState.getStateId();
    }

    public final IDecoratorState getCurrentState() {
        return this.currentState;
    }

    public final IdleState getIdleState() {
        return this.idleState;
    }

    public final OverScrollingState getOverScrollingState() {
        return this.overScrollingState;
    }

    public final OverScrollStartAttributes getStartAttr() {
        return this.startAttr;
    }

    public final IOverScrollStateListener getStateListener() {
        return this.stateListener;
    }

    public final IOverScrollUpdateListener getUpdateListener() {
        return this.updateListener;
    }

    public final float getVelocity() {
        return this.velocity;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public View getView() {
        return this.viewAdapter.getView();
    }

    public final void issueStateTransition(IDecoratorState overScrollBounceEffectBase$IDecoratorState0) {
        A.checkNotNullParameter(overScrollBounceEffectBase$IDecoratorState0, "state");
        IDecoratorState overScrollBounceEffectBase$IDecoratorState1 = this.currentState;
        this.currentState = overScrollBounceEffectBase$IDecoratorState0;
        overScrollBounceEffectBase$IDecoratorState0.handleEntryTransition(overScrollBounceEffectBase$IDecoratorState1);
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(view0, "v");
        A.checkNotNullParameter(motionEvent0, "event");
        switch(motionEvent0.getAction()) {
            case 2: {
                return this.currentState.handleMoveTouchEvent(motionEvent0);
            }
            case 1: 
            case 3: {
                return this.currentState.handleUpOrCancelTouchEvent(motionEvent0);
            }
            default: {
                return false;
            }
        }
    }

    public final void setCurrentState(IDecoratorState overScrollBounceEffectBase$IDecoratorState0) {
        A.checkNotNullParameter(overScrollBounceEffectBase$IDecoratorState0, "<set-?>");
        this.currentState = overScrollBounceEffectBase$IDecoratorState0;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public void setOverScrollStateListener(IOverScrollStateListener iOverScrollStateListener0) {
        if(iOverScrollStateListener0 == null) {
            iOverScrollStateListener0 = new OverScrollStateListenerStub();
        }
        this.stateListener = iOverScrollStateListener0;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public void setOverScrollUpdateListener(IOverScrollUpdateListener iOverScrollUpdateListener0) {
        if(iOverScrollUpdateListener0 == null) {
            iOverScrollUpdateListener0 = new OverScrollUpdateListenerStub();
        }
        this.updateListener = iOverScrollUpdateListener0;
    }

    public final void setStateListener(IOverScrollStateListener iOverScrollStateListener0) {
        A.checkNotNullParameter(iOverScrollStateListener0, "<set-?>");
        this.stateListener = iOverScrollStateListener0;
    }

    public final void setUpdateListener(IOverScrollUpdateListener iOverScrollUpdateListener0) {
        A.checkNotNullParameter(iOverScrollUpdateListener0, "<set-?>");
        this.updateListener = iOverScrollUpdateListener0;
    }

    public final void setVelocity(float f) {
        this.velocity = f;
    }

    public abstract void translateView(View arg1, float arg2);

    public abstract void translateViewAndEvent(View arg1, float arg2, MotionEvent arg3);
}

