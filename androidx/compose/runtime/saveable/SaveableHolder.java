package androidx.compose.runtime.saveable;

import U7.a;
import androidx.compose.runtime.p1;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class SaveableHolder implements p1, l {
    public i b;
    public e c;
    public String d;
    public Object e;
    public Object[] f;
    public d g;
    public final a h;

    public SaveableHolder(i i0, e e0, String s, Object object0, Object[] arr_object) {
        super();
        this.b = i0;
        this.c = e0;
        this.d = s;
        this.e = object0;
        this.f = arr_object;
        this.h = new a() {
            {
                SaveableHolder.this = saveableHolder0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                i i0 = SaveableHolder.access$getSaver$p(SaveableHolder.this);
                SaveableHolder saveableHolder0 = SaveableHolder.this;
                Object object0 = SaveableHolder.access$getValue$p(saveableHolder0);
                if(object0 == null) {
                    throw new IllegalArgumentException("Value should be initialized");
                }
                return i0.save(saveableHolder0, object0);
            }
        };
    }

    public final void a() {
        e e0 = this.c;
        if(this.g != null) {
            throw new IllegalArgumentException(("entry(" + this.g + ") is not null").toString());
        }
        if(e0 != null) {
            RememberSaveableKt.access$requireCanBeSaved(e0, this.h.invoke());
            this.g = e0.registerProvider(this.d, this.h);
        }
    }

    public static final i access$getSaver$p(SaveableHolder saveableHolder0) {
        return saveableHolder0.b;
    }

    public static final Object access$getValue$p(SaveableHolder saveableHolder0) {
        return saveableHolder0.e;
    }

    @Override  // androidx.compose.runtime.saveable.l
    public boolean canBeSaved(Object object0) {
        return this.c == null || this.c.canBeSaved(object0);
    }

    // 去混淆评级： 低(20)
    public final Object getValueIfInputsDidntChange(Object[] arr_object) {
        return Arrays.equals(arr_object, this.f) ? this.e : null;
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        d d0 = this.g;
        if(d0 != null) {
            ((f)d0).unregister();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        d d0 = this.g;
        if(d0 != null) {
            ((f)d0).unregister();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        this.a();
    }

    public final void update(i i0, e e0, String s, Object object0, Object[] arr_object) {
        int v1;
        int v = 1;
        if(this.c == e0) {
            v1 = 0;
        }
        else {
            this.c = e0;
            v1 = 1;
        }
        if(A.areEqual(this.d, s)) {
            v = v1;
        }
        else {
            this.d = s;
        }
        this.b = i0;
        this.e = object0;
        this.f = arr_object;
        d d0 = this.g;
        if(d0 != null && v != 0) {
            if(d0 != null) {
                ((f)d0).unregister();
            }
            this.g = null;
            this.a();
        }
    }
}

