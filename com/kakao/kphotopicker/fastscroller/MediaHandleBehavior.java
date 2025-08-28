package com.kakao.kphotopicker.fastscroller;

import a3.d;
import a3.h;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\nJ\u000F\u0010\f\u001A\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000F\u0010\r\u001A\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000ER\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000FR\u0016\u0010\u0011\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior;", "La3/d;", "La3/h;", "visibilityManager", "Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager;", "grabManager", "<init>", "(La3/h;Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager;)V", "Lkotlin/L;", "onHandleGrabbed", "()V", "onHandleReleased", "onScrollStarted", "onScrollFinished", "La3/h;", "Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager;", "", "isGrabbed", "Z", "HandleAnimationManager", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaHandleBehavior implements d {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000FB%\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\f\u001A\u00020\t¢\u0006\u0004\b\f\u0010\u000BR\u0018\u0010\u0005\u001A\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010\u000ER\u0018\u0010\u0006\u001A\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000E¢\u0006\u0006\n\u0004\b\u0006\u0010\u000E¨\u0006\u0010"}, d2 = {"Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager;", "", "Landroid/view/View;", "handle", "", "grabAnimator", "releaseAnimator", "<init>", "(Landroid/view/View;II)V", "Lkotlin/L;", "onGrab", "()V", "onRelease", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "Builder", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class HandleAnimationManager {
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001A\u00020\tJ\u0010\u0010\n\u001A\u00020\u00002\b\b\u0001\u0010\u0005\u001A\u00020\u0006J\u0010\u0010\u000B\u001A\u00020\u00002\b\b\u0001\u0010\u0007\u001A\u00020\u0006R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0006X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager$Builder;", "", "handle", "Landroid/view/View;", "(Landroid/view/View;)V", "grabAnimator", "", "releaseAnimator", "build", "Lcom/kakao/kphotopicker/fastscroller/MediaHandleBehavior$HandleAnimationManager;", "withGrabAnimator", "withReleaseAnimator", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Builder {
            private int grabAnimator;
            private final View handle;
            private int releaseAnimator;

            public Builder(View view0) {
                A.checkNotNullParameter(view0, "handle");
                super();
                this.handle = view0;
                this.grabAnimator = -1;
                this.releaseAnimator = -1;
            }

            public final HandleAnimationManager build() {
                return new HandleAnimationManager(this.handle, this.grabAnimator, this.releaseAnimator, null);
            }

            public final Builder withGrabAnimator(int v) {
                this.grabAnimator = v;
                return this;
            }

            public final Builder withReleaseAnimator(int v) {
                this.releaseAnimator = v;
                return this;
            }
        }

        private AnimatorSet grabAnimator;
        private AnimatorSet releaseAnimator;

        private HandleAnimationManager(View view0, int v, int v1) {
            super();
            if(v != -1) {
                Animator animator0 = AnimatorInflater.loadAnimator(view0.getContext(), v);
                A.checkNotNull(animator0, "null cannot be cast to non-null type android.animation.AnimatorSet");
                this.grabAnimator = (AnimatorSet)animator0;
                A.checkNotNull(((AnimatorSet)animator0));
                ((AnimatorSet)animator0).setTarget(view0);
            }
            if(v1 != -1) {
                Animator animator1 = AnimatorInflater.loadAnimator(view0.getContext(), v1);
                A.checkNotNull(animator1, "null cannot be cast to non-null type android.animation.AnimatorSet");
                this.releaseAnimator = (AnimatorSet)animator1;
                A.checkNotNull(((AnimatorSet)animator1));
                ((AnimatorSet)animator1).setTarget(view0);
            }
        }

        public HandleAnimationManager(View view0, int v, int v1, s s0) {
            this(view0, v, v1);
        }

        public final void onGrab() {
            AnimatorSet animatorSet0 = this.releaseAnimator;
            if(animatorSet0 != null) {
                animatorSet0.cancel();
            }
            AnimatorSet animatorSet1 = this.grabAnimator;
            if(animatorSet1 != null) {
                animatorSet1.start();
            }
        }

        public final void onRelease() {
            AnimatorSet animatorSet0 = this.grabAnimator;
            if(animatorSet0 != null) {
                animatorSet0.cancel();
            }
            AnimatorSet animatorSet1 = this.releaseAnimator;
            if(animatorSet1 != null) {
                animatorSet1.start();
            }
        }
    }

    private final HandleAnimationManager grabManager;
    private boolean isGrabbed;
    private final h visibilityManager;

    public MediaHandleBehavior(h h0, HandleAnimationManager mediaHandleBehavior$HandleAnimationManager0) {
        A.checkNotNullParameter(h0, "visibilityManager");
        A.checkNotNullParameter(mediaHandleBehavior$HandleAnimationManager0, "grabManager");
        super();
        this.visibilityManager = h0;
        this.grabManager = mediaHandleBehavior$HandleAnimationManager0;
    }

    @Override  // a3.d
    public void onHandleGrabbed() {
        this.isGrabbed = true;
        this.visibilityManager.show();
        this.grabManager.onGrab();
    }

    @Override  // a3.d
    public void onHandleReleased() {
        this.isGrabbed = false;
        this.visibilityManager.hide();
        this.grabManager.onRelease();
    }

    @Override  // a3.d
    public void onScrollFinished() {
        if(!this.isGrabbed) {
            this.visibilityManager.hide();
        }
    }

    @Override  // a3.d
    public void onScrollStarted() {
        this.visibilityManager.show();
    }
}

