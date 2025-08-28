package com.kakao.tv.player.widget;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import com.kakao.tv.player.R.dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u00016\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\n\u0010\tJ\u000F\u0010\u000B\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\u000B\u0010\tJ\u0015\u0010\u000E\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0012\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u00072\u0006\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001A\u00020\u00072\u0006\u0010\u0018\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u0019\u0010\u000FJ\u0019\u0010\u001C\u001A\u00020\u00072\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001E\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010 \u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b \u0010\tJ\u000F\u0010!\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b!\u0010\tJ\u000F\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b#\u0010$R\u0014\u0010&\u001A\u00020%8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u0014\u0010)\u001A\u00020(8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001A\u00020+8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001A\u00020+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001A\u00020+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u0010-R\u001C\u00102\u001A\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001A\u0002068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001A\u0002098\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001A\u00020\"8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001A\u00020\f8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001A\u00020\f8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b@\u0010?\u00A8\u0006B"}, d2 = {"Lcom/kakao/tv/player/widget/ProgressDrawable;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/L;", "updateRect", "()V", "updatePath", "updateAngle", "", "color", "setProgressColor", "(I)V", "", "duration", "setDuration", "(J)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "Landroid/graphics/ColorFilter;", "cf", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "start", "stop", "", "isRunning", "()Z", "Landroid/graphics/Path;", "progressPath", "Landroid/graphics/Path;", "Landroid/graphics/RectF;", "progressRect", "Landroid/graphics/RectF;", "", "progressWidth", "F", "progressSweepAngle", "progressRotateAngle", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "progressAnimator", "Landroid/animation/ValueAnimator;", "lastAnimatorTime", "J", "com/kakao/tv/player/widget/ProgressDrawable$progressAnimation$1", "progressAnimation", "Lcom/kakao/tv/player/widget/ProgressDrawable$progressAnimation$1;", "Landroid/graphics/Paint;", "progressPaint", "Landroid/graphics/Paint;", "isDownSizing", "Z", "minSize", "I", "maxSize", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ProgressDrawable extends Drawable implements Animatable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/ProgressDrawable$Companion;", "", "()V", "MAX_SWEEP_ANGLE", "", "MIN_SWEEP_ANGLE", "START_ANGLE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final float MAX_SWEEP_ANGLE = 150.0f;
    private static final float MIN_SWEEP_ANGLE = 0.0f;
    private static final float START_ANGLE = 90.0f;
    private boolean isDownSizing;
    private long lastAnimatorTime;
    private final int maxSize;
    private final int minSize;
    private final com.kakao.tv.player.widget.ProgressDrawable.progressAnimation.1 progressAnimation;
    private final ValueAnimator progressAnimator;
    private final Paint progressPaint;
    private final Path progressPath;
    private final RectF progressRect;
    private float progressRotateAngle;
    private float progressSweepAngle;
    private final float progressWidth;

    static {
        ProgressDrawable.Companion = new Companion(null);
    }

    public ProgressDrawable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.progressPath = new Path();
        this.progressRect = new RectF();
        Resources resources0 = context0.getResources();
        A.checkNotNullExpressionValue(resources0, "context.resources");
        float f = resources0.getDisplayMetrics().density * 1.7f;
        this.progressWidth = f;
        this.progressSweepAngle = 150.0f;
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 360.0f});
        valueAnimator0.setDuration(700L);
        valueAnimator0.setInterpolator(new LinearInterpolator());
        valueAnimator0.setRepeatMode(1);
        valueAnimator0.setRepeatCount(-1);
        valueAnimator0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            {
                ProgressDrawable.this = progressDrawable0;
                super();
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
                A.checkNotNullExpressionValue(valueAnimator0, "it");
                long v = valueAnimator0.getCurrentPlayTime();
                ProgressDrawable.access$setLastAnimatorTime$p(ProgressDrawable.this, v);
                ProgressDrawable progressDrawable0 = ProgressDrawable.this;
                Object object0 = valueAnimator0.getAnimatedValue();
                if(object0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                }
                ProgressDrawable.access$setProgressRotateAngle$p(progressDrawable0, ((float)(((Float)object0))));
                ProgressDrawable.this.invalidateSelf();
            }
        });
        this.progressAnimator = valueAnimator0;
        com.kakao.tv.player.widget.ProgressDrawable.progressAnimation.1 progressDrawable$progressAnimation$10 = new Animation() {
            {
                ProgressDrawable.this = progressDrawable0;
                super();
            }

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
                A.checkNotNullParameter(transformation0, "t");
                ProgressDrawable.access$setProgressRotateAngle$p(ProgressDrawable.this, f * 360.0f);
                ProgressDrawable.this.invalidateSelf();
            }
        };
        progressDrawable$progressAnimation$10.setDuration(700L);
        progressDrawable$progressAnimation$10.setInterpolator(new LinearInterpolator());
        progressDrawable$progressAnimation$10.setRepeatMode(1);
        progressDrawable$progressAnimation$10.setRepeatCount(-1);
        this.progressAnimation = progressDrawable$progressAnimation$10;
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setColor(-1);
        paint0.setStrokeWidth(f);
        paint0.setStrokeCap(Paint.Cap.ROUND);
        paint0.setStyle(Paint.Style.STROKE);
        this.progressPaint = paint0;
        this.minSize = context0.getResources().getDimensionPixelSize(dimen.kakaotv_progress_min_width_height);
        this.maxSize = context0.getResources().getDimensionPixelSize(dimen.kakaotv_progress_max_width_height);
    }

    public static final long access$getLastAnimatorTime$p(ProgressDrawable progressDrawable0) {
        return progressDrawable0.lastAnimatorTime;
    }

    public static final float access$getProgressRotateAngle$p(ProgressDrawable progressDrawable0) {
        return progressDrawable0.progressRotateAngle;
    }

    public static final void access$setLastAnimatorTime$p(ProgressDrawable progressDrawable0, long v) {
        progressDrawable0.lastAnimatorTime = v;
    }

    public static final void access$setProgressRotateAngle$p(ProgressDrawable progressDrawable0, float f) {
        progressDrawable0.progressRotateAngle = f;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        this.updateRect();
        this.updateAngle();
        this.updatePath();
        canvas0.rotate(this.progressRotateAngle, this.getBounds().exactCenterX(), this.getBounds().exactCenterY());
        canvas0.drawPath(this.progressPath, this.progressPaint);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return false;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public final void setDuration(long v) {
        A.checkNotNullExpressionValue(this.progressAnimator, "progressAnimator");
        this.progressAnimator.setDuration(v);
    }

    public final void setProgressColor(int v) {
        this.progressPaint.setColor(v);
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        long v = this.lastAnimatorTime;
        this.progressAnimator.start();
        A.checkNotNullExpressionValue(this.progressAnimator, "progressAnimator");
        this.progressAnimator.setCurrentPlayTime(v);
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        this.progressAnimator.cancel();
    }

    private final void updateAngle() {
        if(this.isDownSizing) {
            float f = this.progressSweepAngle - 1.5f;
            this.progressSweepAngle = f;
            if(f <= 0.0f) {
                this.progressSweepAngle = 0.0f;
                this.isDownSizing = false;
            }
        }
        else {
            float f1 = this.progressSweepAngle + 1.5f;
            this.progressSweepAngle = f1;
            if(f1 >= 150.0f) {
                this.progressSweepAngle = 150.0f;
                this.isDownSizing = true;
            }
        }
    }

    private final void updatePath() {
        this.progressPath.reset();
        this.progressPath.addArc(this.progressRect, 90.0f, this.progressSweepAngle);
        this.progressPath.addArc(this.progressRect, 270.0f, this.progressSweepAngle);
    }

    private final void updateRect() {
        int v = Math.min(this.getBounds().width(), this.getBounds().height()) > this.maxSize ? this.maxSize : this.minSize;
        float f = this.getBounds().exactCenterX();
        float f1 = this.getBounds().exactCenterY();
        float f2 = this.getBounds().exactCenterX();
        float f3 = this.getBounds().exactCenterY();
        this.progressRect.set(f - ((float)(v >> 1)) + this.progressWidth, f1 - ((float)(v >> 1)) + this.progressWidth, f2 + ((float)(v >> 1)) - this.progressWidth, f3 + ((float)(v >> 1)) - this.progressWidth);
    }
}

