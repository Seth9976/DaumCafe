package r1;

import androidx.media.AudioAttributesCompat;

public final class a {
    public final b a;

    public a() {
        super();
        if(AudioAttributesCompat.a) {
            e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
            e0.a = 0;
            e0.b = 0;
            e0.c = 0;
            e0.d = -1;
            this.a = e0;
            return;
        }
        this.a = new d();  // 初始化器: Lr1/c;-><init>()V
    }

    public a(AudioAttributesCompat audioAttributesCompat0) {
        super();
        if(AudioAttributesCompat.a) {
            e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
            e0.a = 0;
            e0.b = 0;
            e0.c = 0;
            e0.d = -1;
            e0.a = audioAttributesCompat0.getUsage();
            e0.b = audioAttributesCompat0.getContentType();
            e0.c = audioAttributesCompat0.getFlags();
            e0.d = audioAttributesCompat0.mImpl.getRawLegacyStreamType();
            this.a = e0;
            return;
        }
        this.a = new d(audioAttributesCompat0.unwrap());  // 初始化器: Lr1/c;-><init>(Ljava/lang/Object;)V
    }

    public AudioAttributesCompat build() {
        return new AudioAttributesCompat(this.a.build());
    }

    public a setContentType(int v) {
        this.a.setContentType(v);
        return this;
    }

    public a setFlags(int v) {
        this.a.setFlags(v);
        return this;
    }

    public a setLegacyStreamType(int v) {
        this.a.setLegacyStreamType(v);
        return this;
    }

    public a setUsage(int v) {
        this.a.setUsage(v);
        return this;
    }
}

