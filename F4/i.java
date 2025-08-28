package f4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j4.Y;
import j4.a;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import r3.D;
import r3.M;
import r3.T;
import r3.h0;
import r3.i0;
import r3.j0;
import r3.k;
import r3.l;
import r3.m;

public final class i extends FrameLayout {
    public final String A;
    public final Drawable B;
    public final Drawable C;
    public final float D;
    public static final int DEFAULT_FAST_FORWARD_MS = 15000;
    public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
    public static final int DEFAULT_REWIND_MS = 5000;
    public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
    public static final int DEFAULT_TIME_BAR_MIN_UPDATE_INTERVAL_MS = 200;
    public final float E;
    public final String F;
    public final String G;
    public T H;
    public l I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public long T;
    public long[] U;
    public boolean[] V;
    public long[] W;
    public boolean[] a0;
    public final f b;
    public long b0;
    public final CopyOnWriteArrayList c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;
    public final View i;
    public final ImageView j;
    public final ImageView k;
    public final View l;
    public final TextView m;
    public final TextView n;
    public final t o;
    public final StringBuilder p;
    public final Formatter q;
    public final h0 r;
    public final i0 s;
    public final e t;
    public final e u;
    public final Drawable v;
    public final Drawable w;
    public final Drawable x;
    public final String y;
    public final String z;

    static {
        D.registerModule("goog.exo.ui");
    }

    public i(Context context0) {
        this(context0, null);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public i(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, attributeSet0);
    }

    public i(Context context0, AttributeSet attributeSet0, int v, AttributeSet attributeSet1) {
        super(context0, attributeSet0, v);
        int v1 = o.exo_player_control_view;
        this.N = 5000;
        this.O = 15000;
        this.P = 5000;
        this.R = 0;
        this.Q = 200;
        this.T = 0x8000000000000001L;
        this.S = false;
        if(attributeSet1 != null) {
            TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet1, q.PlayerControlView, 0, 0);
            try {
                this.N = typedArray0.getInt(q.PlayerControlView_rewind_increment, this.N);
                this.O = typedArray0.getInt(q.PlayerControlView_fastforward_increment, this.O);
                this.P = typedArray0.getInt(q.PlayerControlView_show_timeout, this.P);
                v1 = typedArray0.getResourceId(q.PlayerControlView_controller_layout_id, v1);
                this.R = typedArray0.getInt(q.PlayerControlView_repeat_toggle_modes, this.R);
                this.S = typedArray0.getBoolean(q.PlayerControlView_show_shuffle_button, this.S);
                this.setTimeBarMinUpdateInterval(typedArray0.getInt(q.PlayerControlView_time_bar_min_update_interval, this.Q));
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
        }
        this.c = new CopyOnWriteArrayList();
        this.r = new h0();
        this.s = new i0();
        StringBuilder stringBuilder0 = new StringBuilder();
        this.p = stringBuilder0;
        this.q = new Formatter(stringBuilder0, Locale.getDefault());
        this.U = new long[0];
        this.V = new boolean[0];
        this.W = new long[0];
        this.a0 = new boolean[0];
        f f0 = new f(this);
        this.b = f0;
        this.I = new m();
        this.t = new e(this, 0);
        this.u = new e(this, 1);
        LayoutInflater.from(context0).inflate(v1, this);
        this.setDescendantFocusability(0x40000);
        t t0 = (t)this.findViewById(f4.m.exo_progress);
        View view0 = this.findViewById(f4.m.exo_progress_placeholder);
        if(t0 != null) {
            this.o = t0;
        }
        else if(view0 == null) {
            this.o = null;
        }
        else {
            c c0 = new c(context0, null, 0, attributeSet1);
            c0.setId(f4.m.exo_progress);
            c0.setLayoutParams(view0.getLayoutParams());
            ViewGroup viewGroup0 = (ViewGroup)view0.getParent();
            int v2 = viewGroup0.indexOfChild(view0);
            viewGroup0.removeView(view0);
            viewGroup0.addView(c0, v2);
            this.o = c0;
        }
        this.m = (TextView)this.findViewById(f4.m.exo_duration);
        this.n = (TextView)this.findViewById(f4.m.exo_position);
        t t1 = this.o;
        if(t1 != null) {
            ((c)t1).addListener(f0);
        }
        View view1 = this.findViewById(f4.m.exo_play);
        this.f = view1;
        if(view1 != null) {
            view1.setOnClickListener(f0);
        }
        View view2 = this.findViewById(f4.m.exo_pause);
        this.g = view2;
        if(view2 != null) {
            view2.setOnClickListener(f0);
        }
        View view3 = this.findViewById(f4.m.exo_prev);
        this.d = view3;
        if(view3 != null) {
            view3.setOnClickListener(f0);
        }
        View view4 = this.findViewById(f4.m.exo_next);
        this.e = view4;
        if(view4 != null) {
            view4.setOnClickListener(f0);
        }
        View view5 = this.findViewById(f4.m.exo_rew);
        this.i = view5;
        if(view5 != null) {
            view5.setOnClickListener(f0);
        }
        View view6 = this.findViewById(f4.m.exo_ffwd);
        this.h = view6;
        if(view6 != null) {
            view6.setOnClickListener(f0);
        }
        ImageView imageView0 = (ImageView)this.findViewById(f4.m.exo_repeat_toggle);
        this.j = imageView0;
        if(imageView0 != null) {
            imageView0.setOnClickListener(f0);
        }
        ImageView imageView1 = (ImageView)this.findViewById(f4.m.exo_shuffle);
        this.k = imageView1;
        if(imageView1 != null) {
            imageView1.setOnClickListener(f0);
        }
        this.l = this.findViewById(f4.m.exo_vr);
        this.setShowVrButton(false);
        Resources resources0 = context0.getResources();
        this.D = ((float)resources0.getInteger(n.exo_media_button_opacity_percentage_enabled)) / 100.0f;
        this.E = ((float)resources0.getInteger(n.exo_media_button_opacity_percentage_disabled)) / 100.0f;
        this.v = resources0.getDrawable(f4.l.exo_controls_repeat_off);
        this.w = resources0.getDrawable(f4.l.exo_controls_repeat_one);
        this.x = resources0.getDrawable(f4.l.exo_controls_repeat_all);
        this.B = resources0.getDrawable(f4.l.exo_controls_shuffle_on);
        this.C = resources0.getDrawable(f4.l.exo_controls_shuffle_off);
        this.y = resources0.getString(p.exo_controls_repeat_off_description);
        this.z = resources0.getString(p.exo_controls_repeat_one_description);
        this.A = resources0.getString(p.exo_controls_repeat_all_description);
        this.F = resources0.getString(p.exo_controls_shuffle_on_description);
        this.G = resources0.getString(p.exo_controls_shuffle_off_description);
    }

