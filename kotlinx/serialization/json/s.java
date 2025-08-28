package kotlinx.serialization.json;

import kotlin.jvm.internal.A;
import kotlinx.serialization.json.internal.S;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.f;

public final class s extends b {
    public s(i i0, f f0) {
        A.checkNotNullParameter(i0, "configuration");
        A.checkNotNullParameter(f0, "module");
        super(i0, f0, null);
        if(!A.areEqual(this.getSerializersModule(), SerializersModuleBuildersKt.EmptySerializersModule())) {
            this.getSerializersModule().dumpTo(new S(this.getConfiguration().getUseArrayPolymorphism(), this.getConfiguration().getClassDiscriminator()));
        }
    }
}

