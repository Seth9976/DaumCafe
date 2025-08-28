package com.davemorrissey.labs.subscaleview;

import X0.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewParent;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import jeb.synthetic.TWR;

public class SubsamplingScaleImageView extends View {
    static class Anim {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private PointF sCenterEnd;
        private PointF sCenterEndRequested;
        private PointF sCenterStart;
        private float scaleEnd;
        private float scaleStart;
        private long time;
        private PointF vFocusEnd;
        private PointF vFocusStart;

        private Anim() {
            super();
            this.duration = 500L;
            this.interruptible = true;
            this.easing = 2;
            this.origin = 1;
            this.time = System.currentTimeMillis();
        }

        public Anim(com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this();
        }

        public static boolean access$2700(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.interruptible;
        }

        public static PointF access$3100(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.vFocusStart;
        }

        public static long access$3200(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.time;
        }

        public static long access$3300(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.duration;
        }

        public static int access$3400(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.easing;
        }

        public static float access$3500(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.scaleStart;
        }

        public static float access$3600(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.scaleEnd;
        }

        public static PointF access$3700(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.vFocusEnd;
        }

        public static PointF access$3800(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.sCenterEnd;
        }

        public static int access$3900(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.origin;
        }

        public static PointF access$4500(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.sCenterEndRequested;
        }
    }

