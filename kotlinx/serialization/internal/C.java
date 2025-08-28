package kotlinx.serialization.internal;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.SerializationException;

public abstract class c {
    public static final Void throwSubtypeNotRegistered(String s, d d0) {
        String s2;
        A.checkNotNullParameter(d0, "baseClass");
        String s1 = "in the polymorphic scope of \'" + d0.getSimpleName() + '\'';
        if(s == null) {
            s2 = "Class discriminator was missing and no default serializers were registered " + s1 + '.';
        }
        else {
            StringBuilder stringBuilder0 = a.w("Serializer for subclass \'", s, "\' is not found ", s1, ".\nCheck if class with serial name \'");
            z.z(stringBuilder0, s, "\' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class \'", s, "\' has to be \'@Serializable\', and the base class \'");
            stringBuilder0.append(d0.getSimpleName());
            stringBuilder0.append("\' has to be sealed and \'@Serializable\'.");
            s2 = stringBuilder0.toString();
        }
        throw new SerializationException(s2);
    }

    public static final Void throwSubtypeNotRegistered(d d0, d d1) {
        A.checkNotNullParameter(d0, "subClass");
        A.checkNotNullParameter(d1, "baseClass");
        String s = d0.getSimpleName();
        if(s == null) {
            s = String.valueOf(d0);
        }
        c.throwSubtypeNotRegistered(s, d1);
        throw new KotlinNothingValueException();
    }
}

