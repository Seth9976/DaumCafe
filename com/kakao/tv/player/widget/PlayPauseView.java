package com.kakao.tv.player.widget;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.string;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\n2\u0006\u0010\u000E\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J7\u0010\u0017\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u00062\u0006\u0010\u0014\u001A\u00020\u00062\u0006\u0010\u0015\u001A\u00020\u00062\u0006\u0010\u0016\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\n2\u0006\u0010\u001A\u001A\u00020\u0019H\u0014\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001E\u001A\u00020\n2\u0006\u0010\u001D\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\r\u0010 \u001A\u00020\n\u00A2\u0006\u0004\b \u0010\fR\u001A\u0010#\u001A\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u001A\u0010%\u001A\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010&\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u0014\u0010(\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010\'R\u001C\u0010+\u001A\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001A\u00020-8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001A\u00020-8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001A\u0002018\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00105\u00A8\u00066"}, d2 = {"Lcom/kakao/tv/player/widget/PlayPauseView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "updatePoints", "()V", "", "value", "updatePath", "(F)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "selected", "setSelected", "(Z)V", "showNextAnimation", "", "Landroid/graphics/Point;", "pointPlay", "[Landroid/graphics/Point;", "pointPause", "shadowDistance", "I", "strokeWidth", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "valueAnimator", "Landroid/animation/ValueAnimator;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "paintShadow", "Landroid/graphics/Path;", "path", "Landroid/graphics/Path;", "showAnimation", "Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayPauseView extends View {
    private HashMap _$_findViewCache;
    private final Paint paint;
    private final Paint paintShadow;
    private final Path path;
    private final Point[] pointPause;
    private final Point[] pointPlay;
    private final int shadowDistance;
    private boolean showAnimation;
    private final int strokeWidth;
    private final ValueAnimator valueAnimator;

    public PlayPauseView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public PlayPauseView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public PlayPauseView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        Point[] arr_point = new Point[8];
        for(int v2 = 0; v2 < 8; ++v2) {
            arr_point[v2] = new Point();
        }
        this.pointPlay = arr_point;
        Point[] arr_point1 = new Point[8];
        for(int v1 = 0; v1 < 8; ++v1) {
            arr_point1[v1] = new Point();
        }
        this.pointPause = arr_point1;
        this.shadowDistance = context0.getResources().getDimensionPixelOffset(dimen.kakaotv_play_pause_view_shadow_distance);
        int v3 = context0.getResources().getDimensionPixelOffset(dimen.kakaotv_play_pause_view_rounded_radius_twice);
        this.strokeWidth = v3;
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator0.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator0.setDuration(200L);
        valueAnimator0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            {
                PlayPauseView.this = playPauseView0;
                super();
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
                PlayPauseView playPauseView0 = PlayPauseView.this;
                A.checkNotNullExpressionValue(valueAnimator0, "animation");
                Object object0 = valueAnimator0.getAnimatedValue();
                if(object0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                }
                PlayPauseView.access$updatePath(playPauseView0, ((float)(((Float)object0))));
                PlayPauseView.this.postInvalidateOnAnimation();
            }
        });
        this.valueAnimator = valueAnimator0;
        Paint paint0 = new Paint();
        paint0.setColor(-1);
        paint0.setAntiAlias(true);
        Paint.Cap paint$Cap0 = Paint.Cap.ROUND;
        paint0.setStrokeCap(paint$Cap0);
        Paint.Join paint$Join0 = Paint.Join.ROUND;
        paint0.setStrokeJoin(paint$Join0);
        paint0.setStrokeWidth(((float)v3));
        Paint.Style paint$Style0 = Paint.Style.FILL_AND_STROKE;
        paint0.setStyle(paint$Style0);
        this.paint = paint0;
        Paint paint1 = new Paint();
        paint1.setColor(0xFF000000);
        paint1.setAlpha(20);
        paint1.setAntiAlias(true);
        paint1.setStrokeCap(paint$Cap0);
        paint1.setStrokeJoin(paint$Join0);
        paint1.setStrokeWidth(((float)v3));
        paint1.setStyle(paint$Style0);
        this.paintShadow = paint1;
        this.path = new Path();
        this.setAccessibilityDelegate(new View.AccessibilityDelegate() {
            {
                PlayPauseView.this = playPauseView0;
                super();
            }

            @Override  // android.view.View$AccessibilityDelegate
            public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
                A.checkNotNullParameter(view0, "host");
                A.checkNotNullParameter(bundle0, "args");
                if(v == 0x40) {
                    view0.setContentDescription(PlayPauseView.this.getResources().getString((PlayPauseView.this.isSelected() ? string.content_description_pause : string.content_description_play)));
                }
                return super.performAccessibilityAction(view0, v, bundle0);
            }
        });
    }

    public PlayPauseView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    public static final void access$updatePath(PlayPauseView playPauseView0, float f) {
        playPauseView0.updatePath(f);
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        super.onDraw(canvas0);
        canvas0.save();
        canvas0.translate(0.0f, ((float)this.shadowDistance));
        canvas0.drawPath(this.path, this.paintShadow);
        canvas0.restore();
        canvas0.drawPath(this.path, this.paint);
    }

    @Override  // android.view.View
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(z) {
            this.updatePoints();
        }
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        if(this.showAnimation) {
            this.showAnimation = false;
            if(z) {
                this.valueAnimator.start();
                return;
            }
            this.valueAnimator.reverse();
            return;
        }
        if(z) {
            A.checkNotNullExpressionValue(this.valueAnimator, "valueAnimator");
            A.checkNotNullExpressionValue(this.valueAnimator, "valueAnimator");
            long v = this.valueAnimator.getDuration();
            this.valueAnimator.setCurrentPlayTime(v);
            return;
        }
        A.checkNotNullExpressionValue(this.valueAnimator, "valueAnimator");
        this.valueAnimator.setCurrentPlayTime(0L);
    }

    public final void showNextAnimation() {
        this.showAnimation = true;
    }

    private final void updatePath(float f) {
        this.path.reset();
        Point point0 = this.pointPlay[0];
        this.path.moveTo(((float)this.pointPause[0].x) * f + ((float)point0.x) * (1.0f - f), ((float)this.pointPause[0].y) * f + ((float)point0.y) * (1.0f - f));
        Point point1 = this.pointPlay[1];
        this.path.lineTo(((float)this.pointPause[1].x) * f + ((float)point1.x) * (1.0f - f), ((float)this.pointPause[1].y) * f + ((float)point1.y) * (1.0f - f));
        Point point2 = this.pointPlay[2];
        this.path.lineTo(((float)this.pointPause[2].x) * f + ((float)point2.x) * (1.0f - f), ((float)this.pointPause[2].y) * f + ((float)point2.y) * (1.0f - f));
        Point point3 = this.pointPlay[3];
        this.path.lineTo(((float)this.pointPause[3].x) * f + ((float)point3.x) * (1.0f - f), ((float)this.pointPause[3].y) * f + ((float)point3.y) * (1.0f - f));
        this.path.close();
        Point point4 = this.pointPlay[4];
        this.path.moveTo(((float)this.pointPause[4].x) * f + ((float)point4.x) * (1.0f - f), ((float)this.pointPause[4].y) * f + ((float)point4.y) * (1.0f - f));
        Point point5 = this.pointPlay[5];
        this.path.lineTo(((float)this.pointPause[5].x) * f + ((float)point5.x) * (1.0f - f), ((float)this.pointPause[5].y) * f + ((float)point5.y) * (1.0f - f));
        Point point6 = this.pointPlay[6];
        this.path.lineTo(((float)this.pointPause[6].x) * f + ((float)point6.x) * (1.0f - f), ((float)this.pointPause[6].y) * f + ((float)point6.y) * (1.0f - f));
        Point point7 = this.pointPlay[7];
        this.path.lineTo(((float)this.pointPause[7].x) * f + ((float)point7.x) * (1.0f - f), ((float)this.pointPause[7].y) * f + ((float)point7.y) * (1.0f - f));
        this.path.close();
    }

    private final void updatePoints() {
        int v = this.getPaddingLeft() + (this.strokeWidth >> 1);
        int v1 = this.getWidth() - this.getPaddingRight() - (this.strokeWidth >> 1);
        int v2 = this.getPaddingTop() + (this.strokeWidth >> 1);
        int v3 = this.getHeight() - this.getPaddingBottom() - (this.strokeWidth >> 1);
        int v4 = v2 + v3 >> 1;
        this.pointPlay[0].set(v, v2);
        this.pointPlay[1].set(v, v4);
        this.pointPlay[2].set(v1, v4);
        this.pointPlay[3].set(v1, v4);
        this.pointPlay[4].set(v, v4);
        this.pointPlay[5].set(v, v3);
        this.pointPlay[6].set(v1, v4);
        this.pointPlay[7].set(v1, v4);
        int v5 = (v1 - v) / 3;
        this.pointPause[0].set(v1, v2);
        int v6 = v1 - v5 + (this.strokeWidth >> 1);
        this.pointPause[1].set(v6, v2);
        this.pointPause[2].set(v6, v3);
        this.pointPause[3].set(v1, v3);
        int v7 = v5 + v - (this.strokeWidth >> 1);
        this.pointPause[4].set(v7, v2);
        this.pointPause[5].set(v, v2);
        this.pointPause[6].set(v, v3);
        this.pointPause[7].set(v7, v3);
        A.checkNotNullExpressionValue(this.valueAnimator, "valueAnimator");
        Object object0 = this.valueAnimator.getAnimatedValue();
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        this.updatePath(((float)(((Float)object0))));
    }
}

