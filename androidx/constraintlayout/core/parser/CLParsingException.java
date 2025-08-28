package androidx.constraintlayout.core.parser;

import B.e;

public class CLParsingException extends Exception {
    private final String mElementClass;
    private final int mLineNumber;
    private final String mReason;

    public CLParsingException(String s, c c0) {
        super(s);
        this.mReason = s;
        if(c0 != null) {
            this.mElementClass = c0.b();
            this.mLineNumber = c0.getLine();
            return;
        }
        this.mElementClass = "unknown";
        this.mLineNumber = 0;
    }

    public String reason() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.mReason);
        stringBuilder0.append(" (");
        stringBuilder0.append(this.mElementClass);
        stringBuilder0.append(" at line ");
        return e.l(this.mLineNumber, ")", stringBuilder0);
    }

    @Override
    public String toString() {
        return "CLParsingException (" + this.hashCode() + ") : " + this.reason();
    }
}

