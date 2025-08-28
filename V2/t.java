package v2;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;

public abstract class t {
    public static final a a;

    static {
        t.a = a.of(new String[]{"x", "y"});
    }

    public static int a(b b0) {
        b0.beginArray();
        double f = b0.nextDouble();
        double f1 = b0.nextDouble();
        double f2 = b0.nextDouble();
        while(b0.hasNext()) {
            b0.skipValue();
        }
        b0.endArray();
        return Color.argb(0xFF, ((int)(f * 255.0)), ((int)(f1 * 255.0)), ((int)(f2 * 255.0)));
    }

    public static PointF b(b b0, float f) {
        switch(s.a[b0.peek().ordinal()]) {
            case 1: {
                float f1 = (float)b0.nextDouble();
                float f2 = (float)b0.nextDouble();
                while(b0.hasNext()) {
                    b0.skipValue();
                }
                return new PointF(f1 * f, f2 * f);
            }
            case 2: {
                b0.beginArray();
                float f3 = (float)b0.nextDouble();
                float f4 = (float)b0.nextDouble();
                while(b0.peek() != JsonReader.Token.END_ARRAY) {
                    b0.skipValue();
                }
                b0.endArray();
                return new PointF(f3 * f, f4 * f);
            }
            case 3: {
                b0.beginObject();
                float f5 = 0.0f;
                float f6 = 0.0f;
                while(b0.hasNext()) {
                    switch(b0.selectName(t.a)) {
                        case 0: {
                            f5 = t.d(b0);
                            break;
                        }
                        case 1: {
                            f6 = t.d(b0);
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                b0.endObject();
                return new PointF(f5 * f, f6 * f);
            }
            default: {
                throw new IllegalArgumentException("Unknown point starts with " + b0.peek());
            }
        }
    }

    public static ArrayList c(b b0, float f) {
        ArrayList arrayList0 = new ArrayList();
        b0.beginArray();
        while(b0.peek() == JsonReader.Token.BEGIN_ARRAY) {
            b0.beginArray();
            arrayList0.add(t.b(b0, f));
            b0.endArray();
        }
        b0.endArray();
        return arrayList0;
    }

    public static float d(b b0) {
        JsonReader.Token jsonReader$Token0 = b0.peek();
        switch(s.a[jsonReader$Token0.ordinal()]) {
            case 1: {
                return (float)b0.nextDouble();
            }
            case 2: {
                b0.beginArray();
                float f = (float)b0.nextDouble();
                while(b0.hasNext()) {
                    b0.skipValue();
                }
                b0.endArray();
                return f;
            }
            default: {
                throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$Token0);
            }
        }
    }
}

