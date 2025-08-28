package t3;

import com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException;
import j4.Y;
import java.nio.ByteBuffer;

public final class J extends v {
    @Override  // t3.v
    public i onConfigure(i i0) {
        int v = i0.encoding;
        if(v != 2 && v != 3 && (v != 4 && v != 0x10000000 && v != 0x20000000 && v != 0x30000000)) {
            throw new AudioProcessor.UnhandledAudioFormatException(i0);
        }
        return v == 2 ? i.NOT_SET : new i(i0.sampleRate, i0.channelCount, 2);
    }

    @Override  // t3.v
    public void queueInput(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.position();
        int v1 = byteBuffer0.limit();
        int v2 = v1 - v;
        switch(this.a.encoding) {
            case 3: {
                v2 *= 2;
                break;
            }
            case 0x10000000: {
                break;
            }
            case 0x20000000: {
                v2 = v2 / 3 * 2;
                break;
            }
            case 4: 
            case 0x30000000: {
                v2 /= 2;
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        ByteBuffer byteBuffer1 = this.d(v2);
    alab1:
        switch(this.a.encoding) {
            case 3: {
                while(true) {
                    if(v >= v1) {
                        break alab1;
                    }
                    byteBuffer1.put(0);
                    byteBuffer1.put(((byte)((byteBuffer0.get(v) & 0xFF) - 0x80)));
                    ++v;
                }
            }
            case 4: {
                while(v < v1) {
                    int v3 = (short)(((int)(Y.constrainValue(byteBuffer0.getFloat(v), -1.0f, 1.0f) * 32767.0f)));
                    byteBuffer1.put(((byte)(v3 & 0xFF)));
                    byteBuffer1.put(((byte)(v3 >> 8 & 0xFF)));
                    v += 4;
                }
                break;
            }
            case 0x10000000: {
                while(v < v1) {
                    byteBuffer1.put(byteBuffer0.get(v + 1));
                    byteBuffer1.put(byteBuffer0.get(v));
                    v += 2;
                }
                break;
            }
            case 0x20000000: {
                while(v < v1) {
                    byteBuffer1.put(byteBuffer0.get(v + 1));
                    byteBuffer1.put(byteBuffer0.get(v + 2));
                    v += 3;
                }
                break;
            }
            case 0x30000000: {
                while(v < v1) {
                    byteBuffer1.put(byteBuffer0.get(v + 2));
                    byteBuffer1.put(byteBuffer0.get(v + 3));
                    v += 4;
                }
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        byteBuffer0.position(byteBuffer0.limit());
        byteBuffer1.flip();
    }
}