    public final void a() {
        e e0 = this.u;
        this.removeCallbacks(e0);
        if(this.P > 0) {
            long v = SystemClock.uptimeMillis();
            long v1 = (long)this.P;
            this.T = v + v1;
            if(this.J) {
                this.postDelayed(e0, v1);
            }
        }
        else {
            this.T = 0x8000000000000001L;
        }
    }

    public void addVisibilityListener(h h0) {
        this.c.add(h0);
    }

    public final void b(T t0) {
        j0 j00 = t0.getCurrentTimeline();
        if(!j00.isEmpty() && !t0.isPlayingAd()) {
            int v = t0.getCurrentWindowIndex();
            int v1 = ((r3.i)t0).getNextWindowIndex();
            if(v1 != -1) {
                this.d(t0, v1, 0x8000000000000001L);
                return;
            }
            if(j00.getWindow(v, this.s).isDynamic) {
                this.d(t0, v, 0x8000000000000001L);
            }
        }
    }

    public final void c(T t0) {
        j0 j00 = t0.getCurrentTimeline();
        if(!j00.isEmpty() && !t0.isPlayingAd()) {
            int v = t0.getCurrentWindowIndex();
            j00.getWindow(v, this.s);
            int v1 = ((r3.i)t0).getPreviousWindowIndex();
            if(v1 != -1 && (t0.getCurrentPosition() <= 3000L || this.s.isDynamic && !this.s.isSeekable)) {
                this.d(t0, v1, 0x8000000000000001L);
                return;
            }
            this.d(t0, v, 0L);
        }
    }

