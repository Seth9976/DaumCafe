package com.airbnb.lottie;

import Ab.s;
import L5.t;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator.AnimatorPauseListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipInputStream;
import m.a;
import q2.e;
import w2.j;
import x2.c;

public final class i extends AppCompatImageView {
    public final h b;
    public final g c;
    public F d;
    public int e;
    public final C f;
    public String g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final HashSet l;
    public final HashSet m;
    public L n;
    public static final d o;

    static {
        i.o = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i(Context context0) {
        super(context0);
        this.b = new h(this);
        this.c = new g(this);
        this.e = 0;
        this.f = new C();
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = new HashSet();
        this.m = new HashSet();
        this.b(null, Q.lottieAnimationViewStyle);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new h(this);
        this.c = new g(this);
        this.e = 0;
        this.f = new C();
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = new HashSet();
        this.m = new HashSet();
        this.b(attributeSet0, Q.lottieAnimationViewStyle);
    }

    public i(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new h(this);
        this.c = new g(this);
        this.e = 0;
        this.f = new C();
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = new HashSet();
        this.m = new HashSet();
        this.b(attributeSet0, v);
    }

    public final void a() {
        L l0 = this.n;
        if(l0 != null) {
            l0.removeListener(this.b);
            this.n.removeFailureListener(this.c);
        }
    }

    public void addAnimatorListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.f.addAnimatorListener(animator$AnimatorListener0);
    }

    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animator$AnimatorPauseListener0) {
        this.f.addAnimatorPauseListener(animator$AnimatorPauseListener0);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
        this.f.addAnimatorUpdateListener(valueAnimator$AnimatorUpdateListener0);
    }

    public boolean addLottieOnCompositionLoadedListener(H h0) {
        if(this.getComposition() != null) {
            h0.a();
        }
        return this.m.add(h0);
    }

    public void addValueCallback(e e0, Object object0, c c0) {
        this.f.addValueCallback(e0, object0, c0);
    }

    public void addValueCallback(e e0, Object object0, x2.e e1) {
        com.airbnb.lottie.e e2 = new com.airbnb.lottie.e();  // 初始化器: Lx2/c;-><init>()V
        this.f.addValueCallback(e0, object0, e2);
    }

    public final void b(AttributeSet attributeSet0, int v) {
        boolean z = false;
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, S.LottieAnimationView, v, 0);
        this.k = typedArray0.getBoolean(S.LottieAnimationView_lottie_cacheComposition, true);
        boolean z1 = typedArray0.hasValue(S.LottieAnimationView_lottie_rawRes);
        boolean z2 = typedArray0.hasValue(S.LottieAnimationView_lottie_fileName);
        boolean z3 = typedArray0.hasValue(S.LottieAnimationView_lottie_url);
        if(z1 && z2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if(z1) {
            int v1 = typedArray0.getResourceId(S.LottieAnimationView_lottie_rawRes, 0);
            if(v1 != 0) {
                this.setAnimation(v1);
            }
        }
        else if(z2) {
            String s = typedArray0.getString(S.LottieAnimationView_lottie_fileName);
            if(s != null) {
                this.setAnimation(s);
            }
        }
        else if(z3) {
            String s1 = typedArray0.getString(S.LottieAnimationView_lottie_url);
            if(s1 != null) {
                this.setAnimationFromUrl(s1);
            }
        }
        this.setFallbackResource(typedArray0.getResourceId(S.LottieAnimationView_lottie_fallbackRes, 0));
        if(typedArray0.getBoolean(S.LottieAnimationView_lottie_autoPlay, false)) {
            this.j = true;
        }
        boolean z4 = typedArray0.getBoolean(S.LottieAnimationView_lottie_loop, false);
        C c0 = this.f;
        if(z4) {
            c0.setRepeatCount(-1);
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_repeatMode)) {
            this.setRepeatMode(typedArray0.getInt(S.LottieAnimationView_lottie_repeatMode, 1));
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_repeatCount)) {
            this.setRepeatCount(typedArray0.getInt(S.LottieAnimationView_lottie_repeatCount, -1));
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_speed)) {
            this.setSpeed(typedArray0.getFloat(S.LottieAnimationView_lottie_speed, 1.0f));
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_clipToCompositionBounds)) {
            this.setClipToCompositionBounds(typedArray0.getBoolean(S.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            this.setClipTextToBoundingBox(typedArray0.getBoolean(S.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_defaultFontFileExtension)) {
            this.setDefaultFontFileExtension(typedArray0.getString(S.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        this.setImageAssetsFolder(typedArray0.getString(S.LottieAnimationView_lottie_imageAssetsFolder));
        boolean z5 = typedArray0.hasValue(S.LottieAnimationView_lottie_progress);
        float f = typedArray0.getFloat(S.LottieAnimationView_lottie_progress, 0.0f);
        if(z5) {
            this.l.add(LottieAnimationView.UserActionTaken.SET_PROGRESS);
        }
        c0.setProgress(f);
        this.enableMergePathsForKitKatAndAbove(typedArray0.getBoolean(S.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_colorFilter)) {
            int v2 = typedArray0.getResourceId(S.LottieAnimationView_lottie_colorFilter, -1);
            U u0 = new U(a.getColorStateList(this.getContext(), v2).getDefaultColor());
            e e0 = new e(new String[]{"**"});
            c c1 = new c(u0);
            this.addValueCallback(e0, I.COLOR_FILTER, c1);
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_renderMode)) {
            RenderMode renderMode0 = RenderMode.AUTOMATIC;
            int v3 = typedArray0.getInt(S.LottieAnimationView_lottie_renderMode, renderMode0.ordinal());
            if(v3 >= RenderMode.values().length) {
                v3 = renderMode0.ordinal();
            }
            this.setRenderMode(RenderMode.values()[v3]);
        }
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_asyncUpdates)) {
            AsyncUpdates asyncUpdates0 = AsyncUpdates.AUTOMATIC;
            int v4 = typedArray0.getInt(S.LottieAnimationView_lottie_asyncUpdates, asyncUpdates0.ordinal());
            if(v4 >= RenderMode.values().length) {
                v4 = asyncUpdates0.ordinal();
            }
            this.setAsyncUpdates(AsyncUpdates.values()[v4]);
        }
        this.setIgnoreDisabledSystemAnimations(typedArray0.getBoolean(S.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if(typedArray0.hasValue(S.LottieAnimationView_lottie_useCompositionFrameRate)) {
            this.setUseCompositionFrameRate(typedArray0.getBoolean(S.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArray0.recycle();
        if(j.getAnimationScale(this.getContext()) != 0.0f) {
            z = true;
        }
        c0.setSystemAnimationsAreEnabled(Boolean.valueOf(z));
    }

    public void cancelAnimation() {
        this.j = false;
        this.l.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
        this.f.cancelAnimation();
    }

    public void clearValueCallback(e e0, Object object0) {
        this.f.addValueCallback(e0, object0, null);
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.f.disableExtraScaleModeInFitXY();
    }

    public void enableFeatureFlag(LottieFeatureFlag lottieFeatureFlag0, boolean z) {
        this.f.enableFeatureFlag(lottieFeatureFlag0, z);
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        this.f.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, z);
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.f.getAsyncUpdates();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f.getAsyncUpdatesEnabled();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f.getClipTextToBoundingBox();
    }

    public boolean getClipToCompositionBounds() {
        return this.f.getClipToCompositionBounds();
    }

    public com.airbnb.lottie.j getComposition() {
        return this.getDrawable() == this.f ? this.f.getComposition() : null;
    }

    public long getDuration() {
        com.airbnb.lottie.j j0 = this.getComposition();
        return j0 == null ? 0L : ((long)j0.getDuration());
    }

    public int getFrame() {
        return this.f.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.f.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.f.getMaxFrame();
    }

    public float getMinFrame() {
        return this.f.getMinFrame();
    }

    public P getPerformanceTracker() {
        return this.f.getPerformanceTracker();
    }

    public float getProgress() {
        return this.f.getProgress();
    }

    public RenderMode getRenderMode() {
        return this.f.getRenderMode();
    }

    public int getRepeatCount() {
        return this.f.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f.getRepeatMode();
    }

    public float getSpeed() {
        return this.f.getSpeed();
    }

    public boolean hasMasks() {
        return this.f.hasMasks();
    }

    public boolean hasMatte() {
        return this.f.hasMatte();
    }

    @Override  // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable0 = this.getDrawable();
        if(drawable0 instanceof C && ((C)drawable0).getRenderMode() == RenderMode.SOFTWARE) {
            this.f.invalidateSelf();
        }
    }

    @Override  // android.widget.ImageView
    public void invalidateDrawable(Drawable drawable0) {
        Drawable drawable1 = this.getDrawable();
        C c0 = this.f;
        if(drawable1 == c0) {
            super.invalidateDrawable(c0);
            return;
        }
        super.invalidateDrawable(drawable0);
    }

    public boolean isAnimating() {
        return this.f.isAnimating();
    }

    public boolean isFeatureFlagEnabled(LottieFeatureFlag lottieFeatureFlag0) {
        return this.f.isFeatureFlagEnabled(lottieFeatureFlag0);
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.f.isFeatureFlagEnabled(LottieFeatureFlag.MergePathsApi19);
    }

    @Deprecated
    public void loop(boolean z) {
        this.f.setRepeatCount((z ? -1 : 0));
    }

    @Override  // android.widget.ImageView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(!this.isInEditMode() && this.j) {
            this.f.playAnimation();
        }
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof LottieAnimationView.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((LottieAnimationView.SavedState)parcelable0).getSuperState());
        this.g = ((LottieAnimationView.SavedState)parcelable0).b;
        HashSet hashSet0 = this.l;
        LottieAnimationView.UserActionTaken lottieAnimationView$UserActionTaken0 = LottieAnimationView.UserActionTaken.SET_ANIMATION;
        if(!hashSet0.contains(lottieAnimationView$UserActionTaken0) && !TextUtils.isEmpty(this.g)) {
            this.setAnimation(this.g);
        }
        this.h = ((LottieAnimationView.SavedState)parcelable0).c;
        if(!hashSet0.contains(lottieAnimationView$UserActionTaken0)) {
            int v = this.h;
            if(v != 0) {
                this.setAnimation(v);
            }
        }
        if(!hashSet0.contains(LottieAnimationView.UserActionTaken.SET_PROGRESS)) {
            this.f.setProgress(((LottieAnimationView.SavedState)parcelable0).d);
        }
        if(!hashSet0.contains(LottieAnimationView.UserActionTaken.PLAY_OPTION) && ((LottieAnimationView.SavedState)parcelable0).e) {
            this.playAnimation();
        }
        if(!hashSet0.contains(LottieAnimationView.UserActionTaken.SET_IMAGE_ASSETS)) {
            this.setImageAssetsFolder(((LottieAnimationView.SavedState)parcelable0).f);
        }
        if(!hashSet0.contains(LottieAnimationView.UserActionTaken.SET_REPEAT_MODE)) {
            this.setRepeatMode(((LottieAnimationView.SavedState)parcelable0).g);
        }
        if(!hashSet0.contains(LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT)) {
            this.setRepeatCount(((LottieAnimationView.SavedState)parcelable0).h);
        }
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new LottieAnimationView.SavedState(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.b = this.g;
        parcelable0.c = this.h;
        parcelable0.d = this.f.getProgress();
        parcelable0.e = this.f.isVisible() ? this.f.c.isRunning() : this.f.g == LottieDrawable.OnVisibleAction.PLAY || this.f.g == LottieDrawable.OnVisibleAction.RESUME;
        parcelable0.f = this.f.getImageAssetsFolder();
        parcelable0.g = this.f.getRepeatMode();
        parcelable0.h = this.f.getRepeatCount();
        return parcelable0;
    }

    public void pauseAnimation() {
        this.j = false;
        this.f.pauseAnimation();
    }

    public void playAnimation() {
        this.l.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
        this.f.playAnimation();
    }

    public void removeAllAnimatorListeners() {
        this.f.removeAllAnimatorListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.m.clear();
    }

    public void removeAllUpdateListeners() {
        this.f.removeAllUpdateListeners();
    }

    public void removeAnimatorListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.f.removeAnimatorListener(animator$AnimatorListener0);
    }

    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animator$AnimatorPauseListener0) {
        this.f.removeAnimatorPauseListener(animator$AnimatorPauseListener0);
    }

    public boolean removeLottieOnCompositionLoadedListener(H h0) {
        return this.m.remove(h0);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
        this.f.removeAnimatorUpdateListener(valueAnimator$AnimatorUpdateListener0);
    }

    public List resolveKeyPath(e e0) {
        return this.f.resolveKeyPath(e0);
    }

    public void resumeAnimation() {
        this.l.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
        this.f.resumeAnimation();
    }

    public void reverseAnimationSpeed() {
        this.f.reverseAnimationSpeed();
    }

    public void setAnimation(int v) {
        L l0;
        this.h = v;
        this.g = null;
        if(this.isInEditMode()) {
            l0 = new L(new s(this, v, 1), true);
        }
        else {
            l0 = this.k ? r.fromRawRes(this.getContext(), v) : r.fromRawRes(this.getContext(), v, null);
        }
        this.setCompositionTask(l0);
    }

    public void setAnimation(InputStream inputStream0, String s) {
        this.setCompositionTask(r.fromJsonInputStream(inputStream0, s));
    }

    public void setAnimation(String s) {
        L l0;
        this.g = s;
        this.h = 0;
        if(this.isInEditMode()) {
            l0 = new L(new t(1, this, s), true);
        }
        else {
            l0 = this.k ? r.fromAsset(this.getContext(), s) : r.fromAsset(this.getContext(), s, null);
        }
        this.setCompositionTask(l0);
    }

    public void setAnimation(ZipInputStream zipInputStream0, String s) {
        this.setCompositionTask(r.fromZipStream(zipInputStream0, s));
    }

    @Deprecated
    public void setAnimationFromJson(String s) {
        this.setAnimationFromJson(s, null);
    }

    public void setAnimationFromJson(String s, String s1) {
        this.setAnimation(new ByteArrayInputStream(s.getBytes()), s1);
    }

    public void setAnimationFromUrl(String s) {
        this.setCompositionTask((this.k ? r.fromUrl(this.getContext(), s) : r.fromUrl(this.getContext(), s, null)));
    }

    public void setAnimationFromUrl(String s, String s1) {
        this.setCompositionTask(r.fromUrl(this.getContext(), s, s1));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f.setApplyingOpacityToLayersEnabled(z);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates0) {
        this.f.setAsyncUpdates(asyncUpdates0);
    }

    public void setCacheComposition(boolean z) {
        this.k = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.f.setClipTextToBoundingBox(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.f.setClipToCompositionBounds(z);
    }

    public void setComposition(com.airbnb.lottie.j j0) {
        if(com.airbnb.lottie.c.DBG) {
            Log.v("i", "Set Composition \n" + j0);
        }
        C c0 = this.f;
        c0.setCallback(this);
        this.i = true;
        boolean z = c0.setComposition(j0);
        if(this.j) {
            c0.playAnimation();
        }
        this.i = false;
        if(this.getDrawable() == c0 && !z) {
            return;
        }
        if(!z) {
            boolean z1 = this.isAnimating();
            this.setImageDrawable(null);
            this.setImageDrawable(c0);
            if(z1) {
                c0.resumeAnimation();
            }
        }
        this.onVisibilityChanged(this, this.getVisibility());
        this.requestLayout();
        Iterator iterator0 = this.m.iterator();
        if(!iterator0.hasNext()) {
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    private void setCompositionTask(L l0) {
        J j0 = l0.getResult();
        C c0 = this.f;
        if(j0 != null && c0 == this.getDrawable() && c0.getComposition() == j0.getValue()) {
            return;
        }
        this.l.add(LottieAnimationView.UserActionTaken.SET_ANIMATION);
        c0.clearComposition();
        this.a();
        this.n = l0.addListener(this.b).addFailureListener(this.c);
    }

    public void setDefaultFontFileExtension(String s) {
        this.f.setDefaultFontFileExtension(s);
    }

    public void setFailureListener(F f0) {
        this.d = f0;
    }

    public void setFallbackResource(int v) {
        this.e = v;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.a a0) {
        this.f.setFontAssetDelegate(a0);
    }

    public void setFontMap(Map map0) {
        this.f.setFontMap(map0);
    }

    public void setFrame(int v) {
        this.f.setFrame(v);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f.setIgnoreDisabledSystemAnimations(z);
    }

    public void setImageAssetDelegate(b b0) {
        this.f.setImageAssetDelegate(b0);
    }

    public void setImageAssetsFolder(String s) {
        this.f.setImagesAssetsFolder(s);
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageBitmap(Bitmap bitmap0) {
        this.h = 0;
        this.g = null;
        this.a();
        super.setImageBitmap(bitmap0);
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageDrawable(Drawable drawable0) {
        this.h = 0;
        this.g = null;
        this.a();
        super.setImageDrawable(drawable0);
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageResource(int v) {
        this.h = 0;
        this.g = null;
        this.a();
        super.setImageResource(v);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f.setMaintainOriginalImageBounds(z);
    }

    public void setMaxFrame(int v) {
        this.f.setMaxFrame(v);
    }

    public void setMaxFrame(String s) {
        this.f.setMaxFrame(s);
    }

    public void setMaxProgress(float f) {
        this.f.setMaxProgress(f);
    }

    public void setMinAndMaxFrame(int v, int v1) {
        this.f.setMinAndMaxFrame(v, v1);
    }

    public void setMinAndMaxFrame(String s) {
        this.f.setMinAndMaxFrame(s);
    }

    public void setMinAndMaxFrame(String s, String s1, boolean z) {
        this.f.setMinAndMaxFrame(s, s1, z);
    }

    public void setMinAndMaxProgress(float f, float f1) {
        this.f.setMinAndMaxProgress(f, f1);
    }

    public void setMinFrame(int v) {
        this.f.setMinFrame(v);
    }

    public void setMinFrame(String s) {
        this.f.setMinFrame(s);
    }

    public void setMinProgress(float f) {
        this.f.setMinProgress(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.f.setOutlineMasksAndMattes(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(float f) {
        this.l.add(LottieAnimationView.UserActionTaken.SET_PROGRESS);
        this.f.setProgress(f);
    }

    public void setRenderMode(RenderMode renderMode0) {
        this.f.setRenderMode(renderMode0);
    }

    public void setRepeatCount(int v) {
        this.l.add(LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT);
        this.f.setRepeatCount(v);
    }

    public void setRepeatMode(int v) {
        this.l.add(LottieAnimationView.UserActionTaken.SET_REPEAT_MODE);
        this.f.setRepeatMode(v);
    }

    public void setSafeMode(boolean z) {
        this.f.setSafeMode(z);
    }

    public void setSpeed(float f) {
        this.f.setSpeed(f);
    }

    public void setTextDelegate(V v0) {
        this.f.setTextDelegate(v0);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f.setUseCompositionFrameRate(z);
    }

    @Override  // android.view.View
    public void unscheduleDrawable(Drawable drawable0) {
        if(!this.i && (drawable0 == this.f && this.f.isAnimating())) {
            this.pauseAnimation();
        }
        else if(!this.i && drawable0 instanceof C && ((C)drawable0).isAnimating()) {
            ((C)drawable0).pauseAnimation();
        }
        super.unscheduleDrawable(drawable0);
    }

    public Bitmap updateBitmap(String s, Bitmap bitmap0) {
        return this.f.updateBitmap(s, bitmap0);
    }
}

