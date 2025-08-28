package com.kakao.adfit.l;

import U7.p;
import android.content.Context;
import android.media.AudioAttributes.Builder;
import android.media.MediaPlayer.TrackInfo;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.DefaultImpls;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.ErrorType;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.Factory;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.State;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer;
import com.kakao.adfit.n.f;
import java.util.ArrayList;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements AdFitVideoAdPlayer {
    public static final class com.kakao.adfit.l.a.a {
        private com.kakao.adfit.l.a.a() {
            super();
        }

        public com.kakao.adfit.l.a.a(s s0) {
            this();
        }
    }

    public static final class b implements Factory {
        public b() {
            super();
        }

        @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer$Factory
        public AdFitVideoAdPlayer create(Context context0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "path");
            return new a(s, null);
        }
    }

    public abstract class c {
        public static final int[] a;

        static {
            int[] arr_v = new int[State.values().length];
            try {
                arr_v[State.PREPARED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.STARTED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.PAUSED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.COMPLETED.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.IDLE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.INITIALIZED.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.STOPPED.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.PREPARING.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.RELEASED.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.ERROR.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            c.a = arr_v;
        }
    }

    private final String a;
    private MediaPlayer b;
    private State c;
    private boolean d;
    private Surface e;
    private int f;
    private float g;
    private int h;
    private p i;
    private final ArrayList j;
    private p k;
    private p l;
    private p m;
    private final Handler n;
    public static final com.kakao.adfit.l.a.a o;

    static {
        a.o = new com.kakao.adfit.l.a.a(null);
    }

    private a(String s) {
        public static final class d extends Handler {
            public abstract class com.kakao.adfit.l.a.d.a {
                public static final int[] a;

                static {
                    int[] arr_v = new int[State.values().length];
                    try {
                        arr_v[State.PREPARED.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.STARTED.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.PAUSED.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.COMPLETED.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    com.kakao.adfit.l.a.d.a.a = arr_v;
                }
            }

            final a a;

            public d(a a0, Looper looper0) {
                this.a = a0;
                super(looper0);
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                ErrorType adFitVideoAdPlayer$ErrorType0 = null;
                A.checkNotNullParameter(message0, "msg");
                a a0 = this.a;
            alab1:
                switch(message0.what) {
                    case 1: {
                        p p4 = a0.getOnProgressChanged();
                        if(p4 == null) {
                            return;
                        }
                        switch(com.kakao.adfit.l.a.d.a.a[a0.getState().ordinal()]) {
                            case 1: 
                            case 2: 
                            case 3: {
                                p4.invoke(a0, a0.getPosition());
                                if(a0.isPlaying() && !this.hasMessages(1)) {
                                    this.sendEmptyMessageDelayed(1, 100L);
                                }
                                break alab1;
                            }
                            case 4: {
                                p4.invoke(a0, a0.getDuration());
                                return;
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    case 2: {
                        this.removeMessages(2);
                        p p3 = a0.getOnBufferingStateChanged();
                        if(p3 != null) {
                            p3.invoke(a0, Boolean.valueOf(a0.isBuffering()));
                            return;
                        }
                        break;
                    }
                    case 3: {
                        p p2 = a0.getOnErrorOccurred();
                        if(p2 != null) {
                            Object object0 = message0.obj;
                            if(object0 instanceof ErrorType) {
                                adFitVideoAdPlayer$ErrorType0 = (ErrorType)object0;
                            }
                            if(adFitVideoAdPlayer$ErrorType0 == null) {
                                return;
                            }
                            p2.invoke(a0, adFitVideoAdPlayer$ErrorType0);
                            return;
                        }
                        break;
                    }
                    case 4: {
                        if(a0.getState() == State.PREPARING) {
                            f.b("MediaPlayer Timeout");
                            try {
                                MediaPlayer mediaPlayer1 = a.a(a0);
                                if(mediaPlayer1 == null) {
                                    A.throwUninitializedPropertyAccessException("player");
                                    mediaPlayer1 = null;
                                }
                                try {
                                    mediaPlayer1.setSurface(null);
                                }
                                catch(Exception unused_ex) {
                                }
                                mediaPlayer1.release();
                            }
                            catch(Exception unused_ex) {
                            }
                            a.a(this.a, State.ERROR);
                            p p1 = a0.getOnErrorOccurred();
                            if(p1 != null) {
                                p1.invoke(a0, ErrorType.TIMEOUT_ERROR);
                                return;
                            }
                        }
                        break;
                    }
                    case 5: {
                        if(a0.getState() == State.STARTED && this.a.isBuffering()) {
                            f.b("MediaPlayer Buffering Timeout");
                            try {
                                MediaPlayer mediaPlayer0 = a.a(a0);
                                if(mediaPlayer0 == null) {
                                    A.throwUninitializedPropertyAccessException("player");
                                    mediaPlayer0 = null;
                                }
                                try {
                                    mediaPlayer0.setSurface(null);
                                }
                                catch(Exception unused_ex) {
                                }
                                mediaPlayer0.release();
                            }
                            catch(Exception unused_ex) {
                            }
                            a.a(this.a, State.ERROR);
                            p p0 = a0.getOnErrorOccurred();
                            if(p0 != null) {
                                p0.invoke(a0, ErrorType.TIMEOUT_ERROR);
                                return;
                            }
                        }
                        break;
                    }
                }
            }
        }

        super();
        this.a = s;
        this.c = State.IDLE;
        this.g = 1.0f;
        this.j = new ArrayList();
        this.n = new d(this, Looper.getMainLooper());
    }

    public a(String s, s s1) {
        this(s);
    }

    private final MediaPlayer a() {
        MediaPlayer mediaPlayer0 = new MediaPlayer();
        mediaPlayer0.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        mediaPlayer0.setOnPreparedListener(new com.kakao.adfit.l.b(this));
        mediaPlayer0.setOnCompletionListener(new com.kakao.adfit.l.c(this));
        mediaPlayer0.setOnErrorListener(new com.kakao.adfit.l.d(this));
        mediaPlayer0.setOnSeekCompleteListener(new e(this));
        mediaPlayer0.setOnInfoListener(new com.kakao.adfit.l.f(this));
        return mediaPlayer0;
    }

    public static final MediaPlayer a(a a0) {
        return a0.b;
    }

    private final void a(int v, int v1) {
        f.b(("MediaPlayer Runtime Error: state = " + this.getState() + ", error = " + v + '/' + v1));
    }

    private final void a(State adFitVideoAdPlayer$State0) {
        p p0 = this.getOnStateChanged();
        if(p0 == null) {
            return;
        }
        this.j.add(adFitVideoAdPlayer$State0);
        if(this.j.size() > 1) {
            return;
        }
        do {
            p0.invoke(this, adFitVideoAdPlayer$State0);
            if(!A.areEqual(this.getOnStateChanged(), p0)) {
                return;
            }
            this.j.remove(0);
            adFitVideoAdPlayer$State0 = (State)s0.firstOrNull(this.j);
        }
        while(adFitVideoAdPlayer$State0 != null);
    }

    private static final void a(a a0, MediaPlayer mediaPlayer0) {
        A.checkNotNullParameter(a0, "this$0");
        a0.c();
    }

    public static final void a(a a0, State adFitVideoAdPlayer$State0) {
        a0.b(adFitVideoAdPlayer$State0);
    }

    private final void a(String s) {
    }

    private final void a(String s, Exception exception0) {
        StringBuilder stringBuilder0 = B.e.y("Failed to call MediaPlayer#", s, ": state = ");
        stringBuilder0.append(this.getState());
        stringBuilder0.append(", ");
        stringBuilder0.append(exception0);
        f.b(stringBuilder0.toString());
    }

    private void a(boolean z) {
        if(this.d != z) {
            this.d = z;
            if(z) {
                if(!this.n.hasMessages(2)) {
                    this.n.sendEmptyMessageDelayed(2, 500L);
                }
                if(this.getState() == State.STARTED && !this.n.hasMessages(5)) {
                    this.n.sendEmptyMessageDelayed(5, 5000L);
                }
            }
            else {
                this.n.sendEmptyMessage(2);
                if(this.n.hasMessages(5)) {
                    this.n.removeMessages(5);
                }
            }
        }
    }

    private static final boolean a(a a0, MediaPlayer mediaPlayer0, int v, int v1) {
        A.checkNotNullParameter(a0, "this$0");
        a0.a(v, v1);
        State adFitVideoAdPlayer$State0 = a0.getState();
        if(adFitVideoAdPlayer$State0 != State.RELEASED) {
            State adFitVideoAdPlayer$State1 = State.ERROR;
            if(adFitVideoAdPlayer$State0 != adFitVideoAdPlayer$State1) {
                a0.b(adFitVideoAdPlayer$State1);
                a0.n.obtainMessage(3, ErrorType.UNKNOWN_ERROR);
            }
        }
        return true;
    }

    private final void b() {
        if(this.getState() != State.STARTED) {
            if(this.getState() == State.COMPLETED) {
                return;
            }
            return;
        }
        if(this.f < this.getDuration()) {
            this.f = this.getDuration();
            if(this.getOnProgressChanged() != null) {
                this.n.sendEmptyMessage(1);
            }
        }
        if(this.h == 1) {
            this.h = 0;
        }
        this.b(State.COMPLETED);
    }

    private void b(State adFitVideoAdPlayer$State0) {
        State adFitVideoAdPlayer$State1 = this.c;
        if(adFitVideoAdPlayer$State1 != adFitVideoAdPlayer$State0) {
            if(adFitVideoAdPlayer$State1 == State.PREPARING) {
                this.n.removeMessages(4);
            }
            this.c = adFitVideoAdPlayer$State0;
            this.a(adFitVideoAdPlayer$State0);
        }
    }

    private static final void b(a a0, MediaPlayer mediaPlayer0) {
        A.checkNotNullParameter(a0, "this$0");
        a0.b();
    }

    private static final boolean b(a a0, MediaPlayer mediaPlayer0, int v, int v1) {
        A.checkNotNullParameter(a0, "this$0");
        switch(v) {
            case 701: {
                if(a0.isPrepared()) {
                    a0.a(true);
                }
                return false;
            }
            case 702: {
                a0.a(false);
                return false;
            }
            default: {
                return false;
            }
        }
    }

    private final void c() {
        if(this.getState() != State.PREPARING) {
            if(this.isPrepared()) {
                return;
            }
            return;
        }
        this.b(State.PREPARED);
        MediaPlayer mediaPlayer0 = null;
        try {
            MediaPlayer mediaPlayer1 = this.b;
            if(mediaPlayer1 == null) {
                A.throwUninitializedPropertyAccessException("player");
                mediaPlayer1 = null;
            }
            mediaPlayer1.setVolume(this.getVolume(), this.getVolume());
        }
        catch(Exception exception0) {
            this.a("setVolume()", exception0);
        }
        int v = this.getDuration();
        if(500 <= this.f && this.f < v) {
            try {
                MediaPlayer mediaPlayer2 = this.b;
                if(mediaPlayer2 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                }
                else {
                    mediaPlayer0 = mediaPlayer2;
                }
                mediaPlayer0.seekTo(this.f);
                goto label_25;
            }
            catch(Exception exception1) {
            }
            this.a("seekTo()", exception1);
        }
    label_25:
        switch(this.h) {
            case 1: {
                this.play();
                break;
            }
            case 2: {
                this.stop();
            }
        }
        if(this.getOnProgressChanged() != null) {
            this.n.sendEmptyMessage(1);
        }
    }

    private static final void c(a a0, MediaPlayer mediaPlayer0) {
        A.checkNotNullParameter(a0, "this$0");
        if(a0.getOnProgressChanged() != null && a0.isPrepared()) {
            a0.n.sendEmptyMessage(1);
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public int getDuration() {
        if(this.isPrepared()) {
            try {
                MediaPlayer mediaPlayer0 = this.b;
                if(mediaPlayer0 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                    mediaPlayer0 = null;
                }
                return mediaPlayer0.getDuration();
            }
            catch(Exception exception0) {
            }
            this.a("getDuration()", exception0);
        }
        return 0;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public boolean getHasAudioTrack() {
        if(this.isPrepared()) {
            MediaPlayer mediaPlayer0 = this.b;
            if(mediaPlayer0 == null) {
                A.throwUninitializedPropertyAccessException("player");
                mediaPlayer0 = null;
            }
            MediaPlayer.TrackInfo[] arr_mediaPlayer$TrackInfo = mediaPlayer0.getTrackInfo();
            A.checkNotNullExpressionValue(arr_mediaPlayer$TrackInfo, "player.trackInfo");
            for(int v = 0; v < arr_mediaPlayer$TrackInfo.length; ++v) {
                if(arr_mediaPlayer$TrackInfo[v].getTrackType() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public p getOnBufferingStateChanged() {
        return this.k;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public p getOnErrorOccurred() {
        return this.m;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public p getOnProgressChanged() {
        return this.l;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public p getOnStateChanged() {
        return this.i;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public String getPath() {
        return this.a;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public int getPosition() {
        switch(c.a[this.getState().ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                try {
                    MediaPlayer mediaPlayer0 = this.b;
                    if(mediaPlayer0 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                        mediaPlayer0 = null;
                    }
                    return mediaPlayer0.getCurrentPosition();
                }
                catch(Exception exception0) {
                }
                this.a("getCurrentPosition()", exception0);
                return 0;
            }
            case 4: {
                return this.getDuration();
            }
            default: {
                return 0;
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public State getState() {
        return this.c;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public Surface getSurface() {
        return this.e;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public int getVideoHeight() {
        if(this.isPrepared()) {
            try {
                MediaPlayer mediaPlayer0 = this.b;
                if(mediaPlayer0 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                    mediaPlayer0 = null;
                }
                return mediaPlayer0.getVideoHeight();
            }
            catch(Exception exception0) {
            }
            this.a("getVideoHeight()", exception0);
        }
        return 0;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public int getVideoWidth() {
        if(this.isPrepared()) {
            try {
                MediaPlayer mediaPlayer0 = this.b;
                if(mediaPlayer0 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                    mediaPlayer0 = null;
                }
                return mediaPlayer0.getVideoWidth();
            }
            catch(Exception exception0) {
            }
            this.a("getVideoWidth()", exception0);
        }
        return 0;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public float getVolume() {
        return this.g;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public boolean isBuffering() {
        return this.d;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public boolean isPlaying() {
        return DefaultImpls.isPlaying(this);
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public boolean isPrepared() {
        return DefaultImpls.isPrepared(this);
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void pause() {
        MediaPlayer mediaPlayer0 = null;
        this.h = 0;
        switch(c.a[this.getState().ordinal()]) {
            case 2: 
            case 3: {
                try {
                    if(this.isPlaying()) {
                        MediaPlayer mediaPlayer1 = this.b;
                        if(mediaPlayer1 == null) {
                            A.throwUninitializedPropertyAccessException("player");
                            mediaPlayer1 = null;
                        }
                        if(mediaPlayer1.isPlaying()) {
                            this.f = Math.max(this.getPosition(), this.f);
                        }
                    }
                    goto label_14;
                }
                catch(Exception exception0) {
                }
                try {
                    this.a("isPlaying()", exception0);
                label_14:
                    MediaPlayer mediaPlayer2 = this.b;
                    if(mediaPlayer2 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                    }
                    else {
                        mediaPlayer0 = mediaPlayer2;
                    }
                    mediaPlayer0.pause();
                }
                catch(Exception exception1) {
                    this.a("pause()", exception1);
                    this.b(State.ERROR);
                    return;
                }
                this.b(State.PAUSED);
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void play() {
        this.h = 1;
        int v = c.a[this.getState().ordinal()];
        if(v != 9) {
            switch(v) {
                case 1: {
                    try {
                    label_5:
                        MediaPlayer mediaPlayer0 = this.b;
                        if(mediaPlayer0 == null) {
                            A.throwUninitializedPropertyAccessException("player");
                            mediaPlayer0 = null;
                        }
                        mediaPlayer0.start();
                    }
                    catch(Exception exception0) {
                        this.a("start()", exception0);
                        this.b(State.ERROR);
                        return;
                    }
                    this.b(State.STARTED);
                    if(this.getOnProgressChanged() != null) {
                        this.n.sendEmptyMessage(1);
                    }
                    if(this.isBuffering() && !this.n.hasMessages(5)) {
                        this.n.sendEmptyMessageDelayed(5, 5000L);
                        return;
                    }
                    break;
                }
                case 10: {
                    break;
                }
                default: {
                    if(v == 2 || v == 3 || v == 4) {
                        goto label_5;
                    }
                }
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void prepare() {
        if(this.h == 2) {
            this.h = 0;
        }
        MediaPlayer mediaPlayer0 = null;
        switch(c.a[this.getState().ordinal()]) {
            case 5: {
                this.b = this.a();
                try {
                    if(this.getPath().length() == 0) {
                        this.a("setDataSource()", new RuntimeException("\"path\" is empty."));
                        this.b(State.ERROR);
                        return;
                    }
                    MediaPlayer mediaPlayer3 = this.b;
                    if(mediaPlayer3 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                    }
                    else {
                        mediaPlayer0 = mediaPlayer3;
                    }
                    mediaPlayer0.setDataSource(this.getPath());
                }
                catch(Exception exception2) {
                    this.a("setDataSource()", exception2);
                    this.b(State.ERROR);
                    return;
                }
                this.a(false);
                this.b(State.INITIALIZED);
                this.prepare();
                break;
            }
            case 6: 
            case 7: {
                Surface surface0 = this.getSurface();
                if(surface0 != null && surface0.isValid()) {
                    try {
                        MediaPlayer mediaPlayer1 = this.b;
                        if(mediaPlayer1 == null) {
                            A.throwUninitializedPropertyAccessException("player");
                            mediaPlayer1 = null;
                        }
                        mediaPlayer1.setSurface(surface0);
                        goto label_17;
                    }
                    catch(Exception exception0) {
                    }
                    this.a("setSurface()", exception0);
                    this.b(State.ERROR);
                    return;
                }
                try {
                label_17:
                    MediaPlayer mediaPlayer2 = this.b;
                    if(mediaPlayer2 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                    }
                    else {
                        mediaPlayer0 = mediaPlayer2;
                    }
                    mediaPlayer0.prepareAsync();
                }
                catch(Exception exception1) {
                    this.a("prepareAsync()", exception1);
                    this.b(State.ERROR);
                    return;
                }
                this.b(State.PREPARING);
                if(!this.n.hasMessages(4)) {
                    this.n.sendEmptyMessageDelayed(4, 5000L);
                    return;
                }
                break;
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void release() {
        MediaPlayer mediaPlayer1;
        if(this.getState() != State.IDLE) {
            MediaPlayer mediaPlayer0 = this.b;
            if(mediaPlayer0 != null) {
                try {
                    mediaPlayer1 = null;
                    mediaPlayer0.setSurface(null);
                }
                catch(Exception unused_ex) {
                }
                try {
                    MediaPlayer mediaPlayer2 = this.b;
                    if(mediaPlayer2 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                    }
                    else {
                        mediaPlayer1 = mediaPlayer2;
                    }
                    mediaPlayer1.release();
                    goto label_14;
                }
                catch(Exception exception0) {
                }
                this.a("release()", exception0);
            }
        }
    label_14:
        this.b(State.RELEASED);
        this.a(false);
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void seekTo(int v) {
        State adFitVideoAdPlayer$State0 = this.getState();
        if(adFitVideoAdPlayer$State0 != State.PREPARED && adFitVideoAdPlayer$State0 != State.STARTED && adFitVideoAdPlayer$State0 != State.PAUSED) {
            return;
        }
        try {
            MediaPlayer mediaPlayer0 = this.b;
            if(mediaPlayer0 == null) {
                A.throwUninitializedPropertyAccessException("player");
                mediaPlayer0 = null;
            }
            mediaPlayer0.seekTo(v);
            return;
        }
        catch(Exception exception0) {
        }
        this.a("seekTo()", exception0);
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setOnBufferingStateChanged(p p0) {
        if(!A.areEqual(this.k, p0)) {
            this.k = p0;
            this.n.removeMessages(2);
            if(p0 != null) {
                this.n.sendEmptyMessage(2);
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setOnErrorOccurred(p p0) {
        this.m = p0;
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setOnProgressChanged(p p0) {
        if(!A.areEqual(this.l, p0)) {
            this.l = p0;
            this.n.removeMessages(1);
            if(p0 != null && this.isPrepared()) {
                this.n.sendEmptyMessage(1);
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setOnStateChanged(p p0) {
        if(!A.areEqual(this.i, p0)) {
            this.i = p0;
            this.j.clear();
            if(p0 != null) {
                this.a(this.getState());
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setSurface(Surface surface0) {
        if(!A.areEqual(this.e, surface0)) {
            this.e = surface0;
            MediaPlayer mediaPlayer0 = null;
            if(surface0 == null || !surface0.isValid()) {
                State adFitVideoAdPlayer$State1 = this.getState();
                if(adFitVideoAdPlayer$State1 != State.IDLE && adFitVideoAdPlayer$State1 != State.RELEASED) {
                    try {
                        MediaPlayer mediaPlayer2 = this.b;
                        if(mediaPlayer2 == null) {
                            A.throwUninitializedPropertyAccessException("player");
                            mediaPlayer2 = null;
                        }
                        mediaPlayer2.setSurface(null);
                        return;
                    }
                    catch(Exception exception1) {
                    }
                    this.a("setSurface()", exception1);
                }
            }
            else {
                State adFitVideoAdPlayer$State0 = this.getState();
                if(adFitVideoAdPlayer$State0 != State.IDLE && adFitVideoAdPlayer$State0 != State.RELEASED && adFitVideoAdPlayer$State0 != State.ERROR) {
                    try {
                        MediaPlayer mediaPlayer1 = this.b;
                        if(mediaPlayer1 == null) {
                            A.throwUninitializedPropertyAccessException("player");
                        }
                        else {
                            mediaPlayer0 = mediaPlayer1;
                        }
                        mediaPlayer0.setSurface(surface0);
                        return;
                    }
                    catch(Exception exception0) {
                    }
                    this.a("setSurface()", exception0);
                    this.b(State.ERROR);
                }
            }
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void setVolume(float f) {
        this.g = f;
        if(this.isPrepared()) {
            try {
                MediaPlayer mediaPlayer0 = this.b;
                if(mediaPlayer0 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                    mediaPlayer0 = null;
                }
                mediaPlayer0.setVolume(f, f);
                return;
            }
            catch(Exception exception0) {
            }
            this.a("setVolume()", exception0);
        }
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer
    public void stop() {
        MediaPlayer mediaPlayer0 = null;
        this.h = 2;
        int v = c.a[this.getState().ordinal()];
        if(v == 1 || v == 2 || (v == 3 || v == 4 || v == 7)) {
            try {
                if(this.isPlaying()) {
                    MediaPlayer mediaPlayer1 = this.b;
                    if(mediaPlayer1 == null) {
                        A.throwUninitializedPropertyAccessException("player");
                        mediaPlayer1 = null;
                    }
                    if(mediaPlayer1.isPlaying()) {
                        this.f = Math.max(this.getPosition(), this.f);
                    }
                }
                goto label_14;
            }
            catch(Exception exception0) {
            }
            try {
                this.a("isPlaying()", exception0);
            }
            catch(Exception exception1) {
                this.a("stop()", exception1);
                this.b(State.ERROR);
                return;
            }
            try {
            label_14:
                MediaPlayer mediaPlayer2 = this.b;
                if(mediaPlayer2 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                    mediaPlayer2 = null;
                }
                mediaPlayer2.setSurface(null);
            }
            catch(Exception unused_ex) {
            }
            try {
                MediaPlayer mediaPlayer3 = this.b;
                if(mediaPlayer3 == null) {
                    A.throwUninitializedPropertyAccessException("player");
                }
                else {
                    mediaPlayer0 = mediaPlayer3;
                }
                mediaPlayer0.stop();
            }
            catch(Exception exception1) {
                this.a("stop()", exception1);
                this.b(State.ERROR);
                return;
            }
            this.b(State.STOPPED);
            this.a(false);
        }
    }
}