    public final boolean d(T t0, int v, long v1) {
        return ((m)this.I).dispatchSeekTo(t0, v, v1);
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        return this.dispatchMediaKeyEvent(keyEvent0) || super.dispatchKeyEvent(keyEvent0);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent0) {
        int v = keyEvent0.getKeyCode();
        T t0 = this.H;
        if(t0 != null) {
            switch(v) {
                case 85: 
                case 87: 
                case 88: 
                case 89: 
                case 90: 
                case 0x7E: 
                case 0x7F: {
                    if(keyEvent0.getAction() == 0) {
                        if(v == 90) {
                            if(((r3.i)t0).isCurrentWindowSeekable()) {
                                int v1 = this.O;
                                if(v1 > 0) {
                                    this.e(((r3.i)t0), ((long)v1));
                                    return true;
                                }
                            }
                        }
                        else if(v == 89) {
                            if(((r3.i)t0).isCurrentWindowSeekable()) {
                                int v2 = this.N;
                                if(v2 > 0) {
                                    this.e(((r3.i)t0), ((long)(-v2)));
                                    return true;
                                }
                            }
                        }
                        else if(keyEvent0.getRepeatCount() == 0) {
                            switch(v) {
                                case 85: {
                                    ((m)this.I).dispatchSetPlayWhenReady(t0, !t0.getPlayWhenReady());
                                    break;
                                }
                                case 87: {
                                    this.b(t0);
                                    return true;
                                }
                                case 88: {
                                    this.c(t0);
                                    return true;
                                }
                                case 0x7E: {
                                    ((m)this.I).dispatchSetPlayWhenReady(t0, true);
                                    return true;
                                }
                                case 0x7F: {
                                    ((m)this.I).dispatchSetPlayWhenReady(t0, false);
                                    return true;
                                }
                                default: {
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.removeCallbacks(this.u);
                return super.dispatchTouchEvent(motionEvent0);
            }
            case 1: {
                this.a();
                return super.dispatchTouchEvent(motionEvent0);
            }
            default: {
                return super.dispatchTouchEvent(motionEvent0);
            }
        }
    }

    public final void e(T t0, long v) {
        long v1 = t0.getCurrentPosition() + v;
        long v2 = t0.getDuration();
        if(v2 != 0x8000000000000001L) {
            v1 = Math.min(v1, v2);
        }
        this.d(t0, t0.getCurrentWindowIndex(), Math.max(v1, 0L));
    }

    public final void f(View view0, boolean z) {
        if(view0 == null) {
            return;
        }
        view0.setEnabled(z);
        view0.setAlpha((z ? this.D : this.E));
        view0.setVisibility(0);
    }

    // 去混淆评级： 低(20)
    public final boolean g() {
        return this.H != null && this.H.getPlaybackState() != 4 && this.H.getPlaybackState() != 1 && this.H.getPlayWhenReady();
    }

    public T getPlayer() {
        return this.H;
    }

    public int getRepeatToggleModes() {
        return this.R;
    }

    public boolean getShowShuffleButton() {
        return this.S;
    }

    public int getShowTimeoutMs() {
        return this.P;
    }

    public boolean getShowVrButton() {
        return this.l != null && this.l.getVisibility() == 0;
    }

    public final void h() {
        boolean z5;
        boolean z4;
        boolean z3;
        boolean z1;
        if(this.isVisible() && this.J) {
            T t0 = this.H;
            boolean z = false;
            if(t0 == null) {
            label_16:
                z5 = false;
                z1 = false;
                z3 = false;
                z4 = false;
            }
            else {
                j0 j00 = t0.getCurrentTimeline();
                if(!j00.isEmpty() && !t0.isPlayingAd()) {
                    j00.getWindow(t0.getCurrentWindowIndex(), this.s);
                    z1 = this.s.isSeekable;
                    boolean z2 = z1 || !this.s.isDynamic || ((r3.i)t0).hasPrevious();
                    z3 = z1 && this.N > 0;
                    z4 = z1 && this.O > 0;
                    if(this.s.isDynamic || ((r3.i)t0).hasNext()) {
                        z = true;
                    }
                    z5 = z;
                    z = z2;
                    goto label_20;
                }
                goto label_16;
            }
        label_20:
            this.f(this.d, z);
            this.f(this.i, z3);
            this.f(this.h, z4);
            this.f(this.e, z5);
            t t1 = this.o;
            if(t1 != null) {
                ((c)t1).setEnabled(z1);
            }
        }
    }

    public void hide() {
        if(this.isVisible()) {
            this.setVisibility(8);
            for(Object object0: this.c) {
                ((j)(((h)object0))).onVisibilityChange(this.getVisibility());
            }
            this.removeCallbacks(this.t);
            this.removeCallbacks(this.u);
            this.T = 0x8000000000000001L;
        }
    }

    public final void i() {
        int v2;
        if(this.isVisible() && this.J) {
            boolean z = this.g();
            View view0 = this.f;
            int v = 8;
            int v1 = 1;
            if(view0 == null) {
                v2 = 0;
            }
            else {
                v2 = !z || !view0.isFocused() ? 0 : 1;
                view0.setVisibility((z ? 8 : 0));
            }
            View view1 = this.g;
            if(view1 != null) {
                if(z || !view1.isFocused()) {
                    v1 = 0;
                }
                v2 |= v1;
                if(z) {
                    v = 0;
                }
                view1.setVisibility(v);
            }
            if(v2 != 0) {
                boolean z1 = this.g();
                if(!z1 && view0 != null) {
                    view0.requestFocus();
                    return;
                }
                if(z1 && view1 != null) {
                    view1.requestFocus();
                }
            }
        }
    }

    public boolean isVisible() {
        return this.getVisibility() == 0;
    }

    public final void j() {
        long v3;
        long v1;
        if(this.isVisible() && this.J) {
            T t0 = this.H;
            if(t0 == null) {
                v1 = 0L;
                v3 = 0L;
            }
            else {
                long v = this.b0;
                v1 = t0.getContentPosition() + v;
                long v2 = this.b0;
                v3 = t0.getContentBufferedPosition() + v2;
            }
            TextView textView0 = this.n;
            if(textView0 != null && !this.M) {
                textView0.setText(Y.getStringForTime(this.p, this.q, v1));
            }
            t t1 = this.o;
            if(t1 != null) {
                ((c)t1).setPosition(v1);
                ((c)t1).setBufferedPosition(v3);
            }
            e e0 = this.t;
            this.removeCallbacks(e0);
            int v4 = t0 == null ? 1 : t0.getPlaybackState();
            long v5 = 1000L;
            if(t0 != null && ((r3.i)t0).isPlaying()) {
                long v6 = Math.min((t1 == null ? 1000L : ((c)t1).getPreferredUpdateDelay()), 1000L - v1 % 1000L);
                float f = t0.getPlaybackParameters().speed;
                if(f > 0.0f) {
                    v5 = (long)(((float)v6) / f);
                }
                this.postDelayed(e0, Y.constrainValue(v5, this.Q, 1000L));
                return;
            }
            if(v4 != 1 && v4 != 4) {
                this.postDelayed(e0, 1000L);
            }
        }
    }

    public final void k() {
        if(this.isVisible() && this.J) {
            ImageView imageView0 = this.j;
            if(imageView0 != null) {
                if(this.R == 0) {
                    imageView0.setVisibility(8);
                    return;
                }
                T t0 = this.H;
                String s = this.y;
                Drawable drawable0 = this.v;
                if(t0 == null) {
                    this.f(imageView0, false);
                    imageView0.setImageDrawable(drawable0);
                    imageView0.setContentDescription(s);
                    return;
                }
                this.f(imageView0, true);
                int v = t0.getRepeatMode();
                switch(v) {
                    case 0: {
                        imageView0.setImageDrawable(drawable0);
                        imageView0.setContentDescription(s);
                        break;
                    }
                    case 1: {
                        imageView0.setImageDrawable(this.w);
                        imageView0.setContentDescription(this.z);
                        break;
                    }
                    default: {
                        if(v == 2) {
                            imageView0.setImageDrawable(this.x);
                            imageView0.setContentDescription(this.A);
                        }
                    }
                }
                imageView0.setVisibility(0);
            }
        }
    }

    public final void l() {
        if(this.isVisible() && this.J) {
            ImageView imageView0 = this.k;
            if(imageView0 != null) {
                T t0 = this.H;
                if(!this.S) {
                    imageView0.setVisibility(8);
                    return;
                }
                String s = this.G;
                Drawable drawable0 = this.C;
                if(t0 == null) {
                    this.f(imageView0, false);
                    imageView0.setImageDrawable(drawable0);
                    imageView0.setContentDescription(s);
                    return;
                }
                this.f(imageView0, true);
                if(t0.getShuffleModeEnabled()) {
                    drawable0 = this.B;
                }
                imageView0.setImageDrawable(drawable0);
                if(t0.getShuffleModeEnabled()) {
                    s = this.F;
                }
                imageView0.setContentDescription(s);
            }
        }
    }

    public final void m() {
        int v7;
        boolean z;
        T t0 = this.H;
        if(t0 == null) {
            return;
        }
        i0 i00 = this.s;
        if(this.K) {
            j0 j00 = t0.getCurrentTimeline();
            if(j00.getWindowCount() <= 100) {
                z = true;
                int v = j00.getWindowCount();
                int v1 = 0;
                while(true) {
                    if(v1 >= v) {
                        goto label_15;
                    }
                    if(j00.getWindow(v1, i00).durationUs == 0x8000000000000001L) {
                        break;
                    }
                    ++v1;
                }
            }
        }
        z = false;
    label_15:
        this.L = z;
        long v2 = 0L;
        this.b0 = 0L;
        j0 j01 = t0.getCurrentTimeline();
        if(j01.isEmpty()) {
            v7 = 0;
        }
        else {
            int v3 = t0.getCurrentWindowIndex();
            int v4 = this.L ? 0 : v3;
            int v5 = this.L ? j01.getWindowCount() - 1 : v3;
            long v6 = 0L;
            v7 = 0;
            while(v4 <= v5) {
                if(v4 == v3) {
                    this.b0 = k.usToMs(v6);
                }
                j01.getWindow(v4, i00);
                if(i00.durationUs == 0x8000000000000001L) {
                    a.checkState(!this.L);
                    break;
                }
                int v8 = i00.firstPeriodIndex;
                while(v8 <= i00.lastPeriodIndex) {
                    h0 h00 = this.r;
                    j01.getPeriod(v8, h00);
                    int v9 = h00.getAdGroupCount();
                    int v10 = 0;
                    while(v10 < v9) {
                        long v11 = h00.getAdGroupTimeUs(v10);
                        if(Long.compare(v11, 0x8000000000000000L) == 0) {
                            long v12 = h00.durationUs;
                            if(v12 != 0x8000000000000001L) {
                                v11 = v12;
                                goto label_44;
                            }
                        }
                        else {
                        label_44:
                            long v13 = h00.getPositionInWindowUs() + v11;
                            if(v13 >= 0L) {
                                long[] arr_v = this.U;
                                if(v7 == arr_v.length) {
                                    int v14 = arr_v.length == 0 ? 1 : arr_v.length * 2;
                                    this.U = Arrays.copyOf(arr_v, v14);
                                    this.V = Arrays.copyOf(this.V, v14);
                                }
                                long[] arr_v1 = this.U;
                                arr_v1[v7] = k.usToMs(v13 + v6);
                                this.V[v7] = h00.hasPlayedAdGroup(v10);
                                ++v7;
                            }
                        }
                        ++v10;
                    }
                    ++v8;
                }
                v6 += i00.durationUs;
                ++v4;
            }
            v2 = v6;
        }
        long v15 = k.usToMs(v2);
        TextView textView0 = this.m;
        if(textView0 != null) {
            textView0.setText(Y.getStringForTime(this.p, this.q, v15));
        }
        t t1 = this.o;
        if(t1 != null) {
            ((c)t1).setDuration(v15);
            int v16 = this.W.length;
            int v17 = v7 + v16;
            long[] arr_v2 = this.U;
            if(v17 > arr_v2.length) {
                this.U = Arrays.copyOf(arr_v2, v17);
                this.V = Arrays.copyOf(this.V, v17);
            }
            System.arraycopy(this.W, 0, this.U, v7, v16);
            System.arraycopy(this.a0, 0, this.V, v7, v16);
            ((c)t1).setAdGroupTimesMs(this.U, this.V, v17);
        }
        this.j();
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        long v = this.T;
        if(v != 0x8000000000000001L) {
            long v1 = v - SystemClock.uptimeMillis();
            if(v1 <= 0L) {
                this.hide();
            }
            else {
                this.postDelayed(this.u, v1);
            }
        }
        else if(this.isVisible()) {
            this.a();
        }
        this.i();
        this.h();
        this.k();
        this.l();
        this.m();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        this.removeCallbacks(this.t);
        this.removeCallbacks(this.u);
    }

    public void removeVisibilityListener(h h0) {
        this.c.remove(h0);
    }

    public void setControlDispatcher(l l0) {
        if(l0 == null) {
            l0 = new m();
        }
        this.I = l0;
    }

    public void setExtraAdGroupMarkers(long[] arr_v, boolean[] arr_z) {
        boolean z = false;
        if(arr_v == null) {
            this.W = new long[0];
            this.a0 = new boolean[0];
        }
        else {
            boolean[] arr_z1 = (boolean[])a.checkNotNull(arr_z);
            if(arr_v.length == arr_z1.length) {
                z = true;
            }
            a.checkArgument(z);
            this.W = arr_v;
            this.a0 = arr_z1;
        }
        this.m();
    }

    public void setFastForwardIncrementMs(int v) {
        this.O = v;
        this.h();
    }

    public void setPlaybackPreparer(M m0) {
    }

    public void setPlayer(T t0) {
        boolean z = false;
        a.checkState(Looper.myLooper() == Looper.getMainLooper());
        if(t0 == null || t0.getApplicationLooper() == Looper.getMainLooper()) {
            z = true;
        }
        a.checkArgument(z);
        T t1 = this.H;
        if(t1 == t0) {
            return;
        }
        f f0 = this.b;
        if(t1 != null) {
            t1.removeListener(f0);
        }
        this.H = t0;
        if(t0 != null) {
            t0.addListener(f0);
        }
        this.i();
        this.h();
        this.k();
        this.l();
        this.m();
    }

    public void setProgressUpdateListener(g g0) {
    }

    public void setRepeatToggleModes(int v) {
        this.R = v;
        T t0 = this.H;
        if(t0 != null) {
            int v1 = t0.getRepeatMode();
            if(v == 0 && v1 != 0) {
                ((m)this.I).dispatchSetRepeatMode(this.H, 0);
            }
            else if(v == 1 && v1 == 2) {
                ((m)this.I).dispatchSetRepeatMode(this.H, 1);
            }
            else if(v == 2 && v1 == 1) {
                ((m)this.I).dispatchSetRepeatMode(this.H, 2);
            }
        }
        this.k();
    }

    public void setRewindIncrementMs(int v) {
        this.N = v;
        this.h();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.K = z;
        this.m();
    }

    public void setShowShuffleButton(boolean z) {
        this.S = z;
        this.l();
    }

    public void setShowTimeoutMs(int v) {
        this.P = v;
        if(this.isVisible()) {
            this.a();
        }
    }

    public void setShowVrButton(boolean z) {
        View view0 = this.l;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    public void setTimeBarMinUpdateInterval(int v) {
        this.Q = Y.constrainValue(v, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener view$OnClickListener0) {
        View view0 = this.l;
        if(view0 != null) {
            view0.setOnClickListener(view$OnClickListener0);
        }
    }

    public void show() {
        if(!this.isVisible()) {
            this.setVisibility(0);
            for(Object object0: this.c) {
                ((j)(((h)object0))).onVisibilityChange(this.getVisibility());
            }
            this.i();
            this.h();
            this.k();
            this.l();
            this.m();
            boolean z = this.g();
            if(z) {
            label_18:
                if(z) {
                    View view1 = this.g;
                    if(view1 != null) {
                        view1.requestFocus();
                    }
                }
            }
            else {
                View view0 = this.f;
                if(view0 != null) {
                    view0.requestFocus();
                    this.a();
                    return;
                }
                goto label_18;
            }
        }
        this.a();
    }
}

