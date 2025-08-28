package v3;

import D0.c;
import android.media.MediaCodec.CryptoInfo.Pattern;
import android.media.MediaCodec.CryptoInfo;
import j4.Y;

public final class b {
    public final MediaCodec.CryptoInfo a;
    public final c b;
    public int clearBlocks;
    public int encryptedBlocks;
    public byte[] iv;
    public byte[] key;
    public int mode;
    public int[] numBytesOfClearData;
    public int[] numBytesOfEncryptedData;
    public int numSubSamples;

    public b() {
        super();
        c c0;
        MediaCodec.CryptoInfo mediaCodec$CryptoInfo0 = new MediaCodec.CryptoInfo();
        this.a = mediaCodec$CryptoInfo0;
        if(Y.SDK_INT >= 24) {
            c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
            c0.a = mediaCodec$CryptoInfo0;
            c0.b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
        else {
            c0 = null;
        }
        this.b = c0;
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
        return this.a;
    }

    @Deprecated
    public MediaCodec.CryptoInfo getFrameworkCryptoInfoV16() {
        return this.getFrameworkCryptoInfo();
    }

    public void set(int v, int[] arr_v, int[] arr_v1, byte[] arr_b, byte[] arr_b1, int v1, int v2, int v3) {
        this.numSubSamples = v;
        this.numBytesOfClearData = arr_v;
        this.numBytesOfEncryptedData = arr_v1;
        this.key = arr_b;
        this.iv = arr_b1;
        this.mode = v1;
        this.encryptedBlocks = v2;
        this.clearBlocks = v3;
        this.a.numSubSamples = v;
        this.a.numBytesOfClearData = arr_v;
        this.a.numBytesOfEncryptedData = arr_v1;
        this.a.key = arr_b;
        this.a.iv = arr_b1;
        this.a.mode = v1;
        if(Y.SDK_INT >= 24) {
            MediaCodec.CryptoInfo.Pattern mediaCodec$CryptoInfo$Pattern0 = (MediaCodec.CryptoInfo.Pattern)this.b.b;
            mediaCodec$CryptoInfo$Pattern0.set(v2, v3);
            ((MediaCodec.CryptoInfo)this.b.a).setPattern(mediaCodec$CryptoInfo$Pattern0);
        }
    }
}

