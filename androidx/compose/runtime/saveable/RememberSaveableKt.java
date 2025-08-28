package androidx.compose.runtime.saveable;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.x;
import java.util.Arrays;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class RememberSaveableKt {
    public static final void access$requireCanBeSaved(e e0, Object object0) {
        String s;
        if(object0 != null && !e0.canBeSaved(object0)) {
            if(!(object0 instanceof x)) {
                s = object0 + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
            }
            else if(((x)object0).getPolicy() != N1.neverEqualPolicy() && ((x)object0).getPolicy() != N1.structuralEqualityPolicy() && ((x)object0).getPolicy() != N1.referentialEqualityPolicy()) {
                s = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
            else {
                s = "MutableState containing " + ((x)object0).getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            }
            throw new IllegalArgumentException(s);
        }
    }

    public static final String generateCannotBeSavedErrorMessage(Object object0) [...] // Inlined contents

    public static final D0 rememberSaveable(Object[] arr_object, i i0, String s, a a0, o o0, int v, int v1) {
        if((v1 & 4) != 0) {
            s = null;
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return (D0)RememberSaveableKt.rememberSaveable(arr_object1, k.Saver(new RememberSaveableKt.mutableStateSaver.1.1(i0), new RememberSaveableKt.mutableStateSaver.1.2(i0)), s, a0, o0, v & 0x1F80, 0);
    }

    public static final Object rememberSaveable(Object[] arr_object, i i0, String s, a a0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            i0 = k.autoSaver();
        }
        Object object0 = null;
        if((v1 & 4) != 0) {
            s = null;
        }
        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
        if(s == null || s.length() == 0) {
            s = Integer.toString(v2, 36);
            A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
        }
        A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        Object object1 = ((s)o0).consume(h.getLocalSaveableStateRegistry());
        Object object2 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object2 == n0.getEmpty()) {
            if(((e)object1) != null) {
                Object object3 = ((e)object1).consumeRestored(s);
                if(object3 != null) {
                    object0 = i0.restore(object3);
                }
            }
            if(object0 == null) {
                object0 = a0.invoke();
            }
            SaveableHolder saveableHolder0 = new SaveableHolder(i0, ((e)object1), s, object0, arr_object);
            ((s)o0).updateRememberedValue(saveableHolder0);
            object2 = saveableHolder0;
        }
        Object object4 = ((SaveableHolder)object2).getValueIfInputsDidntChange(arr_object);
        if(object4 == null) {
            object4 = a0.invoke();
        }
        boolean z = ((s)o0).changedInstance(((SaveableHolder)object2));
        boolean z1 = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changedInstance(i0) || (v & 0x30) == 0x20;
        boolean z2 = ((s)o0).changedInstance(((e)object1));
        boolean z3 = ((s)o0).changed(s);
        boolean z4 = ((s)o0).changedInstance(object4);
        boolean z5 = ((s)o0).changedInstance(arr_object);
        Object object5 = ((s)o0).rememberedValue();
        if((z1 | z | z2 | z3 | z4 | z5) != 0 || object5 == n0.getEmpty()) {
            object5 = new a(((SaveableHolder)object2), i0, ((e)object1), s, object4, arr_object) {
                final String $finalKey;
                final SaveableHolder $holder;
                final Object[] $inputs;
                final e $registry;
                final i $saver;
                final Object $value;

                {
                    this.$holder = saveableHolder0;
                    this.$saver = i0;
                    this.$registry = e0;
                    this.$finalKey = s;
                    this.$value = object0;
                    this.$inputs = arr_object;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$holder.update(this.$saver, this.$registry, this.$finalKey, this.$value, this.$inputs);
                }
            };
            ((s)o0).updateRememberedValue(object5);
        }
        EffectsKt.SideEffect(((a)object5), ((s)o0), 0);
        return object4;
    }
}

