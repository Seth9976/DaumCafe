package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public abstract class m {
    public static m a;

    public m() {
        super();
    }

    public abstract String decodeUtf8(ByteBuffer arg1, int arg2, int arg3);

    public abstract void encodeUtf8(CharSequence arg1, ByteBuffer arg2);

    public abstract int encodedLength(CharSequence arg1);

    public static m getDefault() {
        if(m.a == null) {
            m.a = new n();
        }
        return m.a;
    }

    public static void setDefault(m m0) {
        m.a = m0;
    }
}

