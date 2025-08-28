package androidx.activity.result;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.random.g;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ActivityResultRegistry.generateRandomNumber.1 extends Lambda implements a {
    public static final ActivityResultRegistry.generateRandomNumber.1 INSTANCE;

    static {
        ActivityResultRegistry.generateRandomNumber.1.INSTANCE = new ActivityResultRegistry.generateRandomNumber.1();
    }

    public ActivityResultRegistry.generateRandomNumber.1() {
        super(0);
    }

    public final Integer invoke() {
        return (int)(g.Default.nextInt(0x7FFF0000) + 0x10000);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

