package r1;

import android.util.Log;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplBase;

public final class e implements b {
    public int a;
    public int b;
    public int c;
    public int d;

    @Override  // r1.b
    public AudioAttributesImpl build() {
        int v = this.b;
        int v1 = this.c;
        int v2 = this.a;
        int v3 = this.d;
        AudioAttributesImpl audioAttributesImpl0 = new AudioAttributesImplBase();  // 初始化器: Ljava/lang/Object;-><init>()V
        audioAttributesImpl0.mContentType = v;
        audioAttributesImpl0.mFlags = v1;
        audioAttributesImpl0.mUsage = v2;
        audioAttributesImpl0.mLegacyStream = v3;
        return audioAttributesImpl0;
    }

    @Override  // r1.b
    public b setContentType(int v) {
        return this.setContentType(v);
    }

    public e setContentType(int v) {
        if(v != 0 && v != 1 && v != 2 && v != 3 && v != 4) {
            this.b = 0;
            return this;
        }
        this.b = v;
        return this;
    }

    @Override  // r1.b
    public b setFlags(int v) {
        return this.setFlags(v);
    }

    public e setFlags(int v) {
        this.c |= v & 0x3FF;
        return this;
    }

    @Override  // r1.b
    public b setLegacyStreamType(int v) {
        return this.setLegacyStreamType(v);
    }

    public e setLegacyStreamType(int v) {
        if(v == 10) {
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }
        this.d = v;
        int v1 = 2;
        switch(v) {
            case 0: {
                this.b = 1;
                break;
            }
            case 1: {
                this.b = 4;
                break;
            }
            case 2: {
                this.b = 4;
                break;
            }
            case 3: {
                this.b = 2;
                break;
            }
            case 4: {
                this.b = 4;
                break;
            }
            case 5: {
                this.b = 4;
                break;
            }
            case 6: {
                this.b = 1;
                this.c |= 4;
                break;
            }
            case 7: {
                this.c |= 1;
                this.b = 4;
                break;
            }
            case 8: {
                this.b = 4;
                break;
            }
            case 9: {
                this.b = 4;
                break;
            }
            default: {
                Log.e("AudioAttributesCompat", "Invalid stream type " + v + " for AudioAttributesCompat");
            }
        }
        switch(v) {
            case 2: {
                v1 = 6;
                break;
            }
            case 3: {
                v1 = 1;
                break;
            }
            case 4: {
                v1 = 4;
                break;
            }
            case 5: {
                v1 = 5;
                break;
            }
            case 0: 
            case 6: {
                break;
            }
            case 1: 
            case 7: {
                v1 = 13;
                break;
            }
            case 8: {
                v1 = 3;
                break;
            }
            default: {
                v1 = 0;
            }
        }
        this.a = v1;
        return this;
    }

    @Override  // r1.b
    public b setUsage(int v) {
        return this.setUsage(v);
    }

    public e setUsage(int v) {
        switch(v) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                this.a = v;
                return this;
            }
            case 16: {
                this.a = 12;
                return this;
            }
            default: {
                this.a = 0;
                return this;
            }
        }
    }
}

