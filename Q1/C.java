package q1;

import B.e;
import android.content.Context;
import androidx.core.util.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public final class c {
    public int a;
    public final Context b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    public c(Context context0) {
        super();
        this.c = false;
        this.d = false;
        this.e = true;
        this.f = false;
        this.g = false;
        this.b = context0.getApplicationContext();
    }

    public void abandon() {
        this.d = true;
    }

    public boolean cancelLoad() {
        return false;
    }

    public void commitContentChanged() {
        this.g = false;
    }

    public String dataToString(Object object0) {
        StringBuilder stringBuilder0 = new StringBuilder(0x40);
        b.buildShortClassTag(object0, stringBuilder0);
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public void deliverCancellation() {
    }

    public void deliverResult(Object object0) {
    }

    @Deprecated
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        printWriter0.print(s);
        printWriter0.print("mId=");
        printWriter0.print(this.a);
        printWriter0.print(" mListener=");
        printWriter0.println(null);
        if(this.c || this.f || this.g) {
            printWriter0.print(s);
            printWriter0.print("mStarted=");
            printWriter0.print(this.c);
            printWriter0.print(" mContentChanged=");
            printWriter0.print(this.f);
            printWriter0.print(" mProcessingChange=");
            printWriter0.println(this.g);
        }
        if(this.d || this.e) {
            printWriter0.print(s);
            printWriter0.print("mAbandoned=");
            printWriter0.print(this.d);
            printWriter0.print(" mReset=");
            printWriter0.println(this.e);
        }
    }

    public void forceLoad() {
    }

    public Context getContext() {
        return this.b;
    }

    public int getId() {
        return this.a;
    }

    public boolean isAbandoned() {
        return this.d;
    }

    public boolean isReset() {
        return this.e;
    }

    public boolean isStarted() {
        return this.c;
    }

    public void onContentChanged() {
        if(!this.c) {
            this.f = true;
        }
    }

    public void registerListener(int v, q1.b b0) {
        this.a = v;
    }

    public void registerOnLoadCanceledListener(a a0) {
    }

    public void reset() {
        this.e = true;
        this.c = false;
        this.d = false;
        this.f = false;
        this.g = false;
    }

    public void rollbackContentChanged() {
        if(this.g) {
            this.onContentChanged();
        }
    }

    public final void startLoading() {
        this.c = true;
        this.e = false;
        this.d = false;
    }

    public void stopLoading() {
        this.c = false;
    }

    public boolean takeContentChanged() {
        boolean z = this.f;
        this.f = false;
        this.g |= z;
        return z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x40);
        b.buildShortClassTag(this, stringBuilder0);
        stringBuilder0.append(" id=");
        return e.l(this.a, "}", stringBuilder0);
    }

    public void unregisterListener(q1.b b0) {
        throw new IllegalStateException("No listener register");
    }

    public void unregisterOnLoadCanceledListener(a a0) {
        throw new IllegalStateException("No listener register");
    }
}

