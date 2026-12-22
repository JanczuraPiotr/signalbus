package pattern;

import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

public class VariablePattern extends Pattern {

    public static final int NAME_LENGTH_MIN = VARIABLE_NAME_LENGTH_MIN;
    public static final int NAME_LENGTH_MAX = VARIABLE_NAME_LENGTH_MAX;
    public static final int NAME_LENGTH_BELOW_MIN = NAME_LENGTH_MIN - 1;
    public static final int NAME_LENGTH_ABOVE_MAX = NAME_LENGTH_MAX + 1;

    public static final int DESCRIPTION_LENGTH = 3;
    public static final int DESCRIPTION_LENGTH_MAX = VARIABLE_DESCRIPTION_LENGTH_MAX;
    public static final int DESCRIPTION_LENGTH_BELOW_MAX = DESCRIPTION_LENGTH_MAX - 1;
    public static final int DESCRIPTION_LENGTH_ABOVE_MAX = DESCRIPTION_LENGTH_MAX + 1;

    public static final String NAME_NULL = null;
    public static final String NAME_BLANK = " ".repeat(NAME_LENGTH_MIN);
    public static final String NAME_SPACES = " " + "x".repeat(NAME_LENGTH_MIN) + " " ;
    public static final String NAME_BELOW_MIN = "x".repeat(NAME_LENGTH_BELOW_MIN);
    public static final String NAME_MIN = "x".repeat(NAME_LENGTH_MIN);
    public static final String NAME_MAX = "x".repeat(NAME_LENGTH_MAX);
    public static final String NAME_ABOVE_MAX = "x".repeat(NAME_LENGTH_ABOVE_MAX);

    public static final String DESCRIPTION_NULL = null;
    public static final String DESCRIPTION_BLANK = " ".repeat(DESCRIPTION_LENGTH);
    public static final String DESCRIPTION_SPACES = " " + "x".repeat(DESCRIPTION_LENGTH) + " ";
    public static final String DESCRIPTION = "x".repeat(DESCRIPTION_LENGTH_BELOW_MAX);
    public static final String DESCRIPTION_MIN = "x".repeat(DESCRIPTION_LENGTH);
    public static final String DESCRIPTION_MAX = "x".repeat(DESCRIPTION_LENGTH_MAX);
    public static final String DESCRIPTION_ABOVE_MAX = "x".repeat(DESCRIPTION_LENGTH_ABOVE_MAX);

    public static final long ID_BIT = AUTO_INCREMENT_VARIABLE_FIRST +1;
    public static final long ID_INT8 = AUTO_INCREMENT_VARIABLE_FIRST +2;
    public static final long ID_UINT8 = AUTO_INCREMENT_VARIABLE_FIRST +3;
    public static final long ID_INT16 = AUTO_INCREMENT_VARIABLE_FIRST +4;
    public static final long ID_UINT16 = AUTO_INCREMENT_VARIABLE_FIRST +5;
    public static final long ID_INT32 = AUTO_INCREMENT_VARIABLE_FIRST +6;
    public static final long ID_UINT32 = AUTO_INCREMENT_VARIABLE_FIRST +7;

    public static final String NAME_BIT = "name bit";
    public static final String NAME_INT8 = "name int8";
    public static final String NAME_UINT8 = "name uint8";
    public static final String NAME_INT16 = "name int16";
    public static final String NAME_UINT16 = "name uint16";
    public static final String NAME_INT32 = "name int32";
    public static final String NAME_UINT32 = "name uint32";

    public static final String DESCRIPTION_BIT = "name bit";
    public static final String DESCRIPTION_INT8 = "name int8";
    public static final String DESCRIPTION_UINT8 = "name uint8";
    public static final String DESCRIPTION_INT16 = "name int16";
    public static final String DESCRIPTION_UINT16 = "name uint16";
    public static final String DESCRIPTION_INT32 = "name int32";
    public static final String DESCRIPTION_UINT32 = "name uint32";



    public static final Variable REC_BIT = new Variable(ID_BIT,
                                                        VariableType._bit_,
                                                        VariableDirection.input,
                                                        NAME_BIT,
                                                        DESCRIPTION_BIT,
                                                        DevicePattern.ID_DEFAULT,
                                                        MOMENT_ANY);

    public static final long ID_1 = ID_BIT;
    public static final Variable REC_1 = REC_BIT;

    public static final Variable REC_INT8 = new Variable(ID_INT8,
                                                         VariableType._int8_,
                                                         VariableDirection.input,
                                                         NAME_INT8,
                                                         DESCRIPTION_INT8,
                                                         DevicePattern.ID_DEFAULT,
                                                         MOMENT_ANY);
    public static final long ID_2 = ID_INT8;
    public static final Variable REC_2 = REC_INT8;

    public static final Variable REC_UINT8 = new Variable(ID_UINT8,
                                                          VariableType._uint8_,
                                                          VariableDirection.input,
                                                          NAME_UINT8,
                                                          DESCRIPTION_UINT8,
                                                          DevicePattern.ID_DEFAULT,
                                                          MOMENT_ANY);
    public static final long ID_3 = ID_UINT8;
    public static final Variable REC_3 = REC_UINT8;

    public static final Variable REC_INT16 = new Variable(ID_INT16,
                                                          VariableType._int16_,
                                                          VariableDirection.input,
                                                          NAME_INT16,
                                                          DESCRIPTION_INT16,
                                                          DevicePattern.ID_DEFAULT,
                                                          MOMENT_ANY);
    public static final long ID_4 = ID_INT16;
    public static final Variable REC_4 = REC_INT16;

    public static final Variable REC_UINT16 = new Variable(ID_UINT16,
                                                           VariableType._uint16_,
                                                           VariableDirection.input,
                                                           NAME_UINT16,
                                                           DESCRIPTION_UINT16,
                                                           DevicePattern.ID_DEFAULT,
                                                           MOMENT_ANY);
    public static final long ID_5 = ID_UINT16;
    public static final Variable REC_5 = REC_UINT16;

    public static final Variable REC_INT32 = new Variable(ID_INT32,
                                                          VariableType._int32_,
                                                          VariableDirection.input,
                                                          NAME_INT32,
                                                          DESCRIPTION_INT32,
                                                          DevicePattern.ID_DEFAULT,
                                                          MOMENT_ANY);
    public static final long ID_6 = ID_INT32;
    public static final Variable REC_6 = REC_INT32;

    public static final Variable REC_UINT32 = new Variable(ID_UINT32,
                                                              VariableType._uint32_,
                                                              VariableDirection.input,
                                                              NAME_UINT32,
                                                              DESCRIPTION_UINT32,
                                                              DevicePattern.ID_DEFAULT,
                                                              MOMENT_ANY);
    public static final long ID_7 = ID_UINT32;
    public static final Variable REC_7 = REC_UINT32;
}
