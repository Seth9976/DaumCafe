package ia;

public interface a {
    void addKeyAction(String arg1);

    void clear();

    void clearByIncorrectPw();

    void clearForChangePw();

    void clearForConfirmPw(boolean arg1);

    void clearForErrorChangePw();

    void clearForErrorConfirmPw(boolean arg1);

    void deleteKeyAction();

    String getGeneratedPw();

    String getInputPw();

    void initViewDescription(boolean arg1, boolean arg2);
}

