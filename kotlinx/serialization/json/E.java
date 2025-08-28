package kotlinx.serialization.json;

import I8.a;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;

public final class e implements r {
    public static final e INSTANCE;
    public final r a;
    public static final String b;

    static {
        e.INSTANCE = new e();
        e.b = "kotlinx.serialization.json.JsonArray";
    }

    public e() {
        super();
        this.a = a.ListSerializer(o.INSTANCE).getDescriptor();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        return this.a.getElementAnnotations(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        return this.a.getElementDescriptor(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        return this.a.getElementIndex(s);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return this.a.getElementName(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return this.a.getElementsCount();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return this.a.getKind();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return e.b;
    }

    public static void getSerialName$annotations() {
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        return this.a.isElementOptional(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return this.a.isNullable();
    }
}

