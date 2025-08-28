package r3;

import android.content.Context;
import android.media.AudioFocusRequest.Builder;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import j4.Y;
import j4.a;
import j4.v;

public final class f {
    public static final int PLAYER_COMMAND_DO_NOT_PLAY = -1;
    public static final int PLAYER_COMMAND_PLAY_WHEN_READY = 1;
    public static final int PLAYER_COMMAND_WAIT_FOR_CALLBACK;
    public final AudioManager a;
    public final d b;
    public e c;
    public t3.f d;
    public int e;
    public int f;
    public float g;
    public AudioFocusRequest h;

    public f(Context context0, Handler handler0, e e0) {
        super();
        this.g = 1.0f;
        this.a = (AudioManager)context0.getApplicationContext().getSystemService("audio");
        this.c = e0;
        this.b = new d(this, handler0);
        this.e = 0;
    }

    public final void a() {
        if(this.e == 0) {
            return;
        }
        AudioManager audioManager0 = this.a;
        if(Y.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest0 = this.h;
            if(audioFocusRequest0 != null) {
                audioManager0.abandonAudioFocusRequest(audioFocusRequest0);
            }
        }
        else {
            audioManager0.abandonAudioFocus(this.b);
        }
        this.b(0);
    }

    public final void b(int v) {
        if(this.e == v) {
            return;
        }
        this.e = v;
        float f = v == 3 ? 0.2f : 1.0f;
        if(this.g == f) {
            return;
        }
        this.g = f;
        e e0 = this.c;
        if(e0 != null) {
            ((d0)e0).setVolumeMultiplier(f);
        }
    }

    public float getVolumeMultiplier() {
        return this.g;
    }

    public void release() {
        this.c = null;
        this.a();
    }

    public void setAudioAttributes(t3.f f0) {
        int v;
        if(!Y.areEqual(this.d, f0)) {
            this.d = f0;
            boolean z = false;
            if(f0 == null) {
                v = 0;
            }
            else {
                v = 3;
                switch(f0.usage) {
                    case 0: {
                        v.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        v = 1;
                        break;
                    }
                    case 3: {
                        v = 0;
                        break;
                    }
                    case 2: 
                    case 4: {
                        v = 2;
                        break;
                    }
                    case 11: {
                        if(f0.contentType == 1) {
                            v = 2;
                        }
                        break;
                    }
                    case 5: 
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: 
                    case 10: 
                    case 12: 
                    case 13: {
                        break;
                    }
                    case 1: 
                    case 14: {
                        v = 1;
                        break;
                    }
                    case 16: {
                        v = Y.SDK_INT >= 19 ? 4 : 2;
                        break;
                    }
                    default: {
                        v.w("AudioFocusManager", "Unidentified audio usage: " + f0.usage);
                        v = 0;
                    }
                }
            }
            this.f = v;
            if(v == 0 || v == 1) {
                z = true;
            }
            a.checkArgument(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    public int updateAudioFocus(boolean z, int v) {
        int v1;
        if(v != 1 && this.f == 1) {
            if(z) {
                if(this.e != 1) {
                    AudioManager audioManager0 = this.a;
                    d d0 = this.b;
                    if(Y.SDK_INT >= 26) {
                        if(this.h == null) {
                            AudioFocusRequest.Builder audioFocusRequest$Builder0 = new AudioFocusRequest.Builder(this.f);
                            t3.f f0 = this.d;
                            this.h = audioFocusRequest$Builder0.setAudioAttributes(((t3.f)a.checkNotNull(f0)).getAudioAttributesV21()).setWillPauseWhenDucked(f0 != null && f0.contentType == 1).setOnAudioFocusChangeListener(d0).build();
                        }
                        v1 = audioManager0.requestAudioFocus(this.h);
                    }
                    else {
                        v1 = audioManager0.requestAudioFocus(d0, Y.getStreamTypeForAudioUsage(((t3.f)a.checkNotNull(this.d)).usage), this.f);
                    }
                    if(v1 == 1) {
                        this.b(1);
                        return 1;
                    }
                    this.b(0);
                    return -1;
                }
                return 1;
            }
            return -1;
        }
        this.a();
        return z ? 1 : -1;
    }
}

