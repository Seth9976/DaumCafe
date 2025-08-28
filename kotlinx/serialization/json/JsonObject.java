package kotlinx.serialization.json;

import U7.l;
import V7.a;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.g;
import kotlinx.serialization.json.internal.b0;

@g(with = F.class)
public final class JsonObject extends m implements a, Map {
    public static final D Companion;
    public final Map b;

    static {
        JsonObject.Companion = new D(null);
    }

    public JsonObject(Map map0) {
        A.checkNotNullParameter(map0, "content");
        super(null);
        this.b = map0;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object compute(Object object0, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m compute(String s, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object computeIfAbsent(Object object0, Function function0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m computeIfAbsent(String s, Function function0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object computeIfPresent(Object object0, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m computeIfPresent(String s, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean containsKey(Object object0) {
        return object0 instanceof String ? this.containsKey(((String)object0)) : false;
    }

    public boolean containsKey(String s) {
        A.checkNotNullParameter(s, "key");
        return this.b.containsKey(s);
    }

    @Override
    public final boolean containsValue(Object object0) {
        return object0 instanceof m ? this.containsValue(((m)object0)) : false;
    }

    public boolean containsValue(m m0) {
        A.checkNotNullParameter(m0, "value");
        return this.b.containsValue(m0);
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    @Override
    public boolean equals(Object object0) {
        return A.areEqual(this.b, object0);
    }

    @Override
    public final Object get(Object object0) {
        return !(object0 instanceof String) ? null : this.get(((String)object0));
    }

    public final m get(Object object0) {
        return object0 instanceof String ? this.get(((String)object0)) : null;
    }

    public m get(String s) {
        A.checkNotNullParameter(s, "key");
        return (m)this.b.get(s);
    }

    public Set getEntries() {
        return this.b.entrySet();
    }

    public Set getKeys() {
        return this.b.keySet();
    }

    public int getSize() {
        return this.b.size();
    }

    public Collection getValues() {
        return this.b.values();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public Object merge(Object object0, Object object1, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m merge(String s, m m0, BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object put(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m put(String s, m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void putAll(Map map0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object putIfAbsent(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m putIfAbsent(String s, m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(Object object0) {
        return this.remove(object0);
    }

    public m remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object replace(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m replace(String s, m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean replace(Object object0, Object object1, Object object2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean replace(String s, m m0, m m1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(BiFunction biFunction0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public String toString() {
        return s0.joinToString$default(this.b.entrySet(), ",", "{", "}", 0, null, kotlinx.serialization.json.JsonObject.toString.1.INSTANCE, 24, null);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010&\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0012\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "Lkotlinx/serialization/json/m;", "<name for destructuring parameter 0>", "", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonObject.toString.1 extends Lambda implements l {
            public static final kotlinx.serialization.json.JsonObject.toString.1 INSTANCE;

            static {
                kotlinx.serialization.json.JsonObject.toString.1.INSTANCE = new kotlinx.serialization.json.JsonObject.toString.1();
            }

            public kotlinx.serialization.json.JsonObject.toString.1() {
                super(1);
            }

            public final CharSequence invoke(Map.Entry map$Entry0) {
                A.checkNotNullParameter(map$Entry0, "<name for destructuring parameter 0>");
                String s = (String)map$Entry0.getKey();
                m m0 = (m)map$Entry0.getValue();
                StringBuilder stringBuilder0 = new StringBuilder();
                b0.printQuoted(stringBuilder0, s);
                stringBuilder0.append(':');
                stringBuilder0.append(m0);
                CharSequence charSequence0 = stringBuilder0.toString();
                A.checkNotNullExpressionValue(charSequence0, "toString(...)");
                return charSequence0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Map.Entry)object0));
            }
        }

    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

