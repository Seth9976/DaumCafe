package o1;

import androidx.lifecycle.D0;
import kotlin.jvm.internal.A;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final D0 createViewModel(Class class0) {
        A.checkNotNullParameter(class0, "modelClass");
        try {
            Object object0 = class0.getDeclaredConstructor(null).newInstance(null);
            A.checkNotNullExpressionValue(object0, "{\n            modelClass…).newInstance()\n        }");
            return (D0)object0;
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException("Cannot create an instance of " + class0, noSuchMethodException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("Cannot create an instance of " + class0, instantiationException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Cannot create an instance of " + class0, illegalAccessException0);
        }
    }
}

