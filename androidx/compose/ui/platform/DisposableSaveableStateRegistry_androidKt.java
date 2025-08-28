package androidx.compose.ui.platform;

import U7.a;
import U7.l;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.snapshots.x;
import androidx.compose.ui.B;
import androidx.savedstate.h;
import androidx.savedstate.k;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class DisposableSaveableStateRegistry_androidKt {
    public static final Class[] a;

    static {
        DisposableSaveableStateRegistry_androidKt.a = new Class[]{Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    }

    public static final D0 DisposableSaveableStateRegistry(View view0, k k0) {
        ViewParent viewParent0 = view0.getParent();
        A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.View");
        Object object0 = ((View)viewParent0).getTag(B.compose_view_saveable_id_tag);
        String s = object0 instanceof String ? ((String)object0) : null;
        if(s == null) {
            s = String.valueOf(((View)viewParent0).getId());
        }
        return DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry(s, k0);
    }

    public static final D0 DisposableSaveableStateRegistry(String s, k k0) {
        LinkedHashMap linkedHashMap0;
        String s1 = e.class.getSimpleName() + ':' + s;
        h h0 = k0.getSavedStateRegistry();
        Bundle bundle0 = h0.consumeRestoredStateForKey(s1);
        if(bundle0 == null) {
            linkedHashMap0 = null;
        }
        else {
            linkedHashMap0 = new LinkedHashMap();
            for(Object object0: bundle0.keySet()) {
                ArrayList arrayList0 = bundle0.getParcelableArrayList(((String)object0));
                A.checkNotNull(arrayList0, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                linkedHashMap0.put(((String)object0), arrayList0);
            }
        }
        e e0 = androidx.compose.runtime.saveable.h.SaveableStateRegistry(linkedHashMap0, androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1.INSTANCE);
        try {
            h0.registerSavedStateProvider(s1, new E0(e0));
            return new D0(e0, new a(true, h0, s1) {
                final h $androidxRegistry;
                final String $key;
                final boolean $registered;

                {
                    this.$registered = z;
                    this.$androidxRegistry = h0;
                    this.$key = s;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    if(this.$registered) {
                        this.$androidxRegistry.unregisterSavedStateProvider(this.$key);
                    }
                }
            });
        }
        catch(IllegalArgumentException unused_ex) {
            return new D0(e0, new a(false, h0, s1) {
                final h $androidxRegistry;
                final String $key;
                final boolean $registered;

                {
                    this.$registered = z;
                    this.$androidxRegistry = h0;
                    this.$key = s;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    if(this.$registered) {
                        this.$androidxRegistry.unregisterSavedStateProvider(this.$key);
                    }
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1 INSTANCE;

            static {
                androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1.INSTANCE = new androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1();
            }

            public androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry.saveableStateRegistry.1() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(DisposableSaveableStateRegistry_androidKt.access$canBeSavedToBundle(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public static final boolean a(Object object0) {
        if(object0 instanceof x) {
            if(((x)object0).getPolicy() != N1.neverEqualPolicy() && ((x)object0).getPolicy() != N1.structuralEqualityPolicy() && ((x)object0).getPolicy() != N1.referentialEqualityPolicy()) {
                return false;
            }
            Object object1 = ((x)object0).getValue();
            return object1 == null ? true : DisposableSaveableStateRegistry_androidKt.a(object1);
        }
        if(object0 instanceof kotlin.h && object0 instanceof Serializable) {
            return false;
        }
        Class[] arr_class = DisposableSaveableStateRegistry_androidKt.a;
        for(int v = 0; v < 7; ++v) {
            if(arr_class[v].isInstance(object0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean access$canBeSavedToBundle(Object object0) {
        return DisposableSaveableStateRegistry_androidKt.a(object0);
    }
}