    public final class AnimationBuilder {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private boolean panLimited;
        private final PointF targetSCenter;
        private final float targetScale;
        private final PointF vFocus;

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f) {
            SubsamplingScaleImageView.this = subsamplingScaleImageView0;
            super();
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = f;
            this.targetSCenter = subsamplingScaleImageView0.getCenter();
            this.vFocus = null;
        }

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0) {
            SubsamplingScaleImageView.this = subsamplingScaleImageView0;
            super();
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = f;
            this.targetSCenter = pointF0;
            this.vFocus = null;
        }

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, PointF pointF1) {
            SubsamplingScaleImageView.this = subsamplingScaleImageView0;
            super();
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = f;
            this.targetSCenter = pointF0;
            this.vFocus = pointF1;
        }

        public AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, PointF pointF1, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this(subsamplingScaleImageView0, f, pointF0, pointF1);
        }

        public AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this(subsamplingScaleImageView0, f, pointF0);
        }

        public AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this(subsamplingScaleImageView0, f);
        }

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
            SubsamplingScaleImageView.this = subsamplingScaleImageView0;
            super();
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = subsamplingScaleImageView0.scale;
            this.targetSCenter = pointF0;
            this.vFocus = null;
        }

        public AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this(subsamplingScaleImageView0, pointF0);
        }

        public static AnimationBuilder access$1200(AnimationBuilder subsamplingScaleImageView$AnimationBuilder0, boolean z) {
            return subsamplingScaleImageView$AnimationBuilder0.withPanLimited(z);
        }

        public static AnimationBuilder access$1300(AnimationBuilder subsamplingScaleImageView$AnimationBuilder0, int v) {
            return subsamplingScaleImageView$AnimationBuilder0.withOrigin(v);
        }

        public void start() {
            PointF pointF1;
            if(SubsamplingScaleImageView.this.anim != null && SubsamplingScaleImageView.this.anim.listener != null) {
                try {
                    SubsamplingScaleImageView.this.anim.listener.onInterruptedByNewAnim();
                }
                catch(Exception exception0) {
                    Log.w(SubsamplingScaleImageView.TAG, "Error thrown by animation listener", exception0);
                }
            }
            int v = SubsamplingScaleImageView.this.getPaddingLeft();
            int v1 = SubsamplingScaleImageView.this.getWidth();
            int v2 = SubsamplingScaleImageView.this.getPaddingRight();
            int v3 = SubsamplingScaleImageView.this.getPaddingLeft();
            int v4 = SubsamplingScaleImageView.this.getPaddingTop();
            int v5 = SubsamplingScaleImageView.this.getHeight();
            int v6 = SubsamplingScaleImageView.this.getPaddingBottom();
            int v7 = SubsamplingScaleImageView.this.getPaddingTop();
            float f = SubsamplingScaleImageView.this.limitedScale(this.targetScale);
            if(this.panLimited) {
                float f1 = this.targetSCenter.x;
                float f2 = this.targetSCenter.y;
                PointF pointF0 = new PointF();
                pointF1 = SubsamplingScaleImageView.this.limitedSCenter(f1, f2, f, pointF0);
            }
            else {
                pointF1 = this.targetSCenter;
            }
            Anim subsamplingScaleImageView$Anim0 = new Anim(null);
            SubsamplingScaleImageView.this.anim = subsamplingScaleImageView$Anim0;
            SubsamplingScaleImageView.this.anim.scaleStart = SubsamplingScaleImageView.this.scale;
            SubsamplingScaleImageView.this.anim.scaleEnd = f;
            SubsamplingScaleImageView.this.anim.time = System.currentTimeMillis();
            SubsamplingScaleImageView.this.anim.sCenterEndRequested = pointF1;
            SubsamplingScaleImageView.this.anim.sCenterStart = SubsamplingScaleImageView.this.getCenter();
            SubsamplingScaleImageView.this.anim.sCenterEnd = pointF1;
            SubsamplingScaleImageView.this.anim.vFocusStart = SubsamplingScaleImageView.this.sourceToViewCoord(pointF1);
            SubsamplingScaleImageView.this.anim.vFocusEnd = new PointF(((float)((v1 - v2 - v3) / 2 + v)), ((float)((v5 - v6 - v7) / 2 + v4)));
            SubsamplingScaleImageView.this.anim.duration = this.duration;
            SubsamplingScaleImageView.this.anim.interruptible = this.interruptible;
            SubsamplingScaleImageView.this.anim.easing = this.easing;
            SubsamplingScaleImageView.this.anim.origin = this.origin;
            SubsamplingScaleImageView.this.anim.time = System.currentTimeMillis();
            SubsamplingScaleImageView.this.anim.listener = this.listener;
            PointF pointF2 = this.vFocus;
            if(pointF2 != null) {
                float f3 = pointF2.x - SubsamplingScaleImageView.this.anim.sCenterStart.x * f;
                float f4 = this.vFocus.y - SubsamplingScaleImageView.this.anim.sCenterStart.y * f;
                ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0 = new ScaleAndTranslate(f, new PointF(f3, f4), null);
                SubsamplingScaleImageView.this.fitToBounds(true, subsamplingScaleImageView$ScaleAndTranslate0);
                SubsamplingScaleImageView.this.anim.vFocusEnd = new PointF(ScaleAndTranslate.access$4800(subsamplingScaleImageView$ScaleAndTranslate0).x - f3 + this.vFocus.x, ScaleAndTranslate.access$4800(subsamplingScaleImageView$ScaleAndTranslate0).y - f4 + this.vFocus.y);
            }
            SubsamplingScaleImageView.this.invalidate();
        }

        public AnimationBuilder withDuration(long v) {
            this.duration = v;
            return this;
        }

        public AnimationBuilder withEasing(int v) {
            if(!SubsamplingScaleImageView.VALID_EASING_STYLES.contains(v)) {
                throw new IllegalArgumentException("Unknown easing type: " + v);
            }
            this.easing = v;
            return this;
        }

        public AnimationBuilder withInterruptible(boolean z) {
            this.interruptible = z;
            return this;
        }

        public AnimationBuilder withOnAnimationEventListener(OnAnimationEventListener subsamplingScaleImageView$OnAnimationEventListener0) {
            this.listener = subsamplingScaleImageView$OnAnimationEventListener0;
            return this;
        }

        private AnimationBuilder withOrigin(int v) {
            this.origin = v;
            return this;
        }

        private AnimationBuilder withPanLimited(boolean z) {
            this.panLimited = z;
            return this;
        }
    }

    static class BitmapLoadTask extends AsyncTask {
        private Bitmap bitmap;
        private final WeakReference contextRef;
        private final WeakReference decoderFactoryRef;
        private Exception exception;
        private final boolean preview;
        private final Uri source;
        private final WeakReference viewRef;

        public BitmapLoadTask(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0, DecoderFactory decoderFactory0, Uri uri0, boolean z) {
            super();
            this.viewRef = new WeakReference(subsamplingScaleImageView0);
            this.contextRef = new WeakReference(context0);
            this.decoderFactoryRef = new WeakReference(decoderFactory0);
            this.source = uri0;
            this.preview = z;
        }

        public Integer doInBackground(Void[] arr_void) {
            try {
                String s = this.source.toString();
                Context context0 = (Context)this.contextRef.get();
                DecoderFactory decoderFactory0 = (DecoderFactory)this.decoderFactoryRef.get();
                SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
                if(context0 != null && decoderFactory0 != null && subsamplingScaleImageView0 != null) {
                    subsamplingScaleImageView0.debug("BitmapLoadTask.doInBackground", new Object[0]);
                    this.bitmap = ((ImageDecoder)decoderFactory0.make()).decode(context0, this.source);
                    return subsamplingScaleImageView0.getExifOrientation(context0, s);
                }
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to load bitmap", exception0);
                this.exception = exception0;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to load bitmap - OutOfMemoryError", outOfMemoryError0);
                this.exception = new RuntimeException(outOfMemoryError0);
            }
            return null;
        }

        @Override  // android.os.AsyncTask
        public Object doInBackground(Object[] arr_object) {
            return this.doInBackground(((Void[])arr_object));
        }

        public void onPostExecute(Integer integer0) {
            SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
            if(subsamplingScaleImageView0 != null) {
                Bitmap bitmap0 = this.bitmap;
                if(bitmap0 != null && integer0 != null) {
                    if(this.preview) {
                        subsamplingScaleImageView0.onPreviewLoaded(bitmap0);
                        return;
                    }
                    subsamplingScaleImageView0.onImageLoaded(bitmap0, ((int)integer0), false);
                    return;
                }
                if(this.exception != null && subsamplingScaleImageView0.onImageEventListener != null) {
                    if(this.preview) {
                        subsamplingScaleImageView0.onImageEventListener.onPreviewLoadError(this.exception);
                        return;
                    }
                    subsamplingScaleImageView0.onImageEventListener.onImageLoadError(this.exception);
                }
            }
        }

        @Override  // android.os.AsyncTask
        public void onPostExecute(Object object0) {
            this.onPostExecute(((Integer)object0));
        }
    }

    public static class DefaultOnAnimationEventListener implements OnAnimationEventListener {
        public DefaultOnAnimationEventListener() {
            super();
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onComplete() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onInterruptedByNewAnim() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onInterruptedByUser() {
        }
    }

    public static class DefaultOnImageEventListener implements OnImageEventListener {
        public DefaultOnImageEventListener() {
            super();
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onImageLoadError(Exception exception0) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onImageLoaded() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onPreviewLoadError(Exception exception0) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onPreviewReleased() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onReady() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onTileLoadError(Exception exception0) {
        }
    }

    public static class DefaultOnStateChangedListener implements OnStateChangedListener {
        public DefaultOnStateChangedListener() {
            super();
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
        public void onCenterChanged(PointF pointF0, int v) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
        public void onScaleChanged(float f, int v) {
        }
    }

    public interface OnAnimationEventListener {
        void onComplete();

        void onInterruptedByNewAnim();

        void onInterruptedByUser();
    }

    public interface OnImageEventListener {
        void onImageLoadError(Exception arg1);

        void onImageLoaded();

        void onPreviewLoadError(Exception arg1);

        void onPreviewReleased();

        void onReady();

        void onTileLoadError(Exception arg1);
    }

    public interface OnStateChangedListener {
        void onCenterChanged(PointF arg1, int arg2);

        void onScaleChanged(float arg1, int arg2);
    }

    static class ScaleAndTranslate {
        private float scale;
        private final PointF vTranslate;

        private ScaleAndTranslate(float f, PointF pointF0) {
            super();
            this.scale = f;
            this.vTranslate = pointF0;
        }

        public ScaleAndTranslate(float f, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this(f, pointF0);
        }

        public static float access$4700(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
            return subsamplingScaleImageView$ScaleAndTranslate0.scale;
        }

        public static float access$4702(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0, float f) {
            subsamplingScaleImageView$ScaleAndTranslate0.scale = f;
            return f;
        }

        public static PointF access$4800(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
            return subsamplingScaleImageView$ScaleAndTranslate0.vTranslate;
        }
    }

    static class Tile {
        private Bitmap bitmap;
        private Rect fileSRect;
        private boolean loading;
        private Rect sRect;
        private int sampleSize;
        private Rect vRect;
        private boolean visible;

        private Tile() {
            super();
        }

        public Tile(com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
            this();
        }

        public static boolean access$4000(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.loading;
        }

        public static boolean access$402(Tile subsamplingScaleImageView$Tile0, boolean z) {
            subsamplingScaleImageView$Tile0.visible = z;
            return z;
        }

        public static Rect access$4102(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
            subsamplingScaleImageView$Tile0.sRect = rect0;
            return rect0;
        }

        public static Rect access$4200(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.vRect;
        }

        public static Rect access$4202(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
            subsamplingScaleImageView$Tile0.vRect = rect0;
            return rect0;
        }

        public static int access$4302(Tile subsamplingScaleImageView$Tile0, int v) {
            subsamplingScaleImageView$Tile0.sampleSize = v;
            return v;
        }

        public static Bitmap access$500(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.bitmap;
        }

        public static Rect access$5002(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
            subsamplingScaleImageView$Tile0.fileSRect = rect0;
            return rect0;
        }
    }

    static class TileLoadTask extends AsyncTask {
        private final WeakReference decoderRef;
        private Exception exception;
        private final WeakReference tileRef;
        private final WeakReference viewRef;

        public TileLoadTask(SubsamplingScaleImageView subsamplingScaleImageView0, ImageRegionDecoder imageRegionDecoder0, Tile subsamplingScaleImageView$Tile0) {
            super();
            this.viewRef = new WeakReference(subsamplingScaleImageView0);
            this.decoderRef = new WeakReference(imageRegionDecoder0);
            this.tileRef = new WeakReference(subsamplingScaleImageView$Tile0);
            subsamplingScaleImageView$Tile0.loading = true;
        }

        public Bitmap doInBackground(Void[] arr_void) {
            Bitmap bitmap0;
            Tile subsamplingScaleImageView$Tile0;
            ImageRegionDecoder imageRegionDecoder0;
            SubsamplingScaleImageView subsamplingScaleImageView0;
            try {
                subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
                imageRegionDecoder0 = (ImageRegionDecoder)this.decoderRef.get();
                subsamplingScaleImageView$Tile0 = (Tile)this.tileRef.get();
                if(imageRegionDecoder0 != null && subsamplingScaleImageView$Tile0 != null && subsamplingScaleImageView0 != null && imageRegionDecoder0.isReady() && subsamplingScaleImageView$Tile0.visible) {
                    subsamplingScaleImageView0.debug("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", new Object[]{subsamplingScaleImageView$Tile0.sRect, subsamplingScaleImageView$Tile0.sampleSize});
                    subsamplingScaleImageView0.decoderLock.readLock().lock();
                    goto label_6;
                }
                goto label_20;
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile", exception0);
                this.exception = exception0;
                return null;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile - OutOfMemoryError", outOfMemoryError0);
                this.exception = new RuntimeException(outOfMemoryError0);
                return null;
            }
            try {
            label_6:
                if(imageRegionDecoder0.isReady()) {
                    subsamplingScaleImageView0.fileSRect(subsamplingScaleImageView$Tile0.sRect, subsamplingScaleImageView$Tile0.fileSRect);
                    if(subsamplingScaleImageView0.sRegion != null) {
                        subsamplingScaleImageView$Tile0.fileSRect.offset(subsamplingScaleImageView0.sRegion.left, subsamplingScaleImageView0.sRegion.top);
                    }
                    bitmap0 = imageRegionDecoder0.decodeRegion(subsamplingScaleImageView$Tile0.fileSRect, subsamplingScaleImageView$Tile0.sampleSize);
                    goto label_11;
                }
                subsamplingScaleImageView$Tile0.loading = false;
                goto label_18;
            }
            catch(Throwable throwable0) {
                goto label_16;
            }
            try {
            label_11:
                subsamplingScaleImageView0.decoderLock.readLock().unlock();
                return bitmap0;
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile", exception0);
                this.exception = exception0;
                return null;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile - OutOfMemoryError", outOfMemoryError0);
                this.exception = new RuntimeException(outOfMemoryError0);
                return null;
            }
            try {
                subsamplingScaleImageView$Tile0.loading = false;
                goto label_18;
            }
            catch(Throwable throwable0) {
            }
            try {
            label_16:
                subsamplingScaleImageView0.decoderLock.readLock().unlock();
                throw throwable0;
            label_18:
                subsamplingScaleImageView0.decoderLock.readLock().unlock();
                return null;
            label_20:
                if(subsamplingScaleImageView$Tile0 != null) {
                    subsamplingScaleImageView$Tile0.loading = false;
                    return null;
                }
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile", exception0);
                this.exception = exception0;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile - OutOfMemoryError", outOfMemoryError0);
                this.exception = new RuntimeException(outOfMemoryError0);
            }
            return null;
        }

        @Override  // android.os.AsyncTask
        public Object doInBackground(Object[] arr_object) {
            return this.doInBackground(((Void[])arr_object));
        }

        public void onPostExecute(Bitmap bitmap0) {
            SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
            Tile subsamplingScaleImageView$Tile0 = (Tile)this.tileRef.get();
            if(subsamplingScaleImageView0 != null && subsamplingScaleImageView$Tile0 != null) {
                if(bitmap0 != null) {
                    subsamplingScaleImageView$Tile0.bitmap = bitmap0;
                    subsamplingScaleImageView$Tile0.loading = false;
                    subsamplingScaleImageView0.onTileLoaded();
                    return;
                }
                if(this.exception != null && subsamplingScaleImageView0.onImageEventListener != null) {
                    subsamplingScaleImageView0.onImageEventListener.onTileLoadError(this.exception);
                }
            }
        }

        @Override  // android.os.AsyncTask
        public void onPostExecute(Object object0) {
            this.onPostExecute(((Bitmap)object0));
        }
    }

    static class TilesInitTask extends AsyncTask {
        private final WeakReference contextRef;
        private ImageRegionDecoder decoder;
        private final WeakReference decoderFactoryRef;
        private Exception exception;
        private final Uri source;
        private final WeakReference viewRef;

        public TilesInitTask(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0, DecoderFactory decoderFactory0, Uri uri0) {
            super();
            this.viewRef = new WeakReference(subsamplingScaleImageView0);
            this.contextRef = new WeakReference(context0);
            this.decoderFactoryRef = new WeakReference(decoderFactory0);
            this.source = uri0;
        }

        @Override  // android.os.AsyncTask
        public Object doInBackground(Object[] arr_object) {
            return this.doInBackground(((Void[])arr_object));
        }

        public int[] doInBackground(Void[] arr_void) {
            try {
                String s = this.source.toString();
                Context context0 = (Context)this.contextRef.get();
                DecoderFactory decoderFactory0 = (DecoderFactory)this.decoderFactoryRef.get();
                SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
                if(context0 != null && decoderFactory0 != null && subsamplingScaleImageView0 != null) {
                    subsamplingScaleImageView0.debug("TilesInitTask.doInBackground", new Object[0]);
                    ImageRegionDecoder imageRegionDecoder0 = (ImageRegionDecoder)decoderFactory0.make();
                    this.decoder = imageRegionDecoder0;
                    Point point0 = imageRegionDecoder0.init(context0, this.source);
                    int v = point0.x;
                    int v1 = point0.y;
                    int v2 = subsamplingScaleImageView0.getExifOrientation(context0, s);
                    if(subsamplingScaleImageView0.sRegion != null) {
                        subsamplingScaleImageView0.sRegion.left = Math.max(0, subsamplingScaleImageView0.sRegion.left);
                        subsamplingScaleImageView0.sRegion.top = Math.max(0, subsamplingScaleImageView0.sRegion.top);
                        subsamplingScaleImageView0.sRegion.right = Math.min(v, subsamplingScaleImageView0.sRegion.right);
                        subsamplingScaleImageView0.sRegion.bottom = Math.min(v1, subsamplingScaleImageView0.sRegion.bottom);
                        return new int[]{subsamplingScaleImageView0.sRegion.width(), subsamplingScaleImageView0.sRegion.height(), v2};
                    }
                    return new int[]{v, v1, v2};
                }
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.TAG, "Failed to initialise bitmap decoder", exception0);
                this.exception = exception0;
            }
            return null;
        }

        @Override  // android.os.AsyncTask
        public void onPostExecute(Object object0) {
            this.onPostExecute(((int[])object0));
        }

        public void onPostExecute(int[] arr_v) {
            SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
            if(subsamplingScaleImageView0 != null) {
                ImageRegionDecoder imageRegionDecoder0 = this.decoder;
                if(imageRegionDecoder0 != null && arr_v != null && arr_v.length == 3) {
                    subsamplingScaleImageView0.onTilesInited(imageRegionDecoder0, arr_v[0], arr_v[1], arr_v[2]);
                    return;
                }
                if(this.exception != null && subsamplingScaleImageView0.onImageEventListener != null) {
                    subsamplingScaleImageView0.onImageEventListener.onImageLoadError(this.exception);
                }
            }
        }
    }

    public static final int EASE_IN_OUT_QUAD = 2;
    public static final int EASE_OUT_QUAD = 1;
    private static final int MESSAGE_LONG_CLICK = 1;
    public static final int ORIENTATION_0 = 0;
    public static final int ORIENTATION_180 = 180;
    public static final int ORIENTATION_270 = 270;
    public static final int ORIENTATION_90 = 90;
    public static final int ORIENTATION_USE_EXIF = -1;
    public static final int ORIGIN_ANIM = 1;
    public static final int ORIGIN_DOUBLE_TAP_ZOOM = 4;
    public static final int ORIGIN_FLING = 3;
    public static final int ORIGIN_TOUCH = 2;
    public static final int PAN_LIMIT_CENTER = 3;
    public static final int PAN_LIMIT_INSIDE = 1;
    public static final int PAN_LIMIT_OUTSIDE = 2;
    public static final int SCALE_TYPE_CENTER_CROP = 2;
    public static final int SCALE_TYPE_CENTER_INSIDE = 1;
    public static final int SCALE_TYPE_CUSTOM = 3;
    public static final int SCALE_TYPE_START = 4;
    private static final String TAG = "SubsamplingScaleImageView";
    public static final int TILE_SIZE_AUTO = 0x7FFFFFFF;
    private static final List VALID_EASING_STYLES = null;
    private static final List VALID_ORIENTATIONS = null;
    private static final List VALID_PAN_LIMITS = null;
    private static final List VALID_SCALE_TYPES = null;
    private static final List VALID_ZOOM_STYLES = null;
    public static final int ZOOM_FOCUS_CENTER = 2;
    public static final int ZOOM_FOCUS_CENTER_IMMEDIATE = 3;
    public static final int ZOOM_FOCUS_FIXED = 1;
    private Anim anim;
    private Bitmap bitmap;
    private DecoderFactory bitmapDecoderFactory;
    private boolean bitmapIsCached;
    private boolean bitmapIsPreview;
    private Paint bitmapPaint;
    private boolean debug;
    private Paint debugLinePaint;
    private Paint debugTextPaint;
    private ImageRegionDecoder decoder;
    private final ReadWriteLock decoderLock;
    private final float density;
    private GestureDetector detector;
    private int doubleTapZoomDuration;
    private float doubleTapZoomScale;
    private int doubleTapZoomStyle;
    private final float[] dstArray;
    private boolean eagerLoadingEnabled;
    private Executor executor;
    private int fullImageSampleSize;
    private final Handler handler;
    private boolean imageLoadedSent;
    private boolean isPanning;
    private boolean isQuickScaling;
    private boolean isZooming;
    private Matrix matrix;
    private float maxScale;
    private int maxTileHeight;
    private int maxTileWidth;
    private int maxTouchCount;
    private float minScale;
    private int minimumScaleType;
    private int minimumTileDpi;
    private OnImageEventListener onImageEventListener;
    private View.OnLongClickListener onLongClickListener;
    private OnStateChangedListener onStateChangedListener;
    private int orientation;
    private Rect pRegion;
    private boolean panEnabled;
    private int panLimit;
    private Float pendingScale;
    private static Bitmap.Config preferredBitmapConfig;
    private boolean quickScaleEnabled;
    private float quickScaleLastDistance;
    private boolean quickScaleMoved;
    private PointF quickScaleSCenter;
    private final float quickScaleThreshold;
    private PointF quickScaleVLastPoint;
    private PointF quickScaleVStart;
    private boolean readySent;
    private DecoderFactory regionDecoderFactory;
    private int sHeight;
    private int sOrientation;
    private PointF sPendingCenter;
    private RectF sRect;
    private Rect sRegion;
    private PointF sRequestedCenter;
    private int sWidth;
    private ScaleAndTranslate satTemp;
    private float scale;
    private float scaleStart;
    private GestureDetector singleDetector;
    private final float[] srcArray;
    private Paint tileBgPaint;
    private Map tileMap;
    private Uri uri;
    private PointF vCenterStart;
    private float vDistStart;
    private PointF vTranslate;
    private PointF vTranslateBefore;
    private PointF vTranslateStart;
    private boolean zoomEnabled;

    static {
        SubsamplingScaleImageView.VALID_ORIENTATIONS = Arrays.asList(new Integer[]{0, 90, 180, 270, -1});
        SubsamplingScaleImageView.VALID_ZOOM_STYLES = Arrays.asList(new Integer[]{1, 2, 3});
        SubsamplingScaleImageView.VALID_EASING_STYLES = Arrays.asList(new Integer[]{2, 1});
        SubsamplingScaleImageView.VALID_PAN_LIMITS = Arrays.asList(new Integer[]{1, 2, 3});
        SubsamplingScaleImageView.VALID_SCALE_TYPES = Arrays.asList(new Integer[]{2, 1, 3, 4});
    }

    public SubsamplingScaleImageView(Context context0) {
        this(context0, null);
    }

    public SubsamplingScaleImageView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.orientation = 0;
        this.maxScale = 2.0f;
        this.minScale = this.minScale();
        this.minimumTileDpi = -1;
        this.panLimit = 1;
        this.minimumScaleType = 1;
        this.maxTileWidth = 0x7FFFFFFF;
        this.maxTileHeight = 0x7FFFFFFF;
        this.executor = AsyncTask.THREAD_POOL_EXECUTOR;
        this.eagerLoadingEnabled = true;
        this.panEnabled = true;
        this.zoomEnabled = true;
        this.quickScaleEnabled = true;
        this.doubleTapZoomScale = 1.0f;
        this.doubleTapZoomStyle = 1;
        this.doubleTapZoomDuration = 500;
        this.decoderLock = new ReentrantReadWriteLock(true);
        this.bitmapDecoderFactory = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.regionDecoderFactory = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.srcArray = new float[8];
        this.dstArray = new float[8];
        this.density = this.getResources().getDisplayMetrics().density;
        this.setMinimumDpi(0xA0);
        this.setDoubleTapZoomDpi(0xA0);
        this.setMinimumTileDpi(320);
        this.setGestureDetector(context0);
        this.handler = new Handler(new Handler.Callback() {
            {
                SubsamplingScaleImageView.this = subsamplingScaleImageView0;
                super();
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.what == 1 && SubsamplingScaleImageView.access$000(SubsamplingScaleImageView.this) != null) {
                    SubsamplingScaleImageView.access$102(SubsamplingScaleImageView.this, 0);
                    SubsamplingScaleImageView.access$201(SubsamplingScaleImageView.this, SubsamplingScaleImageView.access$000(SubsamplingScaleImageView.this));
                    SubsamplingScaleImageView.this.performLongClick();
                    SubsamplingScaleImageView.access$301(SubsamplingScaleImageView.this, null);
                }
                return true;
            }
        });
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.SubsamplingScaleImageView);
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_assetName)) {
                String s = typedArray0.getString(styleable.SubsamplingScaleImageView_assetName);
                if(s != null && s.length() > 0) {
                    this.setImage(ImageSource.asset(s).tilingEnabled());
                }
            }
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_src)) {
                int v = typedArray0.getResourceId(styleable.SubsamplingScaleImageView_src, 0);
                if(v > 0) {
                    this.setImage(ImageSource.resource(v).tilingEnabled());
                }
            }
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_panEnabled)) {
                this.setPanEnabled(typedArray0.getBoolean(styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_zoomEnabled)) {
                this.setZoomEnabled(typedArray0.getBoolean(styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                this.setQuickScaleEnabled(typedArray0.getBoolean(styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if(typedArray0.hasValue(styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                this.setTileBackgroundColor(typedArray0.getColor(styleable.SubsamplingScaleImageView_tileBackgroundColor, 0));
            }
            typedArray0.recycle();
        }
        this.quickScaleThreshold = TypedValue.applyDimension(1, 20.0f, context0.getResources().getDisplayMetrics());
    }

    public static View.OnLongClickListener access$000(SubsamplingScaleImageView subsamplingScaleImageView0) {
        return subsamplingScaleImageView0.onLongClickListener;
    }

    public static int access$102(SubsamplingScaleImageView subsamplingScaleImageView0, int v) {
        subsamplingScaleImageView0.maxTouchCount = v;
        return v;
    }

    public static void access$201(SubsamplingScaleImageView subsamplingScaleImageView0, View.OnLongClickListener view$OnLongClickListener0) {
        subsamplingScaleImageView0.super.setOnLongClickListener(view$OnLongClickListener0);
    }

    public static void access$301(SubsamplingScaleImageView subsamplingScaleImageView0, View.OnLongClickListener view$OnLongClickListener0) {
        subsamplingScaleImageView0.super.setOnLongClickListener(view$OnLongClickListener0);
    }

    public AnimationBuilder animateCenter(PointF pointF0) {
        return this.isReady() ? new AnimationBuilder(this, pointF0, null) : null;
    }

    public AnimationBuilder animateScale(float f) {
        return this.isReady() ? new AnimationBuilder(this, f, null) : null;
    }

    public AnimationBuilder animateScaleAndCenter(float f, PointF pointF0) {
        return this.isReady() ? new AnimationBuilder(this, f, pointF0, null) : null;
    }

    private int calculateInSampleSize(float f) {
        int v3;
        if(this.minimumTileDpi > 0) {
            DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
            f *= ((float)this.minimumTileDpi) / ((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f);
        }
        int v = 1;
        int v1 = (int)(((float)this.sWidth()) * f);
        int v2 = (int)(((float)this.sHeight()) * f);
        if(v1 != 0 && v2 != 0) {
            if(this.sHeight() > v2 || this.sWidth() > v1) {
                v3 = Math.round(((float)this.sHeight()) / ((float)v2));
                int v4 = Math.round(((float)this.sWidth()) / ((float)v1));
                if(v3 >= v4) {
                    v3 = v4;
                }
            }
            else {
                v3 = 1;
            }
            while(v * 2 < v3) {
                v *= 2;
            }
            return v;
        }
        return 0x20;
    }

    private boolean checkImageLoaded() {
        boolean z = this.isBaseLayerReady();
        if(!this.imageLoadedSent && z) {
            this.preDraw();
            this.imageLoadedSent = true;
            OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
            if(subsamplingScaleImageView$OnImageEventListener0 != null) {
                subsamplingScaleImageView$OnImageEventListener0.onImageLoaded();
            }
        }
        return z;
    }

    private boolean checkReady() {
        boolean z = this.getWidth() > 0 && this.getHeight() > 0 && this.sWidth > 0 && this.sHeight > 0 && (this.bitmap != null || this.isBaseLayerReady());
        if(!this.readySent && z) {
            this.preDraw();
            this.readySent = true;
            OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
            if(subsamplingScaleImageView$OnImageEventListener0 != null) {
                subsamplingScaleImageView$OnImageEventListener0.onReady();
            }
        }
        return z;
    }

    private void createPaints() {
        if(this.bitmapPaint == null) {
            Paint paint0 = new Paint();
            this.bitmapPaint = paint0;
            paint0.setAntiAlias(true);
            this.bitmapPaint.setFilterBitmap(true);
            this.bitmapPaint.setDither(true);
        }
        if((this.debugTextPaint == null || this.debugLinePaint == null) && this.debug) {
            Paint paint1 = new Paint();
            this.debugTextPaint = paint1;
            paint1.setTextSize(((float)this.px(12)));
            this.debugTextPaint.setColor(0xFFFF00FF);
            this.debugTextPaint.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            this.debugLinePaint = paint2;
            paint2.setColor(0xFFFF00FF);
            this.debugLinePaint.setStyle(Paint.Style.STROKE);
            this.debugLinePaint.setStrokeWidth(((float)this.px(1)));
        }
    }

    private void debug(String s, Object[] arr_object) {
        if(this.debug) {
            Log.d(SubsamplingScaleImageView.TAG, String.format(s, arr_object));
        }
    }

    private float distance(float f, float f1, float f2, float f3) {
        return (float)Math.sqrt((f2 - f3) * (f2 - f3) + (f - f1) * (f - f1));
    }

    private void doubleTapZoom(PointF pointF0, PointF pointF1) {
        if(!this.panEnabled) {
            PointF pointF2 = this.sRequestedCenter;
            if(pointF2 == null) {
                pointF0.x = (float)(this.sWidth() / 2);
                pointF0.y = (float)(this.sHeight() / 2);
            }
            else {
                pointF0.x = pointF2.x;
                pointF0.y = pointF2.y;
            }
        }
        float f = Math.min(this.maxScale, this.doubleTapZoomScale);
        boolean z = Double.compare(this.scale, ((double)f) * 0.9) <= 0 || this.scale == this.minScale;
        if(!z) {
            f = this.minScale();
        }
        int v = this.doubleTapZoomStyle;
        if(v == 3) {
            this.setScaleAndCenter(f, pointF0);
        }
        else if(v == 2 || !z || !this.panEnabled) {
            AnimationBuilder.access$1300(new AnimationBuilder(this, f, pointF0, null).withInterruptible(false).withDuration(((long)this.doubleTapZoomDuration)), 4).start();
        }
        else if(v == 1) {
            AnimationBuilder.access$1300(new AnimationBuilder(this, f, pointF0, pointF1, null).withInterruptible(false).withDuration(((long)this.doubleTapZoomDuration)), 4).start();
        }
        this.invalidate();
    }

    private float ease(int v, long v1, float f, float f1, long v2) {
        switch(v) {
            case 1: {
                return this.easeOutQuad(v1, f, f1, v2);
            }
            case 2: {
                return this.easeInOutQuad(v1, f, f1, v2);
            }
            default: {
                throw new IllegalStateException("Unexpected easing type: " + v);
            }
        }
    }

    private float easeInOutQuad(long v, float f, float f1, long v1) {
        float f2 = ((float)v) / (((float)v1) / 2.0f);
        return f2 < 1.0f ? f1 / 2.0f * f2 * f2 + f : ((f2 - 1.0f - 2.0f) * (f2 - 1.0f) - 1.0f) * (-f1 / 2.0f) + f;
    }

    private float easeOutQuad(long v, float f, float f1, long v1) {
        float f2 = ((float)v) / ((float)v1);
        return (f2 - 2.0f) * (-f1 * f2) + f;
    }

    private void execute(AsyncTask asyncTask0) {
        asyncTask0.executeOnExecutor(this.executor, new Void[0]);
    }

    private void fileSRect(Rect rect0, Rect rect1) {
        switch(this.getRequiredRotation()) {
            case 0: {
                rect1.set(rect0);
                return;
            }
            case 90: {
                rect1.set(rect0.top, this.sHeight - rect0.right, rect0.bottom, this.sHeight - rect0.left);
                return;
            }
            case 180: {
                rect1.set(this.sWidth - rect0.right, this.sHeight - rect0.bottom, this.sWidth - rect0.left, this.sHeight - rect0.top);
                return;
            }
            default: {
                rect1.set(this.sWidth - rect0.bottom, rect0.left, this.sWidth - rect0.top, rect0.right);
            }
        }
    }

    private void fitToBounds(boolean z) {
        boolean z1;
        if(this.vTranslate == null) {
            this.vTranslate = new PointF(0.0f, 0.0f);
            z1 = true;
        }
        else {
            z1 = false;
        }
        if(this.satTemp == null) {
            this.satTemp = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f), null);
        }
        ScaleAndTranslate.access$4702(this.satTemp, this.scale);
        ScaleAndTranslate.access$4800(this.satTemp).set(this.vTranslate);
        this.fitToBounds(z, this.satTemp);
        this.scale = ScaleAndTranslate.access$4700(this.satTemp);
        this.vTranslate.set(ScaleAndTranslate.access$4800(this.satTemp));
        if(z1 && this.minimumScaleType != 4) {
            this.vTranslate.set(this.vTranslateForSCenter(((float)(this.sWidth() / 2)), ((float)(this.sHeight() / 2)), this.scale));
        }
    }

    private void fitToBounds(boolean z, ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
        float f8;
        float f7;
        float f4;
        if(this.panLimit == 2 && this.isReady()) {
            z = false;
        }
        PointF pointF0 = ScaleAndTranslate.access$4800(subsamplingScaleImageView$ScaleAndTranslate0);
        float f = this.limitedScale(ScaleAndTranslate.access$4700(subsamplingScaleImageView$ScaleAndTranslate0));
        float f1 = ((float)this.sWidth()) * f;
        float f2 = ((float)this.sHeight()) * f;
        if(this.panLimit == 3 && this.isReady()) {
            pointF0.x = Math.max(pointF0.x, ((float)(this.getWidth() / 2)) - f1);
            pointF0.y = Math.max(pointF0.y, ((float)(this.getHeight() / 2)) - f2);
        }
        else if(z) {
            pointF0.x = Math.max(pointF0.x, ((float)this.getWidth()) - f1);
            pointF0.y = Math.max(pointF0.y, ((float)this.getHeight()) - f2);
        }
        else {
            pointF0.x = Math.max(pointF0.x, -f1);
            pointF0.y = Math.max(pointF0.y, -f2);
        }
        float f3 = 0.5f;
        if(this.getPaddingLeft() > 0 || this.getPaddingRight() > 0) {
            float f5 = (float)this.getPaddingLeft();
            int v = this.getPaddingLeft();
            f4 = f5 / ((float)(this.getPaddingRight() + v));
        }
        else {
            f4 = 0.5f;
        }
        if(this.getPaddingTop() > 0 || this.getPaddingBottom() > 0) {
            float f6 = (float)this.getPaddingTop();
            int v1 = this.getPaddingTop();
            f3 = f6 / ((float)(this.getPaddingBottom() + v1));
        }
        if(this.panLimit == 3 && this.isReady()) {
            f7 = (float)Math.max(0, this.getWidth() / 2);
            f8 = (float)Math.max(0, this.getHeight() / 2);
        }
        else if(z) {
            f7 = Math.max(0.0f, (((float)this.getWidth()) - f1) * f4);
            f8 = Math.max(0.0f, (((float)this.getHeight()) - f2) * f3);
        }
        else {
            f7 = (float)Math.max(0, this.getWidth());
            f8 = (float)Math.max(0, this.getHeight());
        }
        pointF0.x = Math.min(pointF0.x, f7);
        pointF0.y = Math.min(pointF0.y, f8);
        ScaleAndTranslate.access$4702(subsamplingScaleImageView$ScaleAndTranslate0, f);
    }

    public final int getAppliedOrientation() {
        return this.getRequiredRotation();
    }

    public final PointF getCenter() {
        return this.viewToSourceCoord(((float)(this.getWidth() / 2)), ((float)(this.getHeight() / 2)));
    }

    private int getExifOrientation(Context context0, String s) {
        Cursor cursor0;
        int v = 0;
        if(s.startsWith("content")) {
            try {
                try {
                    cursor0 = null;
                    cursor0 = context0.getContentResolver().query(Uri.parse(s), new String[]{"orientation"}, null, null, null);
                    if(cursor0 != null && cursor0.moveToFirst()) {
                        int v1 = cursor0.getInt(0);
                        if(!SubsamplingScaleImageView.VALID_ORIENTATIONS.contains(v1) || v1 == -1) {
                            Log.w(SubsamplingScaleImageView.TAG, "Unsupported orientation: " + v1);
                        }
                        else {
                            v = v1;
                        }
                    }
                    goto label_17;
                }
                catch(Exception unused_ex) {
                    Log.w(SubsamplingScaleImageView.TAG, "Could not get orientation of image from media store");
                    if(cursor0 != null) {
                        goto label_18;
                    }
                }
                return v;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        label_17:
            if(cursor0 != null) {
            label_18:
                cursor0.close();
                return v;
            }
        }
        else if(s.startsWith("file:///") && !s.startsWith("file:///android_asset/")) {
            try {
                int v2 = new h(s.substring(7)).getAttributeInt("Orientation", 1);
                if(v2 != 0 && v2 != 1) {
                    switch(v2) {
                        case 3: {
                            return 180;
                        }
                        case 6: {
                            return 90;
                        }
                        case 8: {
                            return 270;
                        }
                        default: {
                            Log.w(SubsamplingScaleImageView.TAG, "Unsupported EXIF orientation: " + v2);
                            return 0;
                        }
                    }
                }
            }
            catch(Exception unused_ex) {
                Log.w(SubsamplingScaleImageView.TAG, "Could not get EXIF orientation of image");
            }
        }
        return v;
    }

    private Point getMaxBitmapDimensions(Canvas canvas0) {
        return new Point(Math.min(canvas0.getMaximumBitmapWidth(), this.maxTileWidth), Math.min(canvas0.getMaximumBitmapHeight(), this.maxTileHeight));
    }

    public float getMaxScale() {
        return this.maxScale;
    }

    public final float getMinScale() {
        return this.minScale();
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final void getPanRemaining(RectF rectF0) {
        if(!this.isReady()) {
            return;
        }
        float f = this.scale * ((float)this.sWidth());
        float f1 = this.scale * ((float)this.sHeight());
        int v = this.panLimit;
        if(v == 3) {
            rectF0.top = Math.max(0.0f, -(this.vTranslate.y - ((float)(this.getHeight() / 2))));
            rectF0.left = Math.max(0.0f, -(this.vTranslate.x - ((float)(this.getWidth() / 2))));
            rectF0.bottom = Math.max(0.0f, this.vTranslate.y - (((float)(this.getHeight() / 2)) - f1));
            rectF0.right = Math.max(0.0f, this.vTranslate.x - (((float)(this.getWidth() / 2)) - f));
            return;
        }
        if(v == 2) {
            rectF0.top = Math.max(0.0f, -(this.vTranslate.y - ((float)this.getHeight())));
            rectF0.left = Math.max(0.0f, -(this.vTranslate.x - ((float)this.getWidth())));
            rectF0.bottom = Math.max(0.0f, this.vTranslate.y + f1);
            rectF0.right = Math.max(0.0f, this.vTranslate.x + f);
            return;
        }
        rectF0.top = Math.max(0.0f, -this.vTranslate.y);
        rectF0.left = Math.max(0.0f, -this.vTranslate.x);
        rectF0.bottom = Math.max(0.0f, f1 + this.vTranslate.y - ((float)this.getHeight()));
        rectF0.right = Math.max(0.0f, f + this.vTranslate.x - ((float)this.getWidth()));
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return SubsamplingScaleImageView.preferredBitmapConfig;
    }

    private int getRequiredRotation() {
        return this.orientation == -1 ? this.sOrientation : this.orientation;
    }

    public final int getSHeight() {
        return this.sHeight;
    }

    public final int getSWidth() {
        return this.sWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final ImageViewState getState() {
        return this.vTranslate == null || this.sWidth <= 0 || this.sHeight <= 0 ? null : new ImageViewState(this.getScale(), this.getCenter(), this.getOrientation());
    }

    public boolean hasImage() {
        return this.uri != null || this.bitmap != null;
    }

    private void initialiseBaseLayer(Point point0) {
        __monitor_enter(this);
        try {
            this.debug("initialiseBaseLayer maxTileDimensions=%dx%d", new Object[]{point0.x, point0.y});
            ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0 = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f), null);
            this.satTemp = subsamplingScaleImageView$ScaleAndTranslate0;
            this.fitToBounds(true, subsamplingScaleImageView$ScaleAndTranslate0);
            int v = this.calculateInSampleSize(ScaleAndTranslate.access$4700(this.satTemp));
            this.fullImageSampleSize = v;
            if(v > 1) {
                this.fullImageSampleSize = v / 2;
            }
            if(this.fullImageSampleSize == 1 && this.sRegion == null && this.sWidth() < point0.x && this.sHeight() < point0.y) {
                this.decoder.recycle();
                this.decoder = null;
                this.execute(new BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, this.uri, false));
            }
            else {
                this.initialiseTileMap(point0);
                for(Object object0: ((List)this.tileMap.get(this.fullImageSampleSize))) {
                    this.execute(new TileLoadTask(this, this.decoder, ((Tile)object0)));
                }
                this.refreshRequiredTiles(true);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    private void initialiseTileMap(Point point0) {
        this.debug("initialiseTileMap maxTileDimensions=%dx%d", new Object[]{point0.x, point0.y});
        this.tileMap = new LinkedHashMap();
        int v = this.fullImageSampleSize;
        int v1 = 1;
        int v2 = 1;
        while(true) {
            int v3 = this.sWidth() / v1;
            int v4 = this.sHeight() / v2;
            int v5 = v3 / v;
            int v6 = v4 / v;
            while(v5 + v1 + 1 > point0.x || ((double)v5) > ((double)this.getWidth()) * 1.25 && v < this.fullImageSampleSize) {
                ++v1;
                v3 = this.sWidth() / v1;
                v5 = v3 / v;
            }
            while(v6 + v2 + 1 > point0.y || ((double)v6) > ((double)this.getHeight()) * 1.25 && v < this.fullImageSampleSize) {
                ++v2;
                v4 = this.sHeight() / v2;
                v6 = v4 / v;
            }
            ArrayList arrayList0 = new ArrayList(v1 * v2);
            for(int v7 = 0; v7 < v1; ++v7) {
                for(int v8 = 0; v8 < v2; ++v8) {
                    Tile subsamplingScaleImageView$Tile0 = new Tile(null);
                    Tile.access$4302(subsamplingScaleImageView$Tile0, v);
                    Tile.access$402(subsamplingScaleImageView$Tile0, v == this.fullImageSampleSize);
                    Tile.access$4102(subsamplingScaleImageView$Tile0, new Rect(v7 * v3, v8 * v4, (v7 == v1 - 1 ? this.sWidth() : (v7 + 1) * v3), (v8 == v2 - 1 ? this.sHeight() : (v8 + 1) * v4)));
                    Tile.access$4202(subsamplingScaleImageView$Tile0, new Rect(0, 0, 0, 0));
                    Tile.access$5002(subsamplingScaleImageView$Tile0, new Rect(Tile.access$4100(subsamplingScaleImageView$Tile0)));
                    arrayList0.add(subsamplingScaleImageView$Tile0);
                }
            }
            this.tileMap.put(v, arrayList0);
            if(v == 1) {
                break;
            }
            v /= 2;
        }
    }

    private boolean isBaseLayerReady() {
        boolean z = true;
        if(this.bitmap != null && !this.bitmapIsPreview) {
            return true;
        }
        Map map0 = this.tileMap;
        if(map0 != null) {
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(((int)(((Integer)map$Entry0.getKey()))) == this.fullImageSampleSize) {
                    for(Object object1: ((List)map$Entry0.getValue())) {
                        if(Tile.access$4000(((Tile)object1)) || Tile.access$500(((Tile)object1)) == null) {
                            z = false;
                        }
                    }
                }
            }
            return z;
        }
        return false;
    }

    public final boolean isImageLoaded() {
        return this.imageLoadedSent;
    }

    public final boolean isPanEnabled() {
        return this.panEnabled;
    }

    public final boolean isQuickScaleEnabled() {
        return this.quickScaleEnabled;
    }

    public final boolean isReady() {
        return this.readySent;
    }

    public final boolean isZoomEnabled() {
        return this.zoomEnabled;
    }

    private PointF limitedSCenter(float f, float f1, float f2, PointF pointF0) {
        PointF pointF1 = this.vTranslateForSCenter(f, f1, f2);
        int v = this.getPaddingLeft();
        int v1 = this.getWidth();
        int v2 = this.getPaddingRight();
        int v3 = this.getPaddingLeft();
        int v4 = this.getPaddingTop();
        int v5 = this.getHeight();
        int v6 = this.getPaddingBottom();
        int v7 = this.getPaddingTop();
        pointF0.set((((float)((v1 - v2 - v3) / 2 + v)) - pointF1.x) / f2, (((float)((v5 - v6 - v7) / 2 + v4)) - pointF1.y) / f2);
        return pointF0;
    }

    private float limitedScale(float f) {
        float f1 = Math.max(this.minScale(), f);
        return Math.min(this.maxScale, f1);
    }

    private float minScale() {
        int v = this.getPaddingBottom();
        int v1 = this.getPaddingTop() + v;
        int v2 = this.getPaddingLeft();
        int v3 = this.getPaddingRight() + v2;
        switch(this.minimumScaleType) {
            case 3: {
                return this.minScale > 0.0f ? this.minScale : Math.min(((float)(this.getWidth() - v3)) / ((float)this.sWidth()), ((float)(this.getHeight() - v1)) / ((float)this.sHeight()));
            }
            case 2: 
            case 4: {
                return Math.max(((float)(this.getWidth() - v3)) / ((float)this.sWidth()), ((float)(this.getHeight() - v1)) / ((float)this.sHeight()));
            }
            default: {
                return Math.min(((float)(this.getWidth() - v3)) / ((float)this.sWidth()), ((float)(this.getHeight() - v1)) / ((float)this.sHeight()));
            }
        }
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        int v4;
        float f8;
        super.onDraw(canvas0);
        this.createPaints();
        if(this.sWidth != 0 && this.sHeight != 0 && this.getWidth() != 0 && this.getHeight() != 0) {
            if(this.tileMap == null && this.decoder != null) {
                this.initialiseBaseLayer(this.getMaxBitmapDimensions(canvas0));
            }
            if(!this.checkReady()) {
                return;
            }
            this.preDraw();
            if(this.anim != null && Anim.access$3100(this.anim) != null) {
                float f = this.scale;
                if(this.vTranslateBefore == null) {
                    this.vTranslateBefore = new PointF(0.0f, 0.0f);
                }
                this.vTranslateBefore.set(this.vTranslate);
                long v = System.currentTimeMillis() - Anim.access$3200(this.anim);
                boolean z = v > Anim.access$3300(this.anim);
                long v1 = Math.min(v, Anim.access$3300(this.anim));
                this.scale = this.ease(Anim.access$3400(this.anim), v1, Anim.access$3500(this.anim), Anim.access$3600(this.anim) - Anim.access$3500(this.anim), Anim.access$3300(this.anim));
                float f1 = this.ease(Anim.access$3400(this.anim), v1, Anim.access$3100(this.anim).x, Anim.access$3700(this.anim).x - Anim.access$3100(this.anim).x, Anim.access$3300(this.anim));
                float f2 = this.ease(Anim.access$3400(this.anim), v1, Anim.access$3100(this.anim).y, Anim.access$3700(this.anim).y - Anim.access$3100(this.anim).y, Anim.access$3300(this.anim));
                this.vTranslate.x -= this.sourceToViewX(Anim.access$3800(this.anim).x) - f1;
                this.vTranslate.y -= this.sourceToViewY(Anim.access$3800(this.anim).y) - f2;
                this.fitToBounds(z || Anim.access$3500(this.anim) == Anim.access$3600(this.anim));
                this.sendStateChanged(f, this.vTranslateBefore, Anim.access$3900(this.anim));
                this.refreshRequiredTiles(z);
                if(z) {
                    if(Anim.access$2800(this.anim) != null) {
                        try {
                            Anim.access$2800(this.anim).onComplete();
                        }
                        catch(Exception exception0) {
                            Log.w(SubsamplingScaleImageView.TAG, "Error thrown by animation listener", exception0);
                        }
                    }
                    this.anim = null;
                }
                this.invalidate();
            }
            if(this.tileMap == null || !this.isBaseLayerReady()) {
                Bitmap bitmap0 = this.bitmap;
                if(bitmap0 != null) {
                    float f7 = this.scale;
                    if(this.bitmapIsPreview) {
                        f7 *= ((float)this.sWidth) / ((float)bitmap0.getWidth());
                        f8 = this.scale * (((float)this.sHeight) / ((float)this.bitmap.getHeight()));
                    }
                    else {
                        f8 = f7;
                    }
                    if(this.matrix == null) {
                        this.matrix = new Matrix();
                    }
                    this.matrix.reset();
                    this.matrix.postScale(f7, f8);
                    this.matrix.postRotate(((float)this.getRequiredRotation()));
                    this.matrix.postTranslate(this.vTranslate.x, this.vTranslate.y);
                    if(this.getRequiredRotation() == 180) {
                        this.matrix.postTranslate(((float)this.sWidth) * this.scale, this.scale * ((float)this.sHeight));
                    }
                    else {
                        switch(this.getRequiredRotation()) {
                            case 90: {
                                this.matrix.postTranslate(this.scale * ((float)this.sHeight), 0.0f);
                                break;
                            }
                            case 270: {
                                this.matrix.postTranslate(0.0f, this.scale * ((float)this.sWidth));
                            }
                        }
                    }
                    if(this.tileBgPaint != null) {
                        if(this.sRect == null) {
                            this.sRect = new RectF();
                        }
                        this.sRect.set(0.0f, 0.0f, ((float)(this.bitmapIsPreview ? this.bitmap.getWidth() : this.sWidth)), ((float)(this.bitmapIsPreview ? this.bitmap.getHeight() : this.sHeight)));
                        this.matrix.mapRect(this.sRect);
                        canvas0.drawRect(this.sRect, this.tileBgPaint);
                    }
                    canvas0.drawBitmap(this.bitmap, this.matrix, this.bitmapPaint);
                }
            }
            else {
                int v2 = Math.min(this.fullImageSampleSize, this.calculateInSampleSize(this.scale));
                int v3 = 0;
                for(Object object0: this.tileMap.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    if(((int)(((Integer)map$Entry0.getKey()))) == v2) {
                        for(Object object1: ((List)map$Entry0.getValue())) {
                            Tile subsamplingScaleImageView$Tile0 = (Tile)object1;
                            if(Tile.access$400(subsamplingScaleImageView$Tile0) && (Tile.access$4000(subsamplingScaleImageView$Tile0) || Tile.access$500(subsamplingScaleImageView$Tile0) == null)) {
                                v3 = 1;
                            }
                        }
                    }
                }
                for(Object object2: this.tileMap.entrySet()) {
                    Map.Entry map$Entry1 = (Map.Entry)object2;
                    if(((int)(((Integer)map$Entry1.getKey()))) == v2 || v3 != 0) {
                        for(Object object3: ((List)map$Entry1.getValue())) {
                            Tile subsamplingScaleImageView$Tile1 = (Tile)object3;
                            this.sourceToViewRect(Tile.access$4100(subsamplingScaleImageView$Tile1), Tile.access$4200(subsamplingScaleImageView$Tile1));
                            if(Tile.access$4000(subsamplingScaleImageView$Tile1) || Tile.access$500(subsamplingScaleImageView$Tile1) == null) {
                                v4 = v3;
                                if(Tile.access$4000(subsamplingScaleImageView$Tile1) && this.debug) {
                                    canvas0.drawText("LOADING", ((float)(Tile.access$4200(subsamplingScaleImageView$Tile1).left + this.px(5))), ((float)(Tile.access$4200(subsamplingScaleImageView$Tile1).top + this.px(35))), this.debugTextPaint);
                                }
                            }
                            else {
                                if(this.tileBgPaint != null) {
                                    canvas0.drawRect(Tile.access$4200(subsamplingScaleImageView$Tile1), this.tileBgPaint);
                                }
                                if(this.matrix == null) {
                                    this.matrix = new Matrix();
                                }
                                this.matrix.reset();
                                float f3 = (float)Tile.access$500(subsamplingScaleImageView$Tile1).getWidth();
                                float f4 = (float)Tile.access$500(subsamplingScaleImageView$Tile1).getWidth();
                                float f5 = (float)Tile.access$500(subsamplingScaleImageView$Tile1).getHeight();
                                v4 = v3;
                                float f6 = (float)Tile.access$500(subsamplingScaleImageView$Tile1).getHeight();
                                this.setMatrixArray(this.srcArray, 0.0f, 0.0f, f3, 0.0f, f4, f5, 0.0f, f6);
                                if(this.getRequiredRotation() == 0) {
                                    this.setMatrixArray(this.dstArray, ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom));
                                }
                                else {
                                    switch(this.getRequiredRotation()) {
                                        case 90: {
                                            this.setMatrixArray(this.dstArray, ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top));
                                            break;
                                        }
                                        case 180: {
                                            this.setMatrixArray(this.dstArray, ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top));
                                            break;
                                        }
                                        case 270: {
                                            this.setMatrixArray(this.dstArray, ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).left), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).top), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).right), ((float)Tile.access$4200(subsamplingScaleImageView$Tile1).bottom));
                                        }
                                    }
                                }
                                this.matrix.setPolyToPoly(this.srcArray, 0, this.dstArray, 0, 4);
                                canvas0.drawBitmap(Tile.access$500(subsamplingScaleImageView$Tile1), this.matrix, this.bitmapPaint);
                                if(this.debug) {
                                    canvas0.drawRect(Tile.access$4200(subsamplingScaleImageView$Tile1), this.debugLinePaint);
                                }
                            }
                            if(Tile.access$400(subsamplingScaleImageView$Tile1) && this.debug) {
                                canvas0.drawText("ISS " + Tile.access$4300(subsamplingScaleImageView$Tile1) + " RECT " + Tile.access$4100(subsamplingScaleImageView$Tile1).top + "," + Tile.access$4100(subsamplingScaleImageView$Tile1).left + "," + Tile.access$4100(subsamplingScaleImageView$Tile1).bottom + "," + Tile.access$4100(subsamplingScaleImageView$Tile1).right, ((float)(Tile.access$4200(subsamplingScaleImageView$Tile1).left + this.px(5))), ((float)(Tile.access$4200(subsamplingScaleImageView$Tile1).top + this.px(15))), this.debugTextPaint);
                            }
                            v3 = v4;
                        }
                    }
                }
            }
            if(this.debug) {
                Locale locale0 = Locale.ENGLISH;
                canvas0.drawText("Scale: " + String.format(locale0, "%.2f", this.scale) + " (" + String.format(locale0, "%.2f", this.minScale()) + " - " + String.format(locale0, "%.2f", this.maxScale) + ")", ((float)this.px(5)), ((float)this.px(15)), this.debugTextPaint);
                canvas0.drawText("Translate: " + String.format(locale0, "%.2f", this.vTranslate.x) + ":" + String.format(locale0, "%.2f", this.vTranslate.y), ((float)this.px(5)), ((float)this.px(30)), this.debugTextPaint);
                PointF pointF0 = this.getCenter();
                canvas0.drawText("Source center: " + String.format(locale0, "%.2f", pointF0.x) + ":" + String.format(locale0, "%.2f", pointF0.y), ((float)this.px(5)), ((float)this.px(45)), this.debugTextPaint);
                Anim subsamplingScaleImageView$Anim0 = this.anim;
                if(subsamplingScaleImageView$Anim0 != null) {
                    PointF pointF1 = this.sourceToViewCoord(Anim.access$4400(subsamplingScaleImageView$Anim0));
                    PointF pointF2 = this.sourceToViewCoord(Anim.access$4500(this.anim));
                    PointF pointF3 = this.sourceToViewCoord(Anim.access$3800(this.anim));
                    canvas0.drawCircle(pointF1.x, pointF1.y, ((float)this.px(10)), this.debugLinePaint);
                    this.debugLinePaint.setColor(0xFFFF0000);
                    canvas0.drawCircle(pointF2.x, pointF2.y, ((float)this.px(20)), this.debugLinePaint);
                    this.debugLinePaint.setColor(0xFF0000FF);
                    canvas0.drawCircle(pointF3.x, pointF3.y, ((float)this.px(25)), this.debugLinePaint);
                    this.debugLinePaint.setColor(0xFF00FFFF);
                    canvas0.drawCircle(((float)(this.getWidth() / 2)), ((float)(this.getHeight() / 2)), ((float)this.px(30)), this.debugLinePaint);
                }
                if(this.vCenterStart != null) {
                    this.debugLinePaint.setColor(0xFFFF0000);
                    canvas0.drawCircle(this.vCenterStart.x, this.vCenterStart.y, ((float)this.px(20)), this.debugLinePaint);
                }
                if(this.quickScaleSCenter != null) {
                    this.debugLinePaint.setColor(0xFF0000FF);
                    canvas0.drawCircle(this.sourceToViewX(this.quickScaleSCenter.x), this.sourceToViewY(this.quickScaleSCenter.y), ((float)this.px(35)), this.debugLinePaint);
                }
                if(this.quickScaleVStart != null && this.isQuickScaling) {
                    this.debugLinePaint.setColor(0xFF00FFFF);
                    canvas0.drawCircle(this.quickScaleVStart.x, this.quickScaleVStart.y, ((float)this.px(30)), this.debugLinePaint);
                }
                this.debugLinePaint.setColor(0xFFFF00FF);
            }
        }
    }

    private void onImageLoaded(Bitmap bitmap0, int v, boolean z) {
        __monitor_enter(this);
        try {
            this.debug("onImageLoaded", new Object[0]);
            if(this.sWidth > 0 && this.sHeight > 0 && (this.sWidth != bitmap0.getWidth() || this.sHeight != bitmap0.getHeight())) {
                this.reset(false);
            }
            Bitmap bitmap1 = this.bitmap;
            if(bitmap1 != null && !this.bitmapIsCached) {
                bitmap1.recycle();
            }
            if(this.bitmap != null && this.bitmapIsCached) {
                OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
                if(subsamplingScaleImageView$OnImageEventListener0 != null) {
                    subsamplingScaleImageView$OnImageEventListener0.onPreviewReleased();
                }
            }
            this.bitmapIsPreview = false;
            this.bitmapIsCached = z;
            this.bitmap = bitmap0;
            this.sWidth = bitmap0.getWidth();
            this.sHeight = bitmap0.getHeight();
            this.sOrientation = v;
            if(this.checkReady() || this.checkImageLoaded()) {
                this.invalidate();
                this.requestLayout();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onImageLoaded() {
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getMode(v1);
        int v4 = View.MeasureSpec.getSize(v);
        int v5 = View.MeasureSpec.getSize(v1);
        if(this.sWidth > 0 && this.sHeight > 0) {
            if(v2 != 0x40000000 && v3 != 0x40000000) {
                v4 = this.sWidth();
                v5 = this.sHeight();
            }
            else if(v3 != 0x40000000) {
                v5 = (int)(((double)this.sHeight()) / ((double)this.sWidth()) * ((double)v4));
            }
            else if(v2 != 0x40000000) {
                v4 = (int)(((double)this.sWidth()) / ((double)this.sHeight()) * ((double)v5));
            }
        }
        this.setMeasuredDimension(Math.max(v4, this.getSuggestedMinimumWidth()), Math.max(v5, this.getSuggestedMinimumHeight()));
    }

    private void onPreviewLoaded(Bitmap bitmap0) {
        __monitor_enter(this);
        try {
            this.debug("onPreviewLoaded", new Object[0]);
            if(this.bitmap == null && !this.imageLoadedSent) {
                Rect rect0 = this.pRegion;
                this.bitmap = rect0 == null ? bitmap0 : Bitmap.createBitmap(bitmap0, rect0.left, rect0.top, rect0.width(), this.pRegion.height());
                this.bitmapIsPreview = true;
                if(this.checkReady()) {
                    this.invalidate();
                    this.requestLayout();
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_12:
        __monitor_exit(this);
        return;
        try {
        label_14:
            bitmap0.recycle();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onReady() {
    }

    @Override  // android.view.View
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        this.debug("onSizeChanged %dx%d -> %dx%d", new Object[]{v2, v3, v, v1});
        PointF pointF0 = this.getCenter();
        if(this.readySent && pointF0 != null) {
            this.anim = null;
            this.pendingScale = this.scale;
            this.sPendingCenter = pointF0;
        }
    }

    private void onTileLoaded() {
        __monitor_enter(this);
        try {
            this.debug("onTileLoaded", new Object[0]);
            this.checkReady();
            this.checkImageLoaded();
            if(this.isBaseLayerReady()) {
                Bitmap bitmap0 = this.bitmap;
                if(bitmap0 != null) {
                    if(!this.bitmapIsCached) {
                        bitmap0.recycle();
                    }
                    this.bitmap = null;
                    OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
                    if(subsamplingScaleImageView$OnImageEventListener0 != null && this.bitmapIsCached) {
                        subsamplingScaleImageView$OnImageEventListener0.onPreviewReleased();
                    }
                    this.bitmapIsPreview = false;
                    this.bitmapIsCached = false;
                }
            }
            this.invalidate();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    private void onTilesInited(ImageRegionDecoder imageRegionDecoder0, int v, int v1, int v2) {
        __monitor_enter(this);
        try {
            this.debug("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", new Object[]{v, v1, this.orientation});
            if(this.sWidth > 0 && (this.sHeight > 0 && (this.sWidth != v || this.sHeight != v1))) {
                this.reset(false);
                Bitmap bitmap0 = this.bitmap;
                if(bitmap0 != null) {
                    if(!this.bitmapIsCached) {
                        bitmap0.recycle();
                    }
                    this.bitmap = null;
                    OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
                    if(subsamplingScaleImageView$OnImageEventListener0 != null && this.bitmapIsCached) {
                        subsamplingScaleImageView$OnImageEventListener0.onPreviewReleased();
                    }
                    this.bitmapIsPreview = false;
                    this.bitmapIsCached = false;
                }
            }
            this.decoder = imageRegionDecoder0;
            this.sWidth = v;
            this.sHeight = v1;
            this.sOrientation = v2;
            this.checkReady();
            if(!this.checkImageLoaded() && (this.maxTileWidth > 0 && this.maxTileWidth != 0x7FFFFFFF) && (this.maxTileHeight > 0 && this.maxTileHeight != 0x7FFFFFFF && this.getWidth() > 0 && this.getHeight() > 0)) {
                this.initialiseBaseLayer(new Point(this.maxTileWidth, this.maxTileHeight));
            }
            this.invalidate();
            this.requestLayout();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.anim != null && !Anim.access$2700(this.anim)) {
            this.requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if(this.anim != null && Anim.access$2800(this.anim) != null) {
            try {
                Anim.access$2800(this.anim).onInterruptedByUser();
            }
            catch(Exception exception0) {
                Log.w(SubsamplingScaleImageView.TAG, "Error thrown by animation listener", exception0);
            }
        }
        this.anim = null;
        if(this.vTranslate == null) {
            GestureDetector gestureDetector0 = this.singleDetector;
            if(gestureDetector0 != null) {
                gestureDetector0.onTouchEvent(motionEvent0);
            }
            return true;
        }
        if(!this.isQuickScaling && (this.detector == null || this.detector.onTouchEvent(motionEvent0))) {
            this.isZooming = false;
            this.isPanning = false;
            this.maxTouchCount = 0;
            return true;
        }
        if(this.vTranslateStart == null) {
            this.vTranslateStart = new PointF(0.0f, 0.0f);
        }
        if(this.vTranslateBefore == null) {
            this.vTranslateBefore = new PointF(0.0f, 0.0f);
        }
        if(this.vCenterStart == null) {
            this.vCenterStart = new PointF(0.0f, 0.0f);
        }
        float f = this.scale;
        this.vTranslateBefore.set(this.vTranslate);
        boolean z = this.onTouchEventInternal(motionEvent0);
        this.sendStateChanged(f, this.vTranslateBefore, 2);
        return z || super.onTouchEvent(motionEvent0);
    }

    private boolean onTouchEventInternal(MotionEvent motionEvent0) {
        int v = motionEvent0.getPointerCount();
        boolean z = false;
        switch(motionEvent0.getAction()) {
            case 2: {
                if(this.maxTouchCount > 0) {
                    if(v >= 2) {
                        float f4 = this.distance(motionEvent0.getX(0), motionEvent0.getX(1), motionEvent0.getY(0), motionEvent0.getY(1));
                        float f5 = motionEvent0.getX(0);
                        float f6 = (motionEvent0.getX(1) + f5) / 2.0f;
                        float f7 = motionEvent0.getY(0);
                        float f8 = (motionEvent0.getY(1) + f7) / 2.0f;
                        if(this.zoomEnabled && (this.distance(this.vCenterStart.x, f6, this.vCenterStart.y, f8) > 5.0f || Math.abs(f4 - this.vDistStart) > 5.0f || this.isPanning)) {
                            this.isZooming = true;
                            this.isPanning = true;
                            double f9 = (double)this.scale;
                            float f10 = Math.min(this.maxScale, f4 / this.vDistStart * this.scaleStart);
                            this.scale = f10;
                            if(f10 <= this.minScale()) {
                                this.vDistStart = f4;
                                this.scaleStart = this.minScale();
                                this.vCenterStart.set(f6, f8);
                                this.vTranslateStart.set(this.vTranslate);
                            }
                            else if(this.panEnabled) {
                                float f11 = this.vCenterStart.y - this.vTranslateStart.y;
                                float f12 = this.scale;
                                float f13 = this.scaleStart;
                                PointF pointF1 = this.vTranslate;
                                pointF1.x = f6 - f12 / f13 * (this.vCenterStart.x - this.vTranslateStart.x);
                                pointF1.y = f8 - f12 / f13 * f11;
                                if(((double)this.sHeight()) * f9 < ((double)this.getHeight()) && this.scale * ((float)this.sHeight()) >= ((float)this.getHeight()) || f9 * ((double)this.sWidth()) < ((double)this.getWidth()) && this.scale * ((float)this.sWidth()) >= ((float)this.getWidth())) {
                                    this.fitToBounds(true);
                                    this.vCenterStart.set(f6, f8);
                                    this.vTranslateStart.set(this.vTranslate);
                                    this.scaleStart = this.scale;
                                    this.vDistStart = f4;
                                }
                            }
                            else if(this.sRequestedCenter == null) {
                                PointF pointF4 = this.vTranslate;
                                pointF4.x = ((float)(this.getWidth() / 2)) - this.scale * ((float)(this.sWidth() / 2));
                                PointF pointF5 = this.vTranslate;
                                pointF5.y = ((float)(this.getHeight() / 2)) - this.scale * ((float)(this.sHeight() / 2));
                            }
                            else {
                                PointF pointF2 = this.vTranslate;
                                pointF2.x = ((float)(this.getWidth() / 2)) - this.scale * this.sRequestedCenter.x;
                                PointF pointF3 = this.vTranslate;
                                pointF3.y = ((float)(this.getHeight() / 2)) - this.scale * this.sRequestedCenter.y;
                            }
                            this.fitToBounds(true);
                            this.refreshRequiredTiles(this.eagerLoadingEnabled);
                            this.handler.removeMessages(1);
                            this.invalidate();
                            return true;
                        }
                    }
                    else {
                        if(this.isQuickScaling) {
                            float f14 = Math.abs(this.quickScaleVStart.y - motionEvent0.getY()) * 2.0f + this.quickScaleThreshold;
                            if(this.quickScaleLastDistance == -1.0f) {
                                this.quickScaleLastDistance = f14;
                            }
                            float f15 = motionEvent0.getY();
                            PointF pointF6 = this.quickScaleVLastPoint;
                            if(f15 > pointF6.y) {
                                z = true;
                            }
                            pointF6.set(0.0f, motionEvent0.getY());
                            float f16 = 1.0f;
                            float f17 = Math.abs(1.0f - f14 / this.quickScaleLastDistance);
                            if(f17 * 0.5f > 0.03f || this.quickScaleMoved) {
                                this.quickScaleMoved = true;
                                if(this.quickScaleLastDistance > 0.0f) {
                                    f16 = z ? f17 * 0.5f + 1.0f : 1.0f - f17 * 0.5f;
                                }
                                double f18 = (double)this.scale;
                                float f19 = Math.max(this.minScale(), Math.min(this.maxScale, this.scale * f16));
                                this.scale = f19;
                                if(this.panEnabled) {
                                    float f20 = this.vCenterStart.y;
                                    float f21 = f20 - this.vTranslateStart.y;
                                    float f22 = this.scaleStart;
                                    PointF pointF7 = this.vTranslate;
                                    pointF7.x = this.vCenterStart.x - f19 / f22 * (this.vCenterStart.x - this.vTranslateStart.x);
                                    pointF7.y = f20 - f19 / f22 * f21;
                                    if(((double)this.sHeight()) * f18 < ((double)this.getHeight()) && this.scale * ((float)this.sHeight()) >= ((float)this.getHeight()) || f18 * ((double)this.sWidth()) < ((double)this.getWidth()) && this.scale * ((float)this.sWidth()) >= ((float)this.getWidth())) {
                                        this.fitToBounds(true);
                                        this.vCenterStart.set(this.sourceToViewCoord(this.quickScaleSCenter));
                                        this.vTranslateStart.set(this.vTranslate);
                                        this.scaleStart = this.scale;
                                        f14 = 0.0f;
                                    }
                                }
                                else if(this.sRequestedCenter == null) {
                                    PointF pointF10 = this.vTranslate;
                                    pointF10.x = ((float)(this.getWidth() / 2)) - this.scale * ((float)(this.sWidth() / 2));
                                    PointF pointF11 = this.vTranslate;
                                    pointF11.y = ((float)(this.getHeight() / 2)) - this.scale * ((float)(this.sHeight() / 2));
                                }
                                else {
                                    PointF pointF8 = this.vTranslate;
                                    pointF8.x = ((float)(this.getWidth() / 2)) - this.scale * this.sRequestedCenter.x;
                                    PointF pointF9 = this.vTranslate;
                                    pointF9.y = ((float)(this.getHeight() / 2)) - this.scale * this.sRequestedCenter.y;
                                }
                            }
                            this.quickScaleLastDistance = f14;
                            this.fitToBounds(true);
                            this.refreshRequiredTiles(this.eagerLoadingEnabled);
                            this.handler.removeMessages(1);
                            this.invalidate();
                            return true;
                        }
                        if(!this.isZooming) {
                            float f23 = Math.abs(motionEvent0.getX() - this.vCenterStart.x);
                            float f24 = Math.abs(motionEvent0.getY() - this.vCenterStart.y);
                            float f25 = this.density * 5.0f;
                            int v1 = Float.compare(f23, f25);
                            if(v1 > 0 || f24 > f25 || this.isPanning) {
                                PointF pointF12 = this.vTranslate;
                                float f26 = this.vTranslateStart.x;
                                pointF12.x = motionEvent0.getX() - this.vCenterStart.x + f26;
                                PointF pointF13 = this.vTranslate;
                                float f27 = this.vTranslateStart.y;
                                pointF13.y = motionEvent0.getY() - this.vCenterStart.y + f27;
                                float f28 = this.vTranslate.x;
                                float f29 = this.vTranslate.y;
                                this.fitToBounds(true);
                                boolean z2 = f28 != this.vTranslate.x;
                                boolean z3 = f29 != this.vTranslate.y;
                                if((!z2 || f23 <= f24 || this.isPanning) && (!z3 || f24 <= f23 || this.isPanning) && (!z2 || !z3 || f29 == this.vTranslate.y && f24 > 3.0f * f25 || this.isPanning)) {
                                    this.isPanning = true;
                                }
                                else if(v1 > 0 || f24 > f25) {
                                    this.maxTouchCount = 0;
                                    this.handler.removeMessages(1);
                                    this.requestDisallowInterceptTouchEvent(false);
                                }
                                if(!this.panEnabled) {
                                    this.vTranslate.x = this.vTranslateStart.x;
                                    this.vTranslate.y = this.vTranslateStart.y;
                                    this.requestDisallowInterceptTouchEvent(false);
                                }
                                this.refreshRequiredTiles(this.eagerLoadingEnabled);
                                this.handler.removeMessages(1);
                                this.invalidate();
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            case 0: 
            case 5: 
            case 0x105: {
                this.anim = null;
                this.requestDisallowInterceptTouchEvent(true);
                this.maxTouchCount = Math.max(this.maxTouchCount, v);
                if(v >= 2) {
                    if(this.zoomEnabled) {
                        float f = this.distance(motionEvent0.getX(0), motionEvent0.getX(1), motionEvent0.getY(0), motionEvent0.getY(1));
                        this.scaleStart = this.scale;
                        this.vDistStart = f;
                        this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
                        PointF pointF0 = this.vCenterStart;
                        float f1 = motionEvent0.getX(0);
                        float f2 = motionEvent0.getX(1);
                        float f3 = motionEvent0.getY(0);
                        pointF0.set((f2 + f1) / 2.0f, (motionEvent0.getY(1) + f3) / 2.0f);
                    }
                    else {
                        this.maxTouchCount = 0;
                    }
                    this.handler.removeMessages(1);
                    return true;
                }
                if(!this.isQuickScaling) {
                    this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
                    this.vCenterStart.set(motionEvent0.getX(), motionEvent0.getY());
                    this.handler.sendEmptyMessageDelayed(1, 600L);
                }
                return true;
            }
            case 1: 
            case 6: 
            case 0x106: {
                this.handler.removeMessages(1);
                if(this.isQuickScaling) {
                    this.isQuickScaling = false;
                    if(!this.quickScaleMoved) {
                        this.doubleTapZoom(this.quickScaleSCenter, this.vCenterStart);
                    }
                }
                if(this.maxTouchCount > 0) {
                    boolean z1 = this.isZooming;
                    if(z1 || this.isPanning) {
                        if(z1 && v == 2) {
                            this.isPanning = true;
                            this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
                            if(motionEvent0.getActionIndex() == 1) {
                                this.vCenterStart.set(motionEvent0.getX(0), motionEvent0.getY(0));
                            }
                            else {
                                this.vCenterStart.set(motionEvent0.getX(1), motionEvent0.getY(1));
                            }
                        }
                        if(v < 3) {
                            this.isZooming = false;
                        }
                        if(v < 2) {
                            this.isPanning = false;
                            this.maxTouchCount = 0;
                        }
                        this.refreshRequiredTiles(true);
                        return true;
                    }
                }
                if(v == 1) {
                    this.isZooming = false;
                    this.isPanning = false;
                    this.maxTouchCount = 0;
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }

    private void preDraw() {
        if(this.getWidth() != 0 && this.getHeight() != 0 && this.sWidth > 0 && this.sHeight > 0) {
            if(this.sPendingCenter != null) {
                Float float0 = this.pendingScale;
                if(float0 != null) {
                    this.scale = (float)float0;
                    if(this.vTranslate == null) {
                        this.vTranslate = new PointF();
                    }
                    PointF pointF0 = this.vTranslate;
                    pointF0.x = ((float)(this.getWidth() / 2)) - this.scale * this.sPendingCenter.x;
                    PointF pointF1 = this.vTranslate;
                    pointF1.y = ((float)(this.getHeight() / 2)) - this.scale * this.sPendingCenter.y;
                    this.sPendingCenter = null;
                    this.pendingScale = null;
                    this.fitToBounds(true);
                    this.refreshRequiredTiles(true);
                }
            }
            this.fitToBounds(false);
        }
    }

    private int px(int v) {
        return (int)(this.density * ((float)v));
    }

    public void recycle() {
        this.reset(true);
        this.bitmapPaint = null;
        this.debugTextPaint = null;
        this.debugLinePaint = null;
        this.tileBgPaint = null;
    }

    private void refreshRequiredTiles(boolean z) {
        if(this.decoder != null && this.tileMap != null) {
            int v = Math.min(this.fullImageSampleSize, this.calculateInSampleSize(this.scale));
            for(Object object0: this.tileMap.entrySet()) {
                for(Object object1: ((List)((Map.Entry)object0).getValue())) {
                    Tile subsamplingScaleImageView$Tile0 = (Tile)object1;
                    if(Tile.access$4300(subsamplingScaleImageView$Tile0) < v || Tile.access$4300(subsamplingScaleImageView$Tile0) > v && Tile.access$4300(subsamplingScaleImageView$Tile0) != this.fullImageSampleSize) {
                        Tile.access$402(subsamplingScaleImageView$Tile0, false);
                        if(Tile.access$500(subsamplingScaleImageView$Tile0) != null) {
                            Tile.access$500(subsamplingScaleImageView$Tile0).recycle();
                            Tile.access$502(subsamplingScaleImageView$Tile0, null);
                        }
                    }
                    if(Tile.access$4300(subsamplingScaleImageView$Tile0) == v) {
                        if(this.tileVisible(subsamplingScaleImageView$Tile0)) {
                            Tile.access$402(subsamplingScaleImageView$Tile0, true);
                            if(Tile.access$4000(subsamplingScaleImageView$Tile0) || Tile.access$500(subsamplingScaleImageView$Tile0) != null || !z) {
                                continue;
                            }
                            this.execute(new TileLoadTask(this, this.decoder, subsamplingScaleImageView$Tile0));
                        }
                        else {
                            if(Tile.access$4300(subsamplingScaleImageView$Tile0) == this.fullImageSampleSize) {
                                continue;
                            }
                            Tile.access$402(subsamplingScaleImageView$Tile0, false);
                            if(Tile.access$500(subsamplingScaleImageView$Tile0) == null) {
                                continue;
                            }
                            Tile.access$500(subsamplingScaleImageView$Tile0).recycle();
                            Tile.access$502(subsamplingScaleImageView$Tile0, null);
                        }
                    }
                    else if(Tile.access$4300(subsamplingScaleImageView$Tile0) == this.fullImageSampleSize) {
                        Tile.access$402(subsamplingScaleImageView$Tile0, true);
                    }
                }
            }
        }
    }

    private void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 != null) {
            viewParent0.requestDisallowInterceptTouchEvent(z);
        }
    }

    private void reset(boolean z) {
        this.debug("reset newImage=" + z, new Object[0]);
        this.scale = 0.0f;
        this.scaleStart = 0.0f;
        this.vTranslate = null;
        this.vTranslateStart = null;
        this.vTranslateBefore = null;
        this.pendingScale = 0.0f;
        this.sPendingCenter = null;
        this.sRequestedCenter = null;
        this.isZooming = false;
        this.isPanning = false;
        this.isQuickScaling = false;
        this.maxTouchCount = 0;
        this.fullImageSampleSize = 0;
        this.vCenterStart = null;
        this.vDistStart = 0.0f;
        this.quickScaleLastDistance = 0.0f;
        this.quickScaleMoved = false;
        this.quickScaleSCenter = null;
        this.quickScaleVLastPoint = null;
        this.quickScaleVStart = null;
        this.anim = null;
        this.satTemp = null;
        this.matrix = null;
        this.sRect = null;
        if(z) {
            this.uri = null;
            this.decoderLock.writeLock().lock();
            ImageRegionDecoder imageRegionDecoder0 = this.decoder;
            if(imageRegionDecoder0 != null) {
                try {
                    imageRegionDecoder0.recycle();
                    this.decoder = null;
                }
                catch(Throwable throwable0) {
                    this.decoderLock.writeLock().unlock();
                    throw throwable0;
                }
            }
            this.decoderLock.writeLock().unlock();
            Bitmap bitmap0 = this.bitmap;
            if(bitmap0 != null && !this.bitmapIsCached) {
                bitmap0.recycle();
            }
            if(this.bitmap != null && this.bitmapIsCached) {
                OnImageEventListener subsamplingScaleImageView$OnImageEventListener0 = this.onImageEventListener;
                if(subsamplingScaleImageView$OnImageEventListener0 != null) {
                    subsamplingScaleImageView$OnImageEventListener0.onPreviewReleased();
                }
            }
            this.sWidth = 0;
            this.sHeight = 0;
            this.sOrientation = 0;
            this.sRegion = null;
            this.pRegion = null;
            this.readySent = false;
            this.imageLoadedSent = false;
            this.bitmap = null;
            this.bitmapIsPreview = false;
            this.bitmapIsCached = false;
        }
        Map map0 = this.tileMap;
        if(map0 != null) {
            for(Object object0: map0.entrySet()) {
                for(Object object1: ((List)((Map.Entry)object0).getValue())) {
                    Tile subsamplingScaleImageView$Tile0 = (Tile)object1;
                    Tile.access$402(subsamplingScaleImageView$Tile0, false);
                    if(Tile.access$500(subsamplingScaleImageView$Tile0) != null) {
                        Tile.access$500(subsamplingScaleImageView$Tile0).recycle();
                        Tile.access$502(subsamplingScaleImageView$Tile0, null);
                    }
                }
            }
            this.tileMap = null;
        }
        this.setGestureDetector(this.getContext());
    }

    public final void resetScaleAndCenter() {
        this.anim = null;
        this.pendingScale = this.limitedScale(0.0f);
        this.sPendingCenter = this.isReady() ? new PointF(((float)(this.sWidth() / 2)), ((float)(this.sHeight() / 2))) : new PointF(0.0f, 0.0f);
        this.invalidate();
    }

    private void restoreState(ImageViewState imageViewState0) {
        if(imageViewState0 != null && SubsamplingScaleImageView.VALID_ORIENTATIONS.contains(imageViewState0.getOrientation())) {
            this.orientation = imageViewState0.getOrientation();
            this.pendingScale = imageViewState0.getScale();
            this.sPendingCenter = imageViewState0.getCenter();
            this.invalidate();
        }
    }

    private int sHeight() {
        switch(this.getRequiredRotation()) {
            case 90: 
            case 270: {
                return this.sWidth;
            }
            default: {
                return this.sHeight;
            }
        }
    }

    private int sWidth() {
        switch(this.getRequiredRotation()) {
            case 90: 
            case 270: {
                return this.sHeight;
            }
            default: {
                return this.sWidth;
            }
        }
    }

    private void sendStateChanged(float f, PointF pointF0, int v) {
        OnStateChangedListener subsamplingScaleImageView$OnStateChangedListener0 = this.onStateChangedListener;
        if(subsamplingScaleImageView$OnStateChangedListener0 != null) {
            float f1 = this.scale;
            if(f1 != f) {
                subsamplingScaleImageView$OnStateChangedListener0.onScaleChanged(f1, v);
            }
        }
        if(this.onStateChangedListener != null && !this.vTranslate.equals(pointF0)) {
            this.onStateChangedListener.onCenterChanged(this.getCenter(), v);
        }
    }

    public final void setBitmapDecoderClass(Class class0) {
        if(class0 == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.bitmapDecoderFactory = new CompatDecoderFactory(class0);
    }

    public final void setBitmapDecoderFactory(DecoderFactory decoderFactory0) {
        if(decoderFactory0 == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.bitmapDecoderFactory = decoderFactory0;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setDoubleTapZoomDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.setDoubleTapZoomScale((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f / ((float)v));
    }

    public final void setDoubleTapZoomDuration(int v) {
        this.doubleTapZoomDuration = Math.max(0, v);
    }

    public final void setDoubleTapZoomScale(float f) {
        this.doubleTapZoomScale = f;
    }

    public final void setDoubleTapZoomStyle(int v) {
        if(!SubsamplingScaleImageView.VALID_ZOOM_STYLES.contains(v)) {
            throw new IllegalArgumentException("Invalid zoom style: " + v);
        }
        this.doubleTapZoomStyle = v;
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.eagerLoadingEnabled = z;
    }

    public void setExecutor(Executor executor0) {
        if(executor0 == null) {
            throw new NullPointerException("Executor must not be null");
        }
        this.executor = executor0;
    }

    private void setGestureDetector(Context context0) {
        this.detector = new GestureDetector(context0, new GestureDetector.SimpleOnGestureListener(context0) {
            final Context val$context;

            {
                SubsamplingScaleImageView.this = subsamplingScaleImageView0;
                this.val$context = context0;
                super();
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTap(MotionEvent motionEvent0) {
                if(SubsamplingScaleImageView.this.zoomEnabled && SubsamplingScaleImageView.this.readySent && SubsamplingScaleImageView.this.vTranslate != null) {
                    SubsamplingScaleImageView.this.setGestureDetector(this.val$context);
                    if(SubsamplingScaleImageView.this.quickScaleEnabled) {
                        PointF pointF0 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                        SubsamplingScaleImageView.this.vCenterStart = pointF0;
                        PointF pointF1 = new PointF(SubsamplingScaleImageView.this.vTranslate.x, SubsamplingScaleImageView.this.vTranslate.y);
                        SubsamplingScaleImageView.this.vTranslateStart = pointF1;
                        SubsamplingScaleImageView.this.scaleStart = SubsamplingScaleImageView.this.scale;
                        SubsamplingScaleImageView.this.isQuickScaling = true;
                        SubsamplingScaleImageView.this.isZooming = true;
                        SubsamplingScaleImageView.this.quickScaleLastDistance = -1.0f;
                        PointF pointF2 = SubsamplingScaleImageView.this.viewToSourceCoord(SubsamplingScaleImageView.this.vCenterStart);
                        SubsamplingScaleImageView.this.quickScaleSCenter = pointF2;
                        PointF pointF3 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                        SubsamplingScaleImageView.this.quickScaleVStart = pointF3;
                        PointF pointF4 = new PointF(SubsamplingScaleImageView.this.quickScaleSCenter.x, SubsamplingScaleImageView.this.quickScaleSCenter.y);
                        SubsamplingScaleImageView.this.quickScaleVLastPoint = pointF4;
                        SubsamplingScaleImageView.this.quickScaleMoved = false;
                        return false;
                    }
                    PointF pointF5 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                    PointF pointF6 = SubsamplingScaleImageView.this.viewToSourceCoord(pointF5);
                    PointF pointF7 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                    SubsamplingScaleImageView.this.doubleTapZoom(pointF6, pointF7);
                    return true;
                }
                return super.onDoubleTapEvent(motionEvent0);
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                if(SubsamplingScaleImageView.this.panEnabled && SubsamplingScaleImageView.this.readySent && SubsamplingScaleImageView.this.vTranslate != null && motionEvent0 != null && motionEvent1 != null && (Math.abs(motionEvent0.getX() - motionEvent1.getX()) > 50.0f || Math.abs(motionEvent0.getY() - motionEvent1.getY()) > 50.0f) && (Math.abs(f) > 500.0f || Math.abs(f1) > 500.0f) && !SubsamplingScaleImageView.this.isZooming) {
                    PointF pointF0 = new PointF(f * 0.25f + SubsamplingScaleImageView.this.vTranslate.x, f1 * 0.25f + SubsamplingScaleImageView.this.vTranslate.y);
                    PointF pointF1 = new PointF((((float)(SubsamplingScaleImageView.this.getWidth() / 2)) - pointF0.x) / SubsamplingScaleImageView.this.scale, (((float)(SubsamplingScaleImageView.this.getHeight() / 2)) - pointF0.y) / SubsamplingScaleImageView.this.scale);
                    AnimationBuilder.access$1300(AnimationBuilder.access$1200(new AnimationBuilder(SubsamplingScaleImageView.this, pointF1, null).withEasing(1), false), 3).start();
                    return true;
                }
                return super.onFling(motionEvent0, motionEvent1, f, f1);
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
                SubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
        this.singleDetector = new GestureDetector(context0, new GestureDetector.SimpleOnGestureListener() {
            {
                SubsamplingScaleImageView.this = subsamplingScaleImageView0;
                super();
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
                SubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
    }

    public final void setImage(ImageSource imageSource0) {
        this.setImage(imageSource0, null, null);
    }

    public final void setImage(ImageSource imageSource0, ImageSource imageSource1) {
        this.setImage(imageSource0, imageSource1, null);
    }

    public final void setImage(ImageSource imageSource0, ImageSource imageSource1, ImageViewState imageViewState0) {
        if(imageSource0 == null) {
            throw new NullPointerException("imageSource must not be null");
        }
        this.reset(true);
        if(imageViewState0 != null) {
            this.restoreState(imageViewState0);
        }
        if(imageSource1 != null) {
            if(imageSource0.getBitmap() != null) {
                throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
            }
            if(imageSource0.getSWidth() <= 0 || imageSource0.getSHeight() <= 0) {
                throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
            }
            this.sWidth = imageSource0.getSWidth();
            this.sHeight = imageSource0.getSHeight();
            this.pRegion = imageSource1.getSRegion();
            if(imageSource1.getBitmap() == null) {
                Uri uri0 = imageSource1.getUri() != null || imageSource1.getResource() == null ? imageSource1.getUri() : Uri.parse(("android.resource://" + this.getContext().getPackageName() + "/" + imageSource1.getResource()));
                this.execute(new BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, uri0, true));
            }
            else {
                this.bitmapIsCached = imageSource1.isCached();
                this.onPreviewLoaded(imageSource1.getBitmap());
            }
        }
        if(imageSource0.getBitmap() != null && imageSource0.getSRegion() != null) {
            this.onImageLoaded(Bitmap.createBitmap(imageSource0.getBitmap(), imageSource0.getSRegion().left, imageSource0.getSRegion().top, imageSource0.getSRegion().width(), imageSource0.getSRegion().height()), 0, false);
            return;
        }
        if(imageSource0.getBitmap() != null) {
            this.onImageLoaded(imageSource0.getBitmap(), 0, imageSource0.isCached());
            return;
        }
        this.sRegion = imageSource0.getSRegion();
        Uri uri1 = imageSource0.getUri();
        this.uri = uri1;
        if(uri1 == null && imageSource0.getResource() != null) {
            this.uri = Uri.parse(("android.resource://" + this.getContext().getPackageName() + "/" + imageSource0.getResource()));
        }
        if(!imageSource0.getTile() && this.sRegion == null) {
            this.execute(new BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, this.uri, false));
            return;
        }
        this.execute(new TilesInitTask(this, this.getContext(), this.regionDecoderFactory, this.uri));
    }

    public final void setImage(ImageSource imageSource0, ImageViewState imageViewState0) {
        this.setImage(imageSource0, null, imageViewState0);
    }

    private void setMatrixArray(float[] arr_f, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        arr_f[3] = f3;
        arr_f[4] = f4;
        arr_f[5] = f5;
        arr_f[6] = f6;
        arr_f[7] = f7;
    }

    public final void setMaxScale(float f) {
        this.maxScale = f;
    }

    public void setMaxTileSize(int v) {
        this.maxTileWidth = v;
        this.maxTileHeight = v;
    }

    public void setMaxTileSize(int v, int v1) {
        this.maxTileWidth = v;
        this.maxTileHeight = v1;
    }

    public final void setMaximumDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.setMinScale((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f / ((float)v));
    }

    public final void setMinScale(float f) {
        this.minScale = f;
    }

    public final void setMinimumDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.setMaxScale((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f / ((float)v));
    }

    public final void setMinimumScaleType(int v) {
        if(!SubsamplingScaleImageView.VALID_SCALE_TYPES.contains(v)) {
            throw new IllegalArgumentException("Invalid scale type: " + v);
        }
        this.minimumScaleType = v;
        if(this.isReady()) {
            this.fitToBounds(true);
            this.invalidate();
        }
    }

    public void setMinimumTileDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.minimumTileDpi = (int)Math.min((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f, v);
        if(this.isReady()) {
            this.reset(false);
            this.invalidate();
        }
    }

    public void setOnImageEventListener(OnImageEventListener subsamplingScaleImageView$OnImageEventListener0) {
        this.onImageEventListener = subsamplingScaleImageView$OnImageEventListener0;
    }

    @Override  // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.onLongClickListener = view$OnLongClickListener0;
    }

    public void setOnStateChangedListener(OnStateChangedListener subsamplingScaleImageView$OnStateChangedListener0) {
        this.onStateChangedListener = subsamplingScaleImageView$OnStateChangedListener0;
    }

    public final void setOrientation(int v) {
        if(!SubsamplingScaleImageView.VALID_ORIENTATIONS.contains(v)) {
            throw new IllegalArgumentException("Invalid orientation: " + v);
        }
        this.orientation = v;
        this.reset(false);
        this.invalidate();
        this.requestLayout();
    }

    public final void setPanEnabled(boolean z) {
        this.panEnabled = z;
        if(!z) {
            PointF pointF0 = this.vTranslate;
            if(pointF0 != null) {
                pointF0.x = ((float)(this.getWidth() / 2)) - this.scale * ((float)(this.sWidth() / 2));
                PointF pointF1 = this.vTranslate;
                pointF1.y = ((float)(this.getHeight() / 2)) - this.scale * ((float)(this.sHeight() / 2));
                if(this.isReady()) {
                    this.refreshRequiredTiles(true);
                    this.invalidate();
                }
            }
        }
    }

    public final void setPanLimit(int v) {
        if(!SubsamplingScaleImageView.VALID_PAN_LIMITS.contains(v)) {
            throw new IllegalArgumentException("Invalid pan limit: " + v);
        }
        this.panLimit = v;
        if(this.isReady()) {
            this.fitToBounds(true);
            this.invalidate();
        }
    }

    public static void setPreferredBitmapConfig(Bitmap.Config bitmap$Config0) {
        SubsamplingScaleImageView.preferredBitmapConfig = bitmap$Config0;
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.quickScaleEnabled = z;
    }

    public final void setRegionDecoderClass(Class class0) {
        if(class0 == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.regionDecoderFactory = new CompatDecoderFactory(class0);
    }

    public final void setRegionDecoderFactory(DecoderFactory decoderFactory0) {
        if(decoderFactory0 == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.regionDecoderFactory = decoderFactory0;
    }

    public final void setScaleAndCenter(float f, PointF pointF0) {
        this.anim = null;
        this.pendingScale = f;
        this.sPendingCenter = pointF0;
        this.sRequestedCenter = pointF0;
        this.invalidate();
    }

    public final void setTileBackgroundColor(int v) {
        if(Color.alpha(v) == 0) {
            this.tileBgPaint = null;
        }
        else {
            Paint paint0 = new Paint();
            this.tileBgPaint = paint0;
            paint0.setStyle(Paint.Style.FILL);
            this.tileBgPaint.setColor(v);
        }
        this.invalidate();
    }

    public final void setZoomEnabled(boolean z) {
        this.zoomEnabled = z;
    }

    public final PointF sourceToViewCoord(float f, float f1) {
        return this.sourceToViewCoord(f, f1, new PointF());
    }

    public final PointF sourceToViewCoord(float f, float f1, PointF pointF0) {
        if(this.vTranslate == null) {
            return null;
        }
        pointF0.set(this.sourceToViewX(f), this.sourceToViewY(f1));
        return pointF0;
    }

    public final PointF sourceToViewCoord(PointF pointF0) {
        return this.sourceToViewCoord(pointF0.x, pointF0.y, new PointF());
    }

    public final PointF sourceToViewCoord(PointF pointF0, PointF pointF1) {
        return this.sourceToViewCoord(pointF0.x, pointF0.y, pointF1);
    }

    private void sourceToViewRect(Rect rect0, Rect rect1) {
        rect1.set(((int)this.sourceToViewX(((float)rect0.left))), ((int)this.sourceToViewY(((float)rect0.top))), ((int)this.sourceToViewX(((float)rect0.right))), ((int)this.sourceToViewY(((float)rect0.bottom))));
    }

    private float sourceToViewX(float f) {
        return this.vTranslate == null ? NaNf : f * this.scale + this.vTranslate.x;
    }

    private float sourceToViewY(float f) {
        return this.vTranslate == null ? NaNf : f * this.scale + this.vTranslate.y;
    }

    private boolean tileVisible(Tile subsamplingScaleImageView$Tile0) {
        float f = this.viewToSourceX(0.0f);
        float f1 = this.viewToSourceX(((float)this.getWidth()));
        float f2 = this.viewToSourceY(0.0f);
        float f3 = this.viewToSourceY(((float)this.getHeight()));
        return f <= ((float)Tile.access$4100(subsamplingScaleImageView$Tile0).right) && ((float)Tile.access$4100(subsamplingScaleImageView$Tile0).left) <= f1 && f2 <= ((float)Tile.access$4100(subsamplingScaleImageView$Tile0).bottom) && ((float)Tile.access$4100(subsamplingScaleImageView$Tile0).top) <= f3;
    }

    private PointF vTranslateForSCenter(float f, float f1, float f2) {
        int v = this.getPaddingLeft();
        int v1 = this.getWidth();
        int v2 = this.getPaddingRight();
        int v3 = this.getPaddingLeft();
        int v4 = this.getPaddingTop();
        int v5 = this.getHeight();
        int v6 = this.getPaddingBottom();
        int v7 = this.getPaddingTop();
        if(this.satTemp == null) {
            this.satTemp = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f), null);
        }
        ScaleAndTranslate.access$4702(this.satTemp, f2);
        ScaleAndTranslate.access$4800(this.satTemp).set(((float)((v1 - v2 - v3) / 2 + v)) - f * f2, ((float)((v5 - v6 - v7) / 2 + v4)) - f1 * f2);
        this.fitToBounds(true, this.satTemp);
        return ScaleAndTranslate.access$4800(this.satTemp);
    }

    public void viewToFileRect(Rect rect0, Rect rect1) {
        if(this.vTranslate != null && this.readySent) {
            rect1.set(((int)this.viewToSourceX(((float)rect0.left))), ((int)this.viewToSourceY(((float)rect0.top))), ((int)this.viewToSourceX(((float)rect0.right))), ((int)this.viewToSourceY(((float)rect0.bottom))));
            this.fileSRect(rect1, rect1);
            rect1.set(Math.max(0, rect1.left), Math.max(0, rect1.top), Math.min(this.sWidth, rect1.right), Math.min(this.sHeight, rect1.bottom));
            Rect rect2 = this.sRegion;
            if(rect2 != null) {
                rect1.offset(rect2.left, rect2.top);
            }
        }
    }

    public final PointF viewToSourceCoord(float f, float f1) {
        return this.viewToSourceCoord(f, f1, new PointF());
    }

    public final PointF viewToSourceCoord(float f, float f1, PointF pointF0) {
        if(this.vTranslate == null) {
            return null;
        }
        pointF0.set(this.viewToSourceX(f), this.viewToSourceY(f1));
        return pointF0;
    }

    public final PointF viewToSourceCoord(PointF pointF0) {
        return this.viewToSourceCoord(pointF0.x, pointF0.y, new PointF());
    }

    public final PointF viewToSourceCoord(PointF pointF0, PointF pointF1) {
        return this.viewToSourceCoord(pointF0.x, pointF0.y, pointF1);
    }

    private float viewToSourceX(float f) {
        return this.vTranslate == null ? NaNf : (f - this.vTranslate.x) / this.scale;
    }

    private float viewToSourceY(float f) {
        return this.vTranslate == null ? NaNf : (f - this.vTranslate.y) / this.scale;
    }

    public void visibleFileRect(Rect rect0) {
        if(this.vTranslate != null && this.readySent) {
            rect0.set(0, 0, this.getWidth(), this.getHeight());
            this.viewToFileRect(rect0, rect0);
        }
    }
}

