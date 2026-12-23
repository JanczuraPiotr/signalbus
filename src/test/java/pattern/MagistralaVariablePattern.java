package pattern;

import pl.signalbus.model.MagistralaVariable;

public class MagistralaVariablePattern {

    public static final MagistralaVariable REC_NULL = null;

    public static final MagistralaVariable REC_1 = new MagistralaVariable(MagistralaPattern.ID_1,
                                                                          VariablePattern.ID_INT8);
    public static final MagistralaVariable REC_2 = new MagistralaVariable(MagistralaPattern.ID_2,
                                                                          VariablePattern.ID_INT16);
    public static final MagistralaVariable REC_3 = new MagistralaVariable(MagistralaPattern.ID_2,
                                                                          VariablePattern.ID_INT32);
    public static final MagistralaVariable REC_4 = new MagistralaVariable(MagistralaPattern.ID_3,
                                                                          VariablePattern.ID_UINT8);
    public static final MagistralaVariable REC_5 = new MagistralaVariable(MagistralaPattern.ID_3,
                                                                          VariablePattern.ID_UINT16);
    public static final MagistralaVariable REC_6 = new MagistralaVariable(MagistralaPattern.ID_3,
                                                                          VariablePattern.ID_UINT32);

}

