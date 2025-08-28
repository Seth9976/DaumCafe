package Q2;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.u;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class t extends Fragment {
    public final a b;
    public final s c;
    public final HashSet d;
    public u e;
    public t f;
    public Fragment g;

    public t() {
        a a0 = new a();
        super();
        this.c = new s(this);
        this.d = new HashSet();
        this.b = a0;
    }

    public final Set a() {
        if(this.equals(this.f)) {
            return Collections.unmodifiableSet(this.d);
        }
        if(this.f != null) {
            HashSet hashSet0 = new HashSet();
            Iterator iterator0 = this.f.a().iterator();
        label_5:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                t t0 = (t)object0;
                Fragment fragment0 = t0.getParentFragment();
                Fragment fragment1 = this.getParentFragment();
                while(true) {
                    Fragment fragment2 = fragment0.getParentFragment();
                    if(fragment2 == null) {
                        continue label_5;
                    }
                    if(fragment2.equals(fragment1)) {
                        break;
                    }
                    fragment0 = fragment0.getParentFragment();
                }
                hashSet0.add(t0);
            }
            return Collections.unmodifiableSet(hashSet0);
        }
        return Collections.emptySet();
    }

    public final void b(Activity activity0) {
        t t0 = this.f;
        if(t0 != null) {
            t0.d.remove(this);
            this.f = null;
        }
        w w0 = c.get(activity0).getRequestManagerRetriever();
        w0.getClass();
        t t1 = w0.e(activity0.getFragmentManager(), null);
        this.f = t1;
        if(!this.equals(t1)) {
            this.f.d.add(this);
        }
    }

    public u getRequestManager() {
        return this.e;
    }

    public x getRequestManagerTreeNode() {
        return this.c;
    }

    @Override  // android.app.Fragment
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        try {
            this.b(activity0);
        }
        catch(IllegalStateException illegalStateException0) {
            if(Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", illegalStateException0);
            }
        }
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.b.a();
        t t0 = this.f;
        if(t0 != null) {
            t0.d.remove(this);
            this.f = null;
        }
    }

    @Override  // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        t t0 = this.f;
        if(t0 != null) {
            t0.d.remove(this);
            this.f = null;
        }
    }

    @Override  // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.b.c = true;
        for(Object object0: W2.t.getSnapshot(this.b.b)) {
            ((o)object0).onStart();
        }
    }

    @Override  // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.b.c = false;
        for(Object object0: W2.t.getSnapshot(this.b.b)) {
            ((o)object0).onStop();
        }
    }

    public void setRequestManager(u u0) {
        this.e = u0;
    }

    @Override  // android.app.Fragment
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("{parent=");
        Fragment fragment0 = this.getParentFragment();
        if(fragment0 == null) {
            fragment0 = this.g;
        }
        stringBuilder0.append(fragment0);
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }
}

