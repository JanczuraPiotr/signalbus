package pattern;

import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableType;

public class VariablePattern extends Pattern {

    public static final Long ID_BIT = AUTO_INCREMENT_1;
    public static final Long ID_INT8 = AUTO_INCREMENT_2;
    public static final Long ID_UINT8 = AUTO_INCREMENT_3;
    public static final Long ID_INT16 = AUTO_INCREMENT_4;
    public static final Long ID_UINT16 = AUTO_INCREMENT_5;
    public static final Long ID_INT32 = AUTO_INCREMENT_6;
    public static final Long ID_UINT32 = AUTO_INCREMENT_7;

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



    public static final Variable BIT = new Variable(ID_BIT,
                                                    VariableType._bit_,
                                                    NAME_BIT,
                                                    DESCRIPTION_BIT,
                                                    DEVICE_ID);
    public static final Variable INT8 = new Variable(ID_INT8,
                                                     VariableType._int8_,
                                                     NAME_INT8,
                                                     DESCRIPTION_INT8,
                                                     DEVICE_ID);
    public static final Variable UINT8 = new Variable(ID_UINT8,
                                                      VariableType._uint8_,
                                                      NAME_UINT8,
                                                      DESCRIPTION_UINT8,
                                                      DEVICE_ID);
    public static final Variable INT16 = new Variable(ID_INT16,
                                                       VariableType._int16_,
                                                       NAME_INT16,
                                                       DESCRIPTION_INT16,
                                                       DEVICE_ID);
    public static final Variable UINT16 = new Variable(ID_UINT16,
                                                       VariableType._uint16_,
                                                       NAME_UINT16,
                                                       DESCRIPTION_UINT16,
                                                       DEVICE_ID);
    public static final Variable INT32 = new Variable(ID_INT32,
                                                       VariableType._int32_,
                                                       NAME_INT32,
                                                       DESCRIPTION_INT32,
                                                       DEVICE_ID);
    public static final Variable UINT32 = new Variable(ID_UINT32,
                                                       VariableType._uint32_,
                                                       NAME_UINT32,
                                                       DESCRIPTION_UINT32,
                                                       DEVICE_ID);
}
