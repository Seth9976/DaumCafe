package com.kakao.tv.player.widget;

import B.e;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.compose.animation.j0;
import com.kakao.tv.player.R.styleable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000B\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 c2\u00020\u0001:\u0003cdeB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u000EJ\u000F\u0010\u0010\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u000EJ\u0017\u0010\u0013\u001A\u00020\t2\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0015\u0010\u000EJ3\u0010\u001C\u001A\u00020\f*\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u00172\u0006\u0010\u001B\u001A\u00020\u0017H\u0002\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001F\u001A\u00020\f2\u0006\u0010\u001E\u001A\u00020\t\u00A2\u0006\u0004\b\u001F\u0010 J\u0015\u0010\"\u001A\u00020\f2\u0006\u0010!\u001A\u00020\t\u00A2\u0006\u0004\b\"\u0010 J\u001B\u0010&\u001A\u00020\f2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020$0#\u00A2\u0006\u0004\b&\u0010\'J\u0015\u0010)\u001A\u00020\f2\u0006\u0010(\u001A\u00020\t\u00A2\u0006\u0004\b)\u0010 J\u0017\u0010,\u001A\u00020\f2\b\u0010+\u001A\u0004\u0018\u00010*\u00A2\u0006\u0004\b,\u0010-J\u0015\u00100\u001A\u00020\f2\u0006\u0010/\u001A\u00020.\u00A2\u0006\u0004\b0\u00101J\u0019\u00104\u001A\u0002032\b\u00102\u001A\u0004\u0018\u00010\u0011H\u0016\u00A2\u0006\u0004\b4\u00105J\u001F\u00108\u001A\u00020\f2\u0006\u00106\u001A\u00020\t2\u0006\u00107\u001A\u00020\tH\u0014\u00A2\u0006\u0004\b8\u00109J\u0019\u0010<\u001A\u00020\f2\b\u0010;\u001A\u0004\u0018\u00010:H\u0014\u00A2\u0006\u0004\b<\u0010=R$\u0010(\u001A\u00020\t2\u0006\u0010>\u001A\u00020\t8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\b(\u0010?\u001A\u0004\b@\u0010AR$\u0010\u001E\u001A\u00020\t2\u0006\u0010>\u001A\u00020\t8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\b\u001E\u0010?\u001A\u0004\bB\u0010AR$\u0010!\u001A\u00020\t2\u0006\u0010>\u001A\u00020\t8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\b!\u0010?\u001A\u0004\bC\u0010AR\u0014\u0010E\u001A\u00020D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001A\u00020D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010H\u001A\u00020D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bH\u0010FR\u0014\u0010I\u001A\u00020D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bI\u0010FR\u0014\u0010J\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010M\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bM\u0010KR\u0014\u0010N\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bN\u0010KR\u0014\u0010O\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bO\u0010KR\u0018\u0010P\u001A\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001A\u00020\u00178\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bT\u0010?R$\u0010%\u001A\u0012\u0012\u0004\u0012\u00020$0Uj\b\u0012\u0004\u0012\u00020$`V8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b%\u0010WR\u0014\u0010Y\u001A\u00020X8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b[\u0010?R\u0014\u0010]\u001A\u00020\\8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001A\u0002038\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010/\u001A\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u0010aR\u0016\u0010b\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bb\u0010?\u00A8\u0006f"}, d2 = {"Lcom/kakao/tv/player/widget/KTVSeekBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "onSeekStart", "()V", "onSeekPositionChanged", "onSeekEnd", "Landroid/view/MotionEvent;", "motionEvent", "resolveRelativeSeekPosition", "(Landroid/view/MotionEvent;)I", "updateDrawableState", "Landroid/graphics/Rect;", "", "left", "top", "right", "bottom", "setF", "(Landroid/graphics/Rect;FFFF)V", "progress", "setProgress", "(I)V", "secondaryProgress", "setSecondaryProgress", "", "Lcom/kakao/tv/player/widget/KTVSeekBar$Highlight;", "highlightList", "setHighlightList", "(Ljava/util/List;)V", "max", "setMax", "Landroid/graphics/drawable/Drawable;", "drawable", "setThumb", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/kakao/tv/player/widget/KTVSeekBar$OnSeekListener;", "onSeekListener", "setOnSeekListener", "(Lcom/kakao/tv/player/widget/KTVSeekBar$OnSeekListener;)V", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "<set-?>", "I", "getMax", "()I", "getProgress", "getSecondaryProgress", "Landroid/graphics/Paint;", "noProgressPaint", "Landroid/graphics/Paint;", "progressPaint", "secondaryProgressPaint", "highlightPaint", "noProgressRect", "Landroid/graphics/Rect;", "progressRect", "secondaryProgressRect", "highlightRect", "thumbRect", "thumbDrawable", "Landroid/graphics/drawable/Drawable;", "thumbScale", "F", "progressHeight", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "", "locationOnScreen", "[I", "seekPosition", "Landroid/animation/ValueAnimator;", "seekAnimator", "Landroid/animation/ValueAnimator;", "isSeeking", "Z", "Lcom/kakao/tv/player/widget/KTVSeekBar$OnSeekListener;", "thumbOffset", "Companion", "Highlight", "OnSeekListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVSeekBar extends View {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/KTVSeekBar$Companion;", "", "()V", "DEFAULT_MAX", "", "DEFAULT_NO_PROGRESS_COLOR", "DEFAULT_PROGRESS_COLOR", "DEFAULT_PROGRESS_HEIGHT", "DEFAULT_SECONDARY_PROGRESS_COLOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/widget/KTVSeekBar$Highlight;", "", "color", "", "startProgress", "width", "(III)V", "getColor", "()I", "getStartProgress", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Highlight {
        private final int color;
        private final int startProgress;
        private final int width;

        public Highlight(int v, int v1, int v2) {
            super();
            this.color = v;
            this.startProgress = v1;
            this.width = v2;
        }

        public final int component1() {
            return this.color;
        }

        public final int component2() {
            return this.startProgress;
        }

        public final int component3() {
            return this.width;
        }

        public final Highlight copy(int v, int v1, int v2) {
            return new Highlight(v, v1, v2);
        }

        public static Highlight copy$default(Highlight kTVSeekBar$Highlight0, int v, int v1, int v2, int v3, Object object0) {
            if((v3 & 1) != 0) {
                v = kTVSeekBar$Highlight0.color;
            }
            if((v3 & 2) != 0) {
                v1 = kTVSeekBar$Highlight0.startProgress;
            }
            if((v3 & 4) != 0) {
                v2 = kTVSeekBar$Highlight0.width;
            }
            return kTVSeekBar$Highlight0.copy(v, v1, v2);
        }

        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof Highlight && this.color == ((Highlight)object0).color && this.startProgress == ((Highlight)object0).startProgress && this.width == ((Highlight)object0).width;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getStartProgress() {
            return this.startProgress;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override
        public int hashCode() {
            return this.width + j0.c(this.startProgress, this.color * 0x1F, 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Highlight(color=");
            stringBuilder0.append(this.color);
            stringBuilder0.append(", startProgress=");
            stringBuilder0.append(this.startProgress);
            stringBuilder0.append(", width=");
            return e.l(this.width, ")", stringBuilder0);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\'\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\'\u0010\t\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ\'\u0010\n\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\n\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/widget/KTVSeekBar$OnSeekListener;", "", "", "progress", "max", "thumbOffset", "Lkotlin/L;", "onSeekStart", "(III)V", "onSeekPositionChanged", "onSeekEnd", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnSeekListener {
        void onSeekEnd(int arg1, int arg2, int arg3);

        void onSeekPositionChanged(int arg1, int arg2, int arg3);

        void onSeekStart(int arg1, int arg2, int arg3);
    }

    public static final Companion Companion = null;
    public static final int DEFAULT_MAX = 100;
    public static final int DEFAULT_NO_PROGRESS_COLOR = 0x66FFFFFF;
    public static final int DEFAULT_PROGRESS_COLOR = 0xFFFAE100;
    public static final int DEFAULT_PROGRESS_HEIGHT = 10;
    public static final int DEFAULT_SECONDARY_PROGRESS_COLOR = 0xB3FFFFFF;
    private HashMap _$_findViewCache;
    private final ArrayList highlightList;
    private final Paint highlightPaint;
    private final Rect highlightRect;
    private boolean isSeeking;
    private final int[] locationOnScreen;
    private int max;
    private final Paint noProgressPaint;
    private final Rect noProgressRect;
    private OnSeekListener onSeekListener;
    private int progress;
    private int progressHeight;
    private final Paint progressPaint;
    private final Rect progressRect;
    private int secondaryProgress;
    private final Paint secondaryProgressPaint;
    private final Rect secondaryProgressRect;
    private final ValueAnimator seekAnimator;
    private int seekPosition;
    private Drawable thumbDrawable;
    private int thumbOffset;
    private final Rect thumbRect;
    private float thumbScale;

    static {
        KTVSeekBar.Companion = new Companion(null);
    }

    public KTVSeekBar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public KTVSeekBar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        this(context0, attributeSet0, 0);
    }

    public KTVSeekBar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.max = 100;
        Paint paint0 = new Paint();
        this.noProgressPaint = paint0;
        Paint paint1 = new Paint();
        this.progressPaint = paint1;
        Paint paint2 = new Paint();
        this.secondaryProgressPaint = paint2;
        Paint paint3 = new Paint();
        this.highlightPaint = paint3;
        this.noProgressRect = new Rect();
        this.progressRect = new Rect();
        this.secondaryProgressRect = new Rect();
        this.highlightRect = new Rect();
        this.thumbRect = new Rect();
        this.thumbScale = 1.0f;
        this.progressHeight = 10;
        this.highlightList = new ArrayList();
        this.locationOnScreen = new int[2];
        int v1 = 0;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.KTVSeekBar, 0, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…yleable.KTVSeekBar, 0, 0)");
            this.progress = typedArray0.getInt(styleable.KTVSeekBar_ktv_progress, 0);
            this.secondaryProgress = typedArray0.getInt(styleable.KTVSeekBar_ktv_secondary_progress, 0);
            this.max = typedArray0.getInt(styleable.KTVSeekBar_ktv_max, 100);
            this.thumbDrawable = typedArray0.getDrawable(styleable.KTVSeekBar_ktv_thumb);
            this.progressHeight = typedArray0.getDimensionPixelOffset(styleable.KTVSeekBar_ktv_progress_height, 10);
            paint0.setColor(typedArray0.getColor(styleable.KTVSeekBar_ktv_color_progress_background, 0x66FFFFFF));
            paint1.setColor(typedArray0.getColor(styleable.KTVSeekBar_ktv_color_progress, 0xFFFAE100));
            paint2.setColor(typedArray0.getColor(styleable.KTVSeekBar_ktv_color_secondary_progress, 0xB3FFFFFF));
            typedArray0.recycle();
        }
        paint0.setStrokeWidth(0.0f);
        paint1.setStrokeWidth(0.0f);
        paint2.setStrokeWidth(0.0f);
        paint3.setStrokeWidth(0.0f);
        Drawable drawable0 = this.thumbDrawable;
        if(drawable0 != null) {
            v1 = drawable0.getIntrinsicWidth() / 2;
        }
        this.thumbOffset = v1;
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator0.setDuration(200L);
        valueAnimator0.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            {
                KTVSeekBar.this = kTVSeekBar0;
                super();
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
                KTVSeekBar kTVSeekBar0 = KTVSeekBar.this;
                A.checkNotNullExpressionValue(valueAnimator0, "it");
                Object object0 = valueAnimator0.getAnimatedValue();
                if(object0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                }
                KTVSeekBar.access$setThumbScale$p(kTVSeekBar0, ((float)(((Float)object0))) * 0.2f + 1.0f);
                KTVSeekBar.this.invalidate();
            }
        });
        A.checkNotNullExpressionValue(valueAnimator0, "ValueAnimator.ofFloat(0F…)\n            }\n        }");
        this.seekAnimator = valueAnimator0;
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

    public static final float access$getThumbScale$p(KTVSeekBar kTVSeekBar0) {
        return kTVSeekBar0.thumbScale;
    }

    public static final void access$setThumbScale$p(KTVSeekBar kTVSeekBar0, float f) {
        kTVSeekBar0.thumbScale = f;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getSecondaryProgress() {
        return this.secondaryProgress;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        if(canvas0 != null) {
            float f = this.thumbDrawable == null ? 0.0f : ((float)this.thumbDrawable.getIntrinsicWidth());
            float f1 = ((float)(this.getWidth() - this.getPaddingLeft() - this.getPaddingRight())) - f;
            float f2 = f / 2.0f + ((float)this.getPaddingLeft());
            float f3 = ((float)this.getHeight()) / 2.0f;
            float f4 = f3 - ((float)this.progressHeight) / 2.0f;
            float f5 = ((float)this.progressHeight) / 2.0f + f3;
            float f6 = f2 + f1;
            this.setF(this.noProgressRect, f2, f4, f6, f5);
            canvas0.drawRect(this.noProgressRect, this.noProgressPaint);
            this.setF(this.secondaryProgressRect, f2, f4, ((float)this.secondaryProgress) * f1 / ((float)this.max) + f2, f5);
            canvas0.drawRect(this.secondaryProgressRect, this.secondaryProgressPaint);
            float f7 = ((float)this.progress) * f1 / ((float)this.max) + f2;
            float f8 = ((float)(this.thumbDrawable == null ? 0 : this.thumbDrawable.getIntrinsicHeight())) * this.thumbScale;
            float f9 = f * this.thumbScale;
            if(this.isSeeking) {
                float f10 = ((float)this.seekPosition) * f1 / ((float)this.max) + f2;
                this.setF(this.thumbRect, f10 - f9 / 2.0f, f3 - f8 / 2.0f, f10 + f9 / 2.0f, f3 + f8 / 2.0f);
                this.setF(this.progressRect, f2, f4, f10, f5);
            }
            else {
                this.setF(this.thumbRect, f7 - f9 / 2.0f, f3 - f8 / 2.0f, f7 + f9 / 2.0f, f3 + f8 / 2.0f);
                this.setF(this.progressRect, f2, f4, f7, f5);
            }
            canvas0.drawRect(this.progressRect, this.progressPaint);
            for(Object object0: this.highlightList) {
                float f11 = ((float)((Highlight)object0).getStartProgress()) * f1 / ((float)this.max) + f2;
                float f12 = ((float)((Highlight)object0).getWidth()) + f11;
                float f13 = Math.max(f12 - f6, 0.0f);
                this.setF(this.highlightRect, f11 - f13, f4, f12 - f13, f5);
                int v = ((Highlight)object0).getColor();
                this.highlightPaint.setColor(v);
                canvas0.drawRect(this.highlightRect, this.highlightPaint);
            }
            Drawable drawable0 = this.thumbDrawable;
            if(drawable0 != null) {
                drawable0.setBounds(this.thumbRect);
            }
            Drawable drawable1 = this.thumbDrawable;
            if(drawable1 != null) {
                drawable1.draw(canvas0);
            }
        }
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        int v2 = View.getDefaultSize(this.getSuggestedMinimumWidth(), v);
        int v3 = View.getDefaultSize(this.getSuggestedMinimumHeight(), v1);
        this.setMeasuredDimension(Math.max(v2, View.MeasureSpec.getSize(v)), Math.max(v3, Math.min(View.MeasureSpec.getSize(v1), Math.max((this.thumbDrawable == null ? 0 : this.thumbDrawable.getIntrinsicHeight()), this.progressHeight))));
    }

    private final void onSeekEnd() {
        this.progress = this.seekPosition;
        this.isSeeking = false;
        this.setPressed(false);
        this.updateDrawableState();
        this.seekAnimator.reverse();
        this.invalidate();
        OnSeekListener kTVSeekBar$OnSeekListener0 = this.onSeekListener;
        if(kTVSeekBar$OnSeekListener0 != null) {
            kTVSeekBar$OnSeekListener0.onSeekEnd(this.progress, this.max, this.thumbOffset);
        }
        this.seekPosition = 0;
    }

    private final void onSeekPositionChanged() {
        this.progress = this.seekPosition;
        this.invalidate();
        OnSeekListener kTVSeekBar$OnSeekListener0 = this.onSeekListener;
        if(kTVSeekBar$OnSeekListener0 != null) {
            kTVSeekBar$OnSeekListener0.onSeekPositionChanged(this.progress, this.max, this.thumbOffset);
        }
    }

    private final void onSeekStart() {
        this.progress = this.seekPosition;
        this.isSeeking = true;
        this.setPressed(true);
        this.updateDrawableState();
        this.seekAnimator.start();
        this.invalidate();
        OnSeekListener kTVSeekBar$OnSeekListener0 = this.onSeekListener;
        if(kTVSeekBar$OnSeekListener0 != null) {
            kTVSeekBar$OnSeekListener0.onSeekStart(this.progress, this.max, this.thumbOffset);
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(motionEvent0 != null) {
            this.seekPosition = this.resolveRelativeSeekPosition(motionEvent0);
            switch(motionEvent0.getAction()) {
                case 0: {
                    this.onSeekStart();
                    return true;
                }
                case 2: {
                    this.onSeekPositionChanged();
                    return true;
                }
                case 1: 
                case 3: {
                    this.onSeekEnd();
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        return super.onTouchEvent(null);
    }

    private final int resolveRelativeSeekPosition(MotionEvent motionEvent0) {
        this.getLocationOnScreen(this.locationOnScreen);
        return Math.max(0, Math.min(((int)(((float)(((int)motionEvent0.getRawX()) - this.locationOnScreen[0] - this.noProgressRect.left)) / ((float)this.noProgressRect.width()) * ((float)this.max))), this.max));
    }

    private final void setF(Rect rect0, float f, float f1, float f2, float f3) {
        rect0.set(((int)f), ((int)f1), ((int)f2), ((int)f3));
    }

    public final void setHighlightList(List list0) {
        A.checkNotNullParameter(list0, "highlightList");
        this.highlightList.clear();
        this.highlightList.addAll(list0);
        this.invalidate();
    }

    public final void setMax(int v) {
        if(this.max == v) {
            return;
        }
        this.max = v;
        this.invalidate();
    }

    public final void setOnSeekListener(OnSeekListener kTVSeekBar$OnSeekListener0) {
        A.checkNotNullParameter(kTVSeekBar$OnSeekListener0, "onSeekListener");
        this.onSeekListener = kTVSeekBar$OnSeekListener0;
    }

    public final void setProgress(int v) {
        if(this.progress == v) {
            return;
        }
        this.progress = v;
        this.invalidate();
    }

    public final void setSecondaryProgress(int v) {
        if(this.secondaryProgress == v) {
            return;
        }
        this.secondaryProgress = v;
        this.invalidate();
    }

    public final void setThumb(Drawable drawable0) {
        this.thumbDrawable = drawable0;
        this.thumbOffset = drawable0 == null ? 0 : drawable0.getIntrinsicWidth() / 2;
        this.requestLayout();
    }

    private final void updateDrawableState() {
        Drawable drawable0 = this.thumbDrawable;
        if(drawable0 != null) {
            drawable0.setState(this.getDrawableState());
        }
    }
}

