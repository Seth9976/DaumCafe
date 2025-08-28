package t3;

import com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException;
import j4.a;
import java.nio.ByteBuffer;

public final class w extends v {
    public int[] h;
    public int[] i;

    @Override  // t3.v
    public final void a() {
        this.i = this.h;
    }

    @Override  // t3.v
    public final void c() {
        this.i = null;
        this.h = null;
    }

    @Override  // t3.v
    public i onConfigure(i i0) {
        int[] arr_v = this.h;
        if(arr_v == null) {
            return i.NOT_SET;
        }
        if(i0.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(i0);
        }
        int v = i0.channelCount == arr_v.length ? 0 : 1;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v2 = arr_v[v1];
            if(v2 >= i0.channelCount) {
                throw new AudioProcessor.UnhandledAudioFormatException(i0);
            }
            v |= (v2 == v1 ? 0 : 1);
        }
        return v == 0 ? i.NOT_SET : new i(i0.sampleRate, arr_v.length, 2);
    }

    @Override  // t3.v
    public void queueInput(ByteBuffer byteBuffer0) {
        int[] arr_v = (int[])a.checkNotNull(this.i);
        int v = byteBuffer0.position();
        int v1 = byteBuffer0.limit();
        ByteBuffer byteBuffer1 = this.d((v1 - v) / this.a.bytesPerFrame * this.b.bytesPerFrame);
        while(v < v1) {
            for(int v2 = 0; v2 < arr_v.length; ++v2) {
                byteBuffer1.putShort(byteBuffer0.getShort(arr_v[v2] * 2 + v));
            }
            v += this.a.bytesPerFrame;
        }
        byteBuffer0.position(v1);
        byteBuffer1.flip();
    }

    public void setChannelMap(int[] arr_v) {
        this.h = arr_v;
    }
}

