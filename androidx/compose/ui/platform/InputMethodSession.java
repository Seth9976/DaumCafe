package androidx.compose.ui.platform;

import U7.a;
import U7.l;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.text.input.E;
import androidx.compose.ui.text.input.F;
import androidx.compose.ui.text.input.J;
import java.lang.ref.WeakReference;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class InputMethodSession {
    public final Z0 a;
    public final a b;
    public final Object c;
    public final e d;
    public boolean e;

    public InputMethodSession(Z0 z00, a a0) {
        super();
        this.a = z00;
        this.b = a0;
        this.c = new Object();
        this.d = new e(new WeakReference[16], 0);
    }

    public final InputConnection createInputConnection(EditorInfo editorInfo0) {
        InputConnection inputConnection0;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(!this.e) {
                inputConnection0 = J.NullableInputConnectionWrapper(this.a.createInputConnection(editorInfo0), new l() {
                    {
                        InputMethodSession.this = inputMethodSession0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((E)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(E e0) {
                        int v1;
                        ((F)e0).disposeDelegate();
                        e e1 = InputMethodSession.this.d;
                        int v = e1.getSize();
                        if(v > 0) {
                            Object[] arr_object = e1.getContent();
                            v1 = 0;
                            while(true) {
                                if(A.areEqual(((WeakReference)arr_object[v1]), ((F)e0))) {
                                    goto label_10;
                                }
                                ++v1;
                                if(v1 >= v) {
                                    break;
                                }
                            }
                        }
                        v1 = -1;
                    label_10:
                        if(v1 >= 0) {
                            InputMethodSession.this.d.removeAt(v1);
                        }
                        if(InputMethodSession.this.d.isEmpty()) {
                            InputMethodSession.this.b.invoke();
                        }
                    }
                });
                WeakReference weakReference0 = new WeakReference(inputConnection0);
                this.d.add(weakReference0);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(object0);
        return inputConnection0;
    label_12:
        __monitor_exit(object0);
        return null;
    }

    public final void dispose() {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.e = true;
            e e0 = this.d;
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    E e1 = (E)((WeakReference)arr_object[v1]).get();
                    if(e1 != null) {
                        ((F)e1).disposeDelegate();
                    }
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
            this.d.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final boolean isActive() {
        return !this.e;
    }
}

