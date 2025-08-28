package com.kakao.tv.player.widget.list.overscroll;

import android.view.MotionEvent;
import android.view.View;
import com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0002$%B-\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0014¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0014¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0012\u001A\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\'\u0010\u0018\u001A\u00020\u00132\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0012\u001A\u00020\u00042\u0006\u0010\u0017\u001A\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001B\u001A\u00020\u001A8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 R\"\u0010!\u001A\u00020\u001A8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b!\u0010\u001C\u001A\u0004\b\"\u0010\u001E\"\u0004\b#\u0010 ¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/HorizontalOverScrollBounceEffect;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "viewAdapter", "", "touchDragRatioFwd", "touchDragRatioBck", "decelerateFactor", "<init>", "(Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;FFF)V", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "createMotionAttributes", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "createAnimationAttributes", "()Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "Landroid/view/View;", "view", "offset", "Lkotlin/L;", "translateView", "(Landroid/view/View;F)V", "Landroid/view/MotionEvent;", "event", "translateViewAndEvent", "(Landroid/view/View;FLandroid/view/MotionEvent;)V", "", "disableDragFwd", "Z", "getDisableDragFwd", "()Z", "setDisableDragFwd", "(Z)V", "disableDragBck", "getDisableDragBck", "setDisableDragBck", "AnimationAttributesHorizontal", "MotionAttributesHorizontal", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class HorizontalOverScrollBounceEffect extends OverScrollBounceEffectBase {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/HorizontalOverScrollBounceEffect$AnimationAttributesHorizontal;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$AnimationAttributes;", "<init>", "()V", "Landroid/view/View;", "view", "Lkotlin/L;", "init", "(Landroid/view/View;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    static final class AnimationAttributesHorizontal extends AnimationAttributes {
        public AnimationAttributesHorizontal() {
            super();
            this.setProperty(View.TRANSLATION_X);
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$AnimationAttributes
        public void init(View view0) {
            A.checkNotNullParameter(view0, "view");
            this.setAbsOffset(view0.getTranslationX());
            this.setMaxOffset(((float)view0.getWidth()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/HorizontalOverScrollBounceEffect$MotionAttributesHorizontal;", "Lcom/kakao/tv/player/widget/list/overscroll/OverScrollBounceEffectBase$MotionAttributes;", "()V", "init", "", "view", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    static final class MotionAttributesHorizontal extends MotionAttributes {
        public MotionAttributesHorizontal() {
            super();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase$MotionAttributes
        public boolean init(View view0, MotionEvent motionEvent0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(motionEvent0, "event");
            boolean z = false;
            if(motionEvent0.getHistorySize() == 0) {
                return false;
            }
            float f = motionEvent0.getY(0);
            float f1 = motionEvent0.getHistoricalY(0, 0);
            float f2 = motionEvent0.getX(0) - motionEvent0.getHistoricalX(0, 0);
            if(Math.abs(f2) < Math.abs(f - f1)) {
                return false;
            }
            this.setAbsOffset(view0.getTranslationX());
            this.setDeltaOffset(f2);
            if(Float.compare(this.getDeltaOffset(), 0.0f) > 0) {
                z = true;
            }
            this.setDir(z);
            return true;
        }
    }

    private boolean disableDragBck;
    private boolean disableDragFwd;

    public HorizontalOverScrollBounceEffect(IOverScrollAdapter iOverScrollAdapter0, float f, float f1, float f2) {
        A.checkNotNullParameter(iOverScrollAdapter0, "viewAdapter");
        super(iOverScrollAdapter0, f2, f, f1);
    }

    public HorizontalOverScrollBounceEffect(IOverScrollAdapter iOverScrollAdapter0, float f, float f1, float f2, int v, s s0) {
        if((v & 2) != 0) {
            f = 3.0f;
        }
        if((v & 4) != 0) {
            f1 = 1.0f;
        }
        if((v & 8) != 0) {
            f2 = -2.0f;
        }
        this(iOverScrollAdapter0, f, f1, f2);
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase
    public AnimationAttributes createAnimationAttributes() {
        return new AnimationAttributesHorizontal();
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase
    public MotionAttributes createMotionAttributes() {
        return new MotionAttributesHorizontal();
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public boolean getDisableDragBck() {
        return this.disableDragBck;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public boolean getDisableDragFwd() {
        return this.disableDragFwd;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public void setDisableDragBck(boolean z) {
        this.disableDragBck = z;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.IOverScroll
    public void setDisableDragFwd(boolean z) {
        this.disableDragFwd = z;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase
    public void translateView(View view0, float f) {
        A.checkNotNullParameter(view0, "view");
        view0.setTranslationX(f);
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.OverScrollBounceEffectBase
    public void translateViewAndEvent(View view0, float f, MotionEvent motionEvent0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(motionEvent0, "event");
        view0.setTranslationX(f);
        motionEvent0.offsetLocation(f - motionEvent0.getX(0), 0.0f);
    }
}

