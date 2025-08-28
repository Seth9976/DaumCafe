package okio.internal;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/internal/h;", "entry", "", "invoke", "(Lokio/internal/h;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ResourceFileSystem.toJarRoot.zip.1 extends Lambda implements l {
    public static final ResourceFileSystem.toJarRoot.zip.1 INSTANCE;

    static {
        ResourceFileSystem.toJarRoot.zip.1.INSTANCE = new ResourceFileSystem.toJarRoot.zip.1();
    }

    public ResourceFileSystem.toJarRoot.zip.1() {
        super(1);
    }

    public final Boolean invoke(h h0) {
        A.checkNotNullParameter(h0, "entry");
        return Boolean.valueOf(g.access$keepPath(ResourceFileSystem.access$getCompanion$p(), h0.getCanonicalPath()));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((h)object0));
    }
}

