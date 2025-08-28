package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.os.e;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import j.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.sequences.SequencesKt__SequencesKt;
import s0.r;

public abstract class m {
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final ArrayList d;
    public final transient LinkedHashMap e;
    public final LinkedHashMap f;
    public final Bundle g;

    static {
        new i(null);
    }

    public m() {
        super();
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new Bundle();
    }

    public final void a(String s) {
        LinkedHashMap linkedHashMap0 = this.b;
        if(((Integer)linkedHashMap0.get(s)) != null) {
            return;
        }
        for(Object object0: SequencesKt__SequencesKt.generateSequence(ActivityResultRegistry.generateRandomNumber.1.INSTANCE)) {
            Number number0 = (Number)object0;
            LinkedHashMap linkedHashMap1 = this.a;
            if(!linkedHashMap1.containsKey(number0.intValue())) {
                int v = number0.intValue();
                linkedHashMap1.put(v, s);
                linkedHashMap0.put(s, v);
                return;
            }
            if(false) {
                break;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final boolean dispatchResult(int v, int v1, Intent intent0) {
        String s = (String)this.a.get(v);
        if(s == null) {
            return false;
        }
        h h0 = (h)this.e.get(s);
        if((h0 == null ? null : h0.getCallback()) != null) {
            ArrayList arrayList0 = this.d;
            if(arrayList0.contains(s)) {
                h0.getCallback().onActivityResult(h0.getContract().parseResult(v1, intent0));
                arrayList0.remove(s);
                return true;
            }
        }
        this.f.remove(s);
        ActivityResult activityResult0 = new ActivityResult(v1, intent0);
        this.g.putParcelable(s, activityResult0);
        return true;
    }

    public final boolean dispatchResult(int v, Object object0) {
        String s = (String)this.a.get(v);
        if(s == null) {
            return false;
        }
        h h0 = (h)this.e.get(s);
        if((h0 == null ? null : h0.getCallback()) == null) {
            this.g.remove(s);
            this.f.put(s, object0);
            return true;
        }
        c c0 = h0.getCallback();
        A.checkNotNull(c0, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if(this.d.remove(s)) {
            c0.onActivityResult(object0);
        }
        return true;
    }

    public abstract void onLaunch(int arg1, b arg2, Object arg3, r arg4);

    public final void onRestoreInstanceState(Bundle bundle0) {
        if(bundle0 == null) {
            return;
        }
        ArrayList arrayList0 = bundle0.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList arrayList1 = bundle0.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if(arrayList1 != null && arrayList0 != null) {
            ArrayList arrayList2 = bundle0.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if(arrayList2 != null) {
                this.d.addAll(arrayList2);
            }
            Bundle bundle1 = bundle0.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = this.g;
            if(bundle1 != null) {
                bundle2.putAll(bundle1);
            }
            int v = arrayList1.size();
            for(int v1 = 0; v1 < v; ++v1) {
                String s = (String)arrayList1.get(v1);
                LinkedHashMap linkedHashMap0 = this.b;
                boolean z = linkedHashMap0.containsKey(s);
                LinkedHashMap linkedHashMap1 = this.a;
                if(z) {
                    Integer integer0 = (Integer)linkedHashMap0.remove(s);
                    if(!bundle2.containsKey(s)) {
                        M.asMutableMap(linkedHashMap1).remove(integer0);
                    }
                }
                Object object0 = arrayList0.get(v1);
                A.checkNotNullExpressionValue(object0, "rcs[i]");
                int v2 = ((Number)object0).intValue();
                Object object1 = arrayList1.get(v1);
                A.checkNotNullExpressionValue(object1, "keys[i]");
                linkedHashMap1.put(v2, ((String)object1));
                linkedHashMap0.put(((String)object1), v2);
            }
        }
    }

    public final void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        bundle0.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(this.b.values()));
        bundle0.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(this.b.keySet()));
        bundle0.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(this.d));
        bundle0.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.g));
    }

    public final f register(String s, F f0, b b0, c c0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(f0, "lifecycleOwner");
        A.checkNotNullParameter(b0, "contract");
        A.checkNotNullParameter(c0, "callback");
        y y0 = f0.getLifecycle();
        if(y0.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + f0 + " is attempting to register while current state is " + y0.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        this.a(s);
        LinkedHashMap linkedHashMap0 = this.c;
        j j0 = (j)linkedHashMap0.get(s);
        if(j0 == null) {
            j0 = new j(y0);
        }
        j0.addObserver(new g(this, s, c0, b0));
        linkedHashMap0.put(s, j0);
        return new k(this, s, b0);
    }

    public final f register(String s, b b0, c c0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(b0, "contract");
        A.checkNotNullParameter(c0, "callback");
        this.a(s);
        h h0 = new h(c0, b0);
        this.e.put(s, h0);
        LinkedHashMap linkedHashMap0 = this.f;
        if(linkedHashMap0.containsKey(s)) {
            Object object0 = linkedHashMap0.get(s);
            linkedHashMap0.remove(s);
            c0.onActivityResult(object0);
        }
        Bundle bundle0 = this.g;
        ActivityResult activityResult0 = (ActivityResult)e.getParcelable(bundle0, s, ActivityResult.class);
        if(activityResult0 != null) {
            bundle0.remove(s);
            c0.onActivityResult(b0.parseResult(activityResult0.getResultCode(), activityResult0.getData()));
        }
        return new l(this, s, b0);
    }

    public final void unregister$activity_release(String s) {
        A.checkNotNullParameter(s, "key");
        if(!this.d.contains(s)) {
            Integer integer0 = (Integer)this.b.remove(s);
            if(integer0 != null) {
                this.a.remove(integer0);
            }
        }
        this.e.remove(s);
        LinkedHashMap linkedHashMap0 = this.f;
        if(linkedHashMap0.containsKey(s)) {
            StringBuilder stringBuilder0 = B.e.y("Dropping pending result for request ", s, ": ");
            stringBuilder0.append(linkedHashMap0.get(s));
            Log.w("ActivityResultRegistry", stringBuilder0.toString());
            linkedHashMap0.remove(s);
        }
        Bundle bundle0 = this.g;
        if(bundle0.containsKey(s)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + s + ": " + ((ActivityResult)e.getParcelable(bundle0, s, ActivityResult.class)));
            bundle0.remove(s);
        }
        LinkedHashMap linkedHashMap1 = this.c;
        j j0 = (j)linkedHashMap1.get(s);
        if(j0 != null) {
            j0.clearObservers();
            linkedHashMap1.remove(s);
        }
    }
}

