package kotlinx.serialization.json;

import kotlin.jvm.internal.A;
import kotlin.text.Y;

public final class z {
    public static final z a;
    public static final y b;
    public static final x c;

    static {
        z.a = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.b = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.c = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final String access$convertCamelCase(z z0, String s, char c) {
        z0.getClass();
        StringBuilder stringBuilder0 = new StringBuilder(s.length() * 2);
        Object object0 = null;
        int v1 = 0;
        for(int v = 0; v < s.length(); ++v) {
            int v2 = s.charAt(v);
            if(Character.isUpperCase(((char)v2))) {
                if(v1 == 0 && stringBuilder0.length() > 0 && Y.last(stringBuilder0) != c) {
                    stringBuilder0.append(c);
                }
                if(object0 != null) {
                    stringBuilder0.append(((Character)object0).charValue());
                }
                ++v1;
                object0 = Character.valueOf(Character.toLowerCase(((char)v2)));
            }
            else {
                if(object0 != null) {
                    if(v1 > 1 && Character.isLetter(((char)v2))) {
                        stringBuilder0.append(c);
                    }
                    stringBuilder0.append(object0);
                    object0 = null;
                    v1 = 0;
                }
                stringBuilder0.append(((char)v2));
            }
        }
        if(object0 != null) {
            stringBuilder0.append(object0);
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        return s1;
    }

    public final kotlinx.serialization.json.A getKebabCase() {
        return z.c;
    }

    public static void getKebabCase$annotations() {
    }

    public final kotlinx.serialization.json.A getSnakeCase() {
        return z.b;
    }

    public static void getSnakeCase$annotations() {
    }
}

