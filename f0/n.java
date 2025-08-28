package F0;

public final class n implements p {
    public static final n a;

    static {
        n.a = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // F0.p
    public int checkRtl(CharSequence charSequence0, int v, int v1) {
        int v2 = v1 + v;
        boolean z = false;
        while(v < v2) {
            switch(Character.getDirectionality(charSequence0.charAt(v))) {
                case 0: {
                    z = true;
                    break;
                }
                case 1: 
                case 2: {
                    return 0;
                }
            }
            ++v;
        }
        return z ? 1 : 2;
    }
}

