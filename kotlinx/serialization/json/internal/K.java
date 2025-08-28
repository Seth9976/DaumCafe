package kotlinx.serialization.json.internal;

public final class k {
    public static final byte[] CHAR_TO_TOKEN;
    public static final char[] ESCAPE_2_CHAR;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.ESCAPE_2_CHAR = new char[0x75];
        k.CHAR_TO_TOKEN = new byte[0x7E];
        for(int v1 = 0; v1 < 0x20; ++v1) {
        }
        k.a('b', 8);
        k.a('t', 9);
        k.a('n', 10);
        k.a('f', 12);
        k.a('r', 13);
        k.a('/', 0x2F);
        k.a('\"', 34);
        k.a('\\', 92);
        k.INSTANCE.getClass();
        for(int v = 0; v < 33; ++v) {
            k.CHAR_TO_TOKEN[v] = 0x7F;
        }
        k.CHAR_TO_TOKEN[9] = 3;
        k.CHAR_TO_TOKEN[10] = 3;
        k.CHAR_TO_TOKEN[13] = 3;
        k.CHAR_TO_TOKEN[0x20] = 3;
        k.CHAR_TO_TOKEN[44] = 4;
        k.CHAR_TO_TOKEN[58] = 5;
        k.CHAR_TO_TOKEN[0x7B] = 6;
        k.CHAR_TO_TOKEN[0x7D] = 7;
        k.CHAR_TO_TOKEN[91] = 8;
        k.CHAR_TO_TOKEN[93] = 9;
        k.CHAR_TO_TOKEN[34] = 1;
        k.CHAR_TO_TOKEN[92] = 2;
    }

    public static void a(char c, int v) {
        if(c != 0x75) {
            k.ESCAPE_2_CHAR[c] = (char)v;
        }
    }
}

