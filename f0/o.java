package F0;

public final class o implements p {
    public static final o a;

    static {
        o.a = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // F0.p
    public int checkRtl(CharSequence charSequence0, int v, int v1) {
        int v2 = v1 + v;
        int v3 = 2;
        while(v < v2 && v3 == 2) {
            switch(Character.getDirectionality(charSequence0.charAt(v))) {
                case 0: 
                case 14: 
                case 15: {
                    v3 = 1;
                    break;
                }
                case 1: 
                case 2: 
                case 16: 
                case 17: {
                    v3 = 0;
                    break;
                }
                default: {
                    v3 = 2;
                }
            }
            ++v;
        }
        return v3;
    }
}

