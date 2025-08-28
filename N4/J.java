package N4;

import android.app.Activity;
import java.util.concurrent.Executor;

public abstract class j {
    public j() {
        super();
    }

    public j addOnCanceledListener(d d0) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    public j addOnCanceledListener(Activity activity0, d d0) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    public j addOnCanceledListener(Executor executor0, d d0) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public j addOnCompleteListener(e e0) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public j addOnCompleteListener(Activity activity0, e e0) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public j addOnCompleteListener(Executor executor0, e e0) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract j addOnFailureListener(f arg1);

    public abstract j addOnFailureListener(Activity arg1, f arg2);

    public abstract j addOnFailureListener(Executor arg1, f arg2);

    public abstract j addOnSuccessListener(g arg1);

    public abstract j addOnSuccessListener(Activity arg1, g arg2);

    public abstract j addOnSuccessListener(Executor arg1, g arg2);

    public j continueWith(c c0) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public j continueWith(Executor executor0, c c0) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public j continueWithTask(c c0) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public j continueWithTask(Executor executor0, c c0) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception getException();

    public abstract Object getResult();

    public abstract Object getResult(Class arg1);

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    public j onSuccessTask(i i0) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public j onSuccessTask(Executor executor0, i i0) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}

