package androidx.window.core;

import U7.a;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
final class Version.bigInteger.2 extends Lambda implements a {
    public Version.bigInteger.2(k k0) {
        k.this = k0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final BigInteger invoke() {
        return BigInteger.valueOf(k.this.getMajor()).shiftLeft(0x20).or(BigInteger.valueOf(k.this.getMinor())).shiftLeft(0x20).or(BigInteger.valueOf(k.this.getPatch()));
    }
}

