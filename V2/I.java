package v2;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData.Justification;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;

public final class i implements N {
    public static final i INSTANCE;
    public static final a a;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.a = a.of(new String[]{"t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz"});
    }

    @Override  // v2.N
    public Object parse(b b0, float f) {
        return this.parse(b0, f);
    }

    public q2.b parse(b b0, float f) {
        b0.beginObject();
        DocumentData.Justification documentData$Justification0 = DocumentData.Justification.CENTER;
        String s = null;
        String s1 = null;
        PointF pointF0 = null;
        PointF pointF1 = null;
        float f1 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        boolean z = true;
        while(b0.hasNext()) {
            switch(b0.selectName(i.a)) {
                case 0: {
                    s = b0.nextString();
                    break;
                }
                case 1: {
                    s1 = b0.nextString();
                    break;
                }
                case 2: {
                    f1 = (float)b0.nextDouble();
                    break;
                }
                case 3: {
                    int v3 = b0.nextInt();
                    DocumentData.Justification documentData$Justification1 = DocumentData.Justification.CENTER;
                    if(v3 <= documentData$Justification1.ordinal() && v3 >= 0) {
                        documentData$Justification0 = DocumentData.Justification.values()[v3];
                        break;
                    }
                    else {
                        documentData$Justification0 = documentData$Justification1;
                        continue;
                    }
                    v = b0.nextInt();
                    break;
                }
                case 4: {
                    v = b0.nextInt();
                    break;
                }
                case 5: {
                    f2 = (float)b0.nextDouble();
                    break;
                }
                case 6: {
                    f3 = (float)b0.nextDouble();
                    break;
                }
                case 7: {
                    v1 = t.a(b0);
                    break;
                }
                case 8: {
                    v2 = t.a(b0);
                    break;
                }
                case 9: {
                    f4 = (float)b0.nextDouble();
                    break;
                }
                case 10: {
                    z = b0.nextBoolean();
                    break;
                }
                case 11: {
                    b0.beginArray();
                    PointF pointF2 = new PointF(((float)b0.nextDouble()) * f, ((float)b0.nextDouble()) * f);
                    b0.endArray();
                    pointF0 = pointF2;
                    break;
                }
                case 12: {
                    b0.beginArray();
                    PointF pointF3 = new PointF(((float)b0.nextDouble()) * f, ((float)b0.nextDouble()) * f);
                    b0.endArray();
                    pointF1 = pointF3;
                    break;
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                }
            }
        }
        b0.endObject();
        return new q2.b(s, s1, f1, documentData$Justification0, v, f2, f3, v1, v2, f4, z, pointF0, pointF1);
    }
}

