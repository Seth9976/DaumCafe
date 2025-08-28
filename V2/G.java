package v2;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.b;

public final class g implements N {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public Integer parse(b b0, float f) {
        boolean z = b0.peek() == JsonReader.Token.BEGIN_ARRAY;
        if(z) {
            b0.beginArray();
        }
        double f1 = b0.nextDouble();
        double f2 = b0.nextDouble();
        double f3 = b0.nextDouble();
        double f4 = b0.peek() == JsonReader.Token.NUMBER ? b0.nextDouble() : 1.0;
        if(z) {
            b0.endArray();
        }
        if(f1 <= 1.0 && f2 <= 1.0 && f3 <= 1.0) {
            f1 *= 255.0;
            f2 *= 255.0;
            f3 *= 255.0;
            if(f4 <= 1.0) {
                f4 *= 255.0;
            }
        }
        return Color.argb(((int)f4), ((int)f1), ((int)f2), ((int)f3));
    }

    @Override  // v2.N
    public Object parse(b b0, float f) {
        return this.parse(b0, f);
    }
}

