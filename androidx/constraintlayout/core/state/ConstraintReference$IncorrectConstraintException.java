package androidx.constraintlayout.core.state;

import java.util.ArrayList;

class ConstraintReference.IncorrectConstraintException extends Exception {
    private final ArrayList mErrors;

    public ConstraintReference.IncorrectConstraintException(ArrayList arrayList0) {
        this.mErrors = arrayList0;
    }

    public ArrayList getErrors() {
        return this.mErrors;
    }

    @Override
    public String getMessage() {
        return this.toString();
    }

    @Override
    public String toString() {
        return "IncorrectConstraintException: " + this.mErrors.toString();
    }
}

