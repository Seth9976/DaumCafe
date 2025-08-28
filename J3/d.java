package J3;

import com.google.android.exoplayer2.Format;

public interface d {
    public static final d DEFAULT;

    static {
        d.DEFAULT = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    b createDecoder(Format arg1);

    boolean supportsFormat(Format arg1);
}

