package kotlinx.serialization.modules;

import U7.l;
import kotlin.f;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public interface h {
    void contextual(d arg1, l arg2);

    void contextual(d arg1, b arg2);

    void polymorphic(d arg1, d arg2, b arg3);

    @f
    void polymorphicDefault(d arg1, l arg2);

    void polymorphicDefaultDeserializer(d arg1, l arg2);

    void polymorphicDefaultSerializer(d arg1, l arg2);
}

