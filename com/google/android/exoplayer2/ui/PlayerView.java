package com.google.android.exoplayer2.ui;

import R3.c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import f4.h;
import f4.i;
import f4.j;
import f4.k;
import f4.l;
import f4.m;
import f4.o;
import f4.p;
import f4.q;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import r3.M;
import r3.Q;
import r3.S;
import r3.T;
import r3.f0;

public class PlayerView extends FrameLayout implements c {
    public boolean A;
    public static final int SHOW_BUFFERING_ALWAYS = 2;
    public static final int SHOW_BUFFERING_NEVER = 0;
    public static final int SHOW_BUFFERING_WHEN_PLAYING = 1;
    public final j b;
    public final AspectRatioFrameLayout c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final SubtitleView g;
    public final View h;
    public final TextView i;
    public final i j;
    public final FrameLayout k;
    public final FrameLayout l;
    public T m;
    public boolean n;
    public h o;
    public boolean p;
    public Drawable q;
    public int r;
    public boolean s;
    public boolean t;
    public CharSequence u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public PlayerView(Context context0) {
        this(context0, null);
    }

    public PlayerView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public PlayerView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        int v13;
        boolean z11;
        int v12;
        boolean z10;
        int v11;
        int v10;
        boolean z9;
        int v9;
        boolean z8;
        boolean z7;
        boolean z6;
        boolean z5;
        int v8;
        boolean z4;
        boolean z3;
        int v7;
        int v6;
        int v5;
        boolean z2;
        int v4;
        boolean z1;
        int v3;
        int v2;
        boolean z;
        j j0 = new j(this);
        this.b = j0;
        if(this.isInEditMode()) {
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            ImageView imageView0 = new ImageView(context0);
            if(Y.SDK_INT >= 23) {
                Resources resources0 = this.getResources();
                imageView0.setImageDrawable(resources0.getDrawable(l.exo_edit_mode_logo, null));
                imageView0.setBackgroundColor(resources0.getColor(k.exo_edit_mode_background_color, null));
            }
            else {
                Resources resources1 = this.getResources();
                imageView0.setImageDrawable(resources1.getDrawable(l.exo_edit_mode_logo));
                imageView0.setBackgroundColor(resources1.getColor(k.exo_edit_mode_background_color));
            }
            this.addView(imageView0);
            return;
        }
        int v1 = o.exo_player_view;
        this.t = true;
        if(attributeSet0 == null) {
            v9 = 5000;
            z7 = true;
            v8 = 0;
            z8 = true;
            v10 = 0;
            z6 = true;
            v13 = 1;
            z11 = false;
            v12 = 0;
            z10 = true;
            v11 = 0;
            z9 = true;
        }
        else {
            TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, q.PlayerView, 0, 0);
            try {
                z = typedArray0.hasValue(q.PlayerView_shutter_background_color);
                v2 = typedArray0.getColor(q.PlayerView_shutter_background_color, 0);
                v3 = typedArray0.getResourceId(q.PlayerView_player_layout_id, v1);
                z1 = typedArray0.getBoolean(q.PlayerView_use_artwork, true);
                v4 = typedArray0.getResourceId(q.PlayerView_default_artwork, 0);
                z2 = typedArray0.getBoolean(q.PlayerView_use_controller, true);
                v5 = typedArray0.getInt(q.PlayerView_surface_type, 1);
                v6 = typedArray0.getInt(q.PlayerView_resize_mode, 0);
                v7 = typedArray0.getInt(q.PlayerView_show_timeout, 5000);
                z3 = typedArray0.getBoolean(q.PlayerView_hide_on_touch, true);
                z4 = typedArray0.getBoolean(q.PlayerView_auto_show, true);
                v8 = typedArray0.getInteger(q.PlayerView_show_buffering, 0);
                this.s = typedArray0.getBoolean(q.PlayerView_keep_content_on_player_reset, this.s);
                z5 = typedArray0.getBoolean(q.PlayerView_hide_during_ads, true);
                this.t = typedArray0.getBoolean(q.PlayerView_use_sensor_rotation, this.t);
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
            z6 = z3;
            v1 = v3;
            z7 = z4;
            z8 = z5;
            v9 = v7;
            z9 = z2;
            v10 = v6;
            v11 = v4;
            z10 = z1;
            v12 = v2;
            z11 = z;
            v13 = v5;
        }
        LayoutInflater.from(context0).inflate(v1, this);
        this.setDescendantFocusability(0x40000);
        AspectRatioFrameLayout aspectRatioFrameLayout0 = (AspectRatioFrameLayout)this.findViewById(m.exo_content_frame);
        this.c = aspectRatioFrameLayout0;
        if(aspectRatioFrameLayout0 != null) {
            aspectRatioFrameLayout0.setResizeMode(v10);
        }
        View view0 = this.findViewById(m.exo_shutter);
        this.d = view0;
        if(view0 != null && z11) {
            view0.setBackgroundColor(v12);
        }
        if(aspectRatioFrameLayout0 == null || v13 == 0) {
            this.e = null;
        }
        else {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-1, -1);
            switch(v13) {
                case 2: {
                    this.e = new TextureView(context0);
                    break;
                }
                case 3: {
                    g4.i i0 = new g4.i(context0);
                    i0.setSingleTapListener(j0);
                    i0.setUseSensorRotation(this.t);
                    this.e = i0;
                    break;
                }
                case 4: {
                    this.e = new k4.i(context0);
                    break;
                }
                default: {
                    this.e = new SurfaceView(context0);
                }
            }
            this.e.setLayoutParams(viewGroup$LayoutParams0);
            aspectRatioFrameLayout0.addView(this.e, 0);
        }
        this.k = (FrameLayout)this.findViewById(m.exo_ad_overlay);
        this.l = (FrameLayout)this.findViewById(m.exo_overlay);
        ImageView imageView1 = (ImageView)this.findViewById(m.exo_artwork);
        this.f = imageView1;
        this.p = z10 && imageView1 != null;
        if(v11 != 0) {
            this.q = u0.h.getDrawable(this.getContext(), v11);
        }
        SubtitleView subtitleView0 = (SubtitleView)this.findViewById(m.exo_subtitles);
        this.g = subtitleView0;
        if(subtitleView0 != null) {
            subtitleView0.setUserDefaultStyle();
            subtitleView0.setUserDefaultTextSize();
        }
        View view1 = this.findViewById(m.exo_buffering);
        this.h = view1;
        if(view1 != null) {
            view1.setVisibility(8);
        }
        this.r = v8;
        TextView textView0 = (TextView)this.findViewById(m.exo_error_message);
        this.i = textView0;
        if(textView0 != null) {
            textView0.setVisibility(8);
        }
        i i1 = (i)this.findViewById(m.exo_controller);
        View view2 = this.findViewById(m.exo_controller_placeholder);
        if(i1 != null) {
            this.j = i1;
        }
        else if(view2 == null) {
            this.j = null;
        }
        else {
            i i2 = new i(context0, null, 0, attributeSet0);
            this.j = i2;
            i2.setId(m.exo_controller);
            i2.setLayoutParams(view2.getLayoutParams());
            ViewGroup viewGroup0 = (ViewGroup)view2.getParent();
            int v14 = viewGroup0.indexOfChild(view2);
            viewGroup0.removeView(view2);
            viewGroup0.addView(i2, v14);
        }
        this.v = this.j == null ? 0 : v9;
        this.y = z6;
        this.w = z7;
        this.x = z8;
        this.n = z9 && this.j != null;
        this.hideController();
        this.h();
        i i3 = this.j;
        if(i3 != null) {
            i3.addVisibilityListener(j0);
        }
    }

    public static void a(TextureView textureView0, int v) {
        Matrix matrix0 = new Matrix();
        float f = (float)textureView0.getWidth();
        float f1 = (float)textureView0.getHeight();
        if(f != 0.0f && f1 != 0.0f && v != 0) {
            matrix0.postRotate(((float)v), f / 2.0f, f1 / 2.0f);
            RectF rectF0 = new RectF(0.0f, 0.0f, f, f1);
            RectF rectF1 = new RectF();
            matrix0.mapRect(rectF1, rectF0);
            matrix0.postScale(f / rectF1.width(), f1 / rectF1.height(), f / 2.0f, f1 / 2.0f);
        }
        textureView0.setTransform(matrix0);
    }

    // 去混淆评级： 低(20)
    public final boolean b() {
        return this.m != null && this.m.isPlayingAd() && this.m.getPlayWhenReady();
    }

    public final void c(boolean z) {
        if(this.b() && this.x) {
            return;
        }
        if(this.k()) {
            i i0 = this.j;
            int v = 0;
            boolean z1 = i0.isVisible() && i0.getShowTimeoutMs() <= 0;
            boolean z2 = this.e();
            if((z || z1 || z2) && this.k()) {
                if(!z2) {
                    v = this.v;
                }
                i0.setShowTimeoutMs(v);
                i0.show();
            }
        }
    }

    public final boolean d(Drawable drawable0) {
        if(drawable0 != null) {
            int v = drawable0.getIntrinsicWidth();
            int v1 = drawable0.getIntrinsicHeight();
            if(v > 0 && v1 > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout0 = this.c;
                ImageView imageView0 = this.f;
                if(aspectRatioFrameLayout0 != null) {
                    aspectRatioFrameLayout0.setAspectRatio(((float)v) / ((float)v1));
                }
                imageView0.setImageDrawable(drawable0);
                imageView0.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        boolean z;
        if(this.m != null && this.m.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent0);
        }
        switch(keyEvent0.getKeyCode()) {
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 0x10C: 
            case 0x10D: 
            case 270: 
            case 0x10F: {
                z = true;
                break;
            }
            default: {
                z = false;
            }
        }
        if(z && this.k() && !this.j.isVisible()) {
            this.c(true);
            return true;
        }
        if(!this.dispatchMediaKeyEvent(keyEvent0) && !super.dispatchKeyEvent(keyEvent0)) {
            if(z && this.k()) {
                this.c(true);
                return false;
            }
            return false;
        }
        this.c(true);
        return true;
    }

    // 去混淆评级： 低(20)
    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent0) {
        return this.k() && this.j.dispatchMediaKeyEvent(keyEvent0);
    }

    public final boolean e() {
        T t0 = this.m;
        if(t0 == null) {
            return true;
        }
        int v = t0.getPlaybackState();
        return this.w && (v == 1 || v == 4 || !this.m.getPlayWhenReady());
    }

    public final boolean f() {
        if(this.k() && this.m != null) {
            i i0 = this.j;
            if(!i0.isVisible()) {
                this.c(true);
                return true;
            }
            if(this.y) {
                i0.hide();
            }
            return true;
        }
        return false;
    }

    public final void g() {
        int v = 0;
        View view0 = this.h;
        if(view0 != null) {
            if(this.m == null || this.m.getPlaybackState() != 2 || this.r != 2 && (this.r != 1 || !this.m.getPlayWhenReady())) {
                v = 8;
            }
            view0.setVisibility(v);
        }
    }

    @Override  // R3.c
    public View[] getAdOverlayViews() {
        ArrayList arrayList0 = new ArrayList();
        FrameLayout frameLayout0 = this.l;
        if(frameLayout0 != null) {
            arrayList0.add(frameLayout0);
        }
        i i0 = this.j;
        if(i0 != null) {
            arrayList0.add(i0);
        }
        return (View[])arrayList0.toArray(new View[0]);
    }

    @Override  // R3.c
    public ViewGroup getAdViewGroup() {
        return (ViewGroup)a.checkStateNotNull(this.k, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.w;
    }

    public boolean getControllerHideOnTouch() {
        return this.y;
    }

    public int getControllerShowTimeoutMs() {
        return this.v;
    }

    public Drawable getDefaultArtwork() {
        return this.q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.l;
    }

    public T getPlayer() {
        return this.m;
    }

    public int getResizeMode() {
        a.checkStateNotNull(this.c);
        return this.c.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.g;
    }

    public boolean getUseArtwork() {
        return this.p;
    }

    public boolean getUseController() {
        return this.n;
    }

    public View getVideoSurfaceView() {
        return this.e;
    }

    public final void h() {
        String s = null;
        i i0 = this.j;
        if(i0 != null && this.n) {
            if(i0.getVisibility() == 0) {
                if(this.y) {
                    s = this.getResources().getString(p.exo_controls_hide);
                }
                this.setContentDescription(s);
                return;
            }
            this.setContentDescription(this.getResources().getString(p.exo_controls_show));
            return;
        }
        this.setContentDescription(null);
    }

    public void hideController() {
        i i0 = this.j;
        if(i0 != null) {
            i0.hide();
        }
    }

    public final void i() {
        TextView textView0 = this.i;
        if(textView0 != null) {
            CharSequence charSequence0 = this.u;
            if(charSequence0 != null) {
                textView0.setText(charSequence0);
                textView0.setVisibility(0);
                return;
            }
            T t0 = this.m;
            if(t0 != null) {
                t0.getPlaybackError();
            }
            textView0.setVisibility(8);
        }
    }

    public boolean isControllerVisible() {
        return this.j != null && this.j.isVisible();
    }

    public final void j(boolean z) {
        int v5;
        byte[] arr_b;
        T t0 = this.m;
        View view0 = this.d;
        ImageView imageView0 = this.f;
        if(t0 != null && !t0.getCurrentTrackGroups().isEmpty()) {
            if(z && !this.s && view0 != null) {
                view0.setVisibility(0);
            }
            t t1 = t0.getCurrentTrackSelections();
            for(int v = 0; v < t1.length; ++v) {
                if(t0.getRendererType(v) == 2 && t1.get(v) != null) {
                    if(imageView0 != null) {
                        imageView0.setImageResource(0x106000D);
                        imageView0.setVisibility(4);
                    }
                    return;
                }
            }
            if(view0 != null) {
                view0.setVisibility(0);
            }
            if(this.p) {
                a.checkStateNotNull(imageView0);
                int v1 = 0;
                while(v1 < t1.length) {
                    s s0 = t1.get(v1);
                    if(s0 != null) {
                        int v2 = 0;
                        while(v2 < s0.length()) {
                            Metadata metadata0 = s0.getFormat(v2).metadata;
                            if(metadata0 != null) {
                                int v3 = 0;
                                boolean z1 = false;
                                int v4 = -1;
                                while(v3 < metadata0.length()) {
                                    Entry metadata$Entry0 = metadata0.get(v3);
                                    if(metadata$Entry0 instanceof ApicFrame) {
                                        arr_b = ((ApicFrame)metadata$Entry0).pictureData;
                                        v5 = ((ApicFrame)metadata$Entry0).pictureType;
                                        goto label_40;
                                    }
                                    else if(metadata$Entry0 instanceof PictureFrame) {
                                        arr_b = ((PictureFrame)metadata$Entry0).pictureData;
                                        v5 = ((PictureFrame)metadata$Entry0).pictureType;
                                    label_40:
                                        if(v4 == -1 || v5 == 3) {
                                            Bitmap bitmap0 = BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length);
                                            z1 = this.d(new BitmapDrawable(this.getResources(), bitmap0));
                                            if(v5 == 3) {
                                                break;
                                            }
                                            else {
                                                v4 = v5;
                                            }
                                        }
                                    }
                                    ++v3;
                                }
                                if(z1) {
                                    return;
                                }
                            }
                            ++v2;
                        }
                    }
                    ++v1;
                }
                if(this.d(this.q)) {
                    return;
                }
            }
            if(imageView0 != null) {
                imageView0.setImageResource(0x106000D);
                imageView0.setVisibility(4);
            }
            return;
        }
        if(!this.s) {
            if(imageView0 != null) {
                imageView0.setImageResource(0x106000D);
                imageView0.setVisibility(4);
            }
            if(view0 != null) {
                view0.setVisibility(0);
            }
        }
    }

    public final boolean k() {
        if(this.n) {
            a.checkStateNotNull(this.j);
            return true;
        }
        return false;
    }

    public void onPause() {
        View view0 = this.e;
        if(view0 instanceof g4.i) {
            ((g4.i)view0).onPause();
        }
    }

    public void onResume() {
        View view0 = this.e;
        if(view0 instanceof g4.i) {
            ((g4.i)view0).onResume();
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.k() && this.m != null) {
            switch(motionEvent0.getAction()) {
                case 0: {
                    this.A = true;
                    return true;
                }
                case 1: {
                    if(this.A) {
                        this.A = false;
                        this.performClick();
                        return true;
                    }
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    @Override  // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent0) {
        if(this.k() && this.m != null) {
            this.c(true);
            return true;
        }
        return false;
    }

    @Override  // android.view.View
    public boolean performClick() {
        super.performClick();
        return this.f();
    }

    public void setAspectRatioListener(f4.a a0) {
        a.checkStateNotNull(this.c);
        this.c.setAspectRatioListener(a0);
    }

    public void setControlDispatcher(r3.l l0) {
        a.checkStateNotNull(this.j);
        this.j.setControlDispatcher(l0);
    }

    public void setControllerAutoShow(boolean z) {
        this.w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        a.checkStateNotNull(this.j);
        this.y = z;
        this.h();
    }

    public void setControllerShowTimeoutMs(int v) {
        a.checkStateNotNull(this.j);
        this.v = v;
        if(this.j.isVisible()) {
            this.showController();
        }
    }

    public void setControllerVisibilityListener(h h0) {
        i i0 = this.j;
        a.checkStateNotNull(i0);
        h h1 = this.o;
        if(h1 == h0) {
            return;
        }
        if(h1 != null) {
            i0.removeVisibilityListener(h1);
        }
        this.o = h0;
        if(h0 != null) {
            i0.addVisibilityListener(h0);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence0) {
        a.checkState(this.i != null);
        this.u = charSequence0;
        this.i();
    }

    @Deprecated
    public void setDefaultArtwork(Bitmap bitmap0) {
        this.setDefaultArtwork((bitmap0 == null ? null : new BitmapDrawable(this.getResources(), bitmap0)));
    }

    public void setDefaultArtwork(Drawable drawable0) {
        if(this.q != drawable0) {
            this.q = drawable0;
            this.j(false);
        }
    }

    public void setErrorMessageProvider(j4.k k0) {
        if(k0 != null) {
            this.i();
        }
    }

    public void setExtraAdGroupMarkers(long[] arr_v, boolean[] arr_z) {
        a.checkStateNotNull(this.j);
        this.j.setExtraAdGroupMarkers(arr_v, arr_z);
    }

    public void setFastForwardIncrementMs(int v) {
        a.checkStateNotNull(this.j);
        this.j.setFastForwardIncrementMs(v);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if(this.s != z) {
            this.s = z;
            this.j(false);
        }
    }

    public void setPlaybackPreparer(M m0) {
        a.checkStateNotNull(this.j);
        this.j.setPlaybackPreparer(m0);
    }

    public void setPlayer(T t0) {
        a.checkState(Looper.myLooper() == Looper.getMainLooper());
        a.checkArgument(t0 == null || t0.getApplicationLooper() == Looper.getMainLooper());
        T t1 = this.m;
        if(t1 == t0) {
            return;
        }
        View view0 = this.e;
        j j0 = this.b;
        if(t1 != null) {
            t1.removeListener(j0);
            S s0 = t1.getVideoComponent();
            if(s0 != null) {
                ((f0)s0).removeVideoListener(j0);
                if(view0 instanceof TextureView) {
                    ((f0)s0).clearVideoTextureView(((TextureView)view0));
                }
                else if(view0 instanceof g4.i) {
                    ((g4.i)view0).setVideoComponent(null);
                }
                else if(view0 instanceof k4.i) {
                    ((f0)s0).setVideoDecoderOutputBufferRenderer(null);
                }
                else if(view0 instanceof SurfaceView) {
                    ((f0)s0).clearVideoSurfaceView(((SurfaceView)view0));
                }
            }
            Q q0 = t1.getTextComponent();
            if(q0 != null) {
                ((f0)q0).removeTextOutput(j0);
            }
        }
        this.m = t0;
        if(this.k()) {
            this.j.setPlayer(t0);
        }
        SubtitleView subtitleView0 = this.g;
        if(subtitleView0 != null) {
            subtitleView0.setCues(null);
        }
        this.g();
        this.i();
        this.j(true);
        if(t0 != null) {
            S s1 = t0.getVideoComponent();
            if(s1 != null) {
                if(view0 instanceof TextureView) {
                    ((f0)s1).setVideoTextureView(((TextureView)view0));
                }
                else if(view0 instanceof g4.i) {
                    ((g4.i)view0).setVideoComponent(s1);
                }
                else if(view0 instanceof k4.i) {
                    ((f0)s1).setVideoDecoderOutputBufferRenderer(((k4.i)view0).getVideoDecoderOutputBufferRenderer());
                }
                else if(view0 instanceof SurfaceView) {
                    ((f0)s1).setVideoSurfaceView(((SurfaceView)view0));
                }
                ((f0)s1).addVideoListener(j0);
            }
            Q q1 = t0.getTextComponent();
            if(q1 != null) {
                ((f0)q1).addTextOutput(j0);
            }
            t0.addListener(j0);
            this.c(false);
            return;
        }
        this.hideController();
    }

    public void setRepeatToggleModes(int v) {
        a.checkStateNotNull(this.j);
        this.j.setRepeatToggleModes(v);
    }

    public void setResizeMode(int v) {
        a.checkStateNotNull(this.c);
        this.c.setResizeMode(v);
    }

    public void setRewindIncrementMs(int v) {
        a.checkStateNotNull(this.j);
        this.j.setRewindIncrementMs(v);
    }

    public void setShowBuffering(int v) {
        if(this.r != v) {
            this.r = v;
            this.g();
        }
    }

    @Deprecated
    public void setShowBuffering(boolean z) {
        this.setShowBuffering(((int)z));
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        a.checkStateNotNull(this.j);
        this.j.setShowMultiWindowTimeBar(z);
    }

    public void setShowShuffleButton(boolean z) {
        a.checkStateNotNull(this.j);
        this.j.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int v) {
        View view0 = this.d;
        if(view0 != null) {
            view0.setBackgroundColor(v);
        }
    }

    public void setUseArtwork(boolean z) {
        a.checkState(!z || this.f != null);
        if(this.p != z) {
            this.p = z;
            this.j(false);
        }
    }

    public void setUseController(boolean z) {
        i i0 = this.j;
        a.checkState(!z || i0 != null);
        if(this.n == z) {
            return;
        }
        this.n = z;
        if(this.k()) {
            i0.setPlayer(this.m);
        }
        else if(i0 != null) {
            i0.hide();
            i0.setPlayer(null);
        }
        this.h();
    }

    public void setUseSensorRotation(boolean z) {
        if(this.t != z) {
            this.t = z;
            View view0 = this.e;
            if(view0 instanceof g4.i) {
                ((g4.i)view0).setUseSensorRotation(z);
            }
        }
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        View view0 = this.e;
        if(view0 instanceof SurfaceView) {
            view0.setVisibility(v);
        }
    }

    public void showController() {
        boolean z = this.e();
        if(this.k()) {
            this.j.setShowTimeoutMs((z ? 0 : this.v));
            this.j.show();
        }
    }

    public static void switchTargetView(T t0, PlayerView playerView0, PlayerView playerView1) {
        if(playerView0 == playerView1) {
            return;
        }
        if(playerView1 != null) {
            playerView1.setPlayer(t0);
        }
        if(playerView0 != null) {
            playerView0.setPlayer(null);
        }
    }
}

