package l8;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.t;

public abstract class d {
    public static final Pair readBuiltinsPackageFragment(InputStream inputStream0) {
        Pair pair0;
        ProtoBuf.PackageFragment protoBuf$PackageFragment0;
        A.checkNotNullParameter(inputStream0, "<this>");
        try {
            b b0 = b.Companion.readFrom(inputStream0);
            if(b0.isCompatibleWithCurrentCompilerVersion()) {
                k k0 = k.newInstance();
                c.registerAllExtensions(k0);
                protoBuf$PackageFragment0 = ProtoBuf.PackageFragment.parseFrom(inputStream0, k0);
            }
            else {
                protoBuf$PackageFragment0 = null;
            }
            pair0 = t.to(protoBuf$PackageFragment0, b0);
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            kotlin.io.c.closeFinally(inputStream0, throwable0);
            throw throwable1;
        }
    label_15:
        kotlin.io.c.closeFinally(inputStream0, null);
        return pair0;
    }
}

