package pattern;

import pl.signalbus.model.VariableRecord;
import pl.signalbus.model.VariableType;

public class VariablePattern extends Pattern {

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



    public static final VariableRecord BIT_RECORD = new VariableRecord(ID_BIT,
                                                                       VariableType._bit_,
                                                                       NAME_BIT,
                                                                       DESCRIPTION_BIT,
                                                                       DevicePattern.ID_DEFAULT,
                                                                       MOMENT_ANY);
    public static final VariableRecord INT8_RECORD = new VariableRecord(ID_INT8,
                                                                        VariableType._int8_,
                                                                        NAME_INT8,
                                                                        DESCRIPTION_INT8,
                                                                        DevicePattern.ID_DEFAULT,
                                                                        MOMENT_ANY);
    public static final VariableRecord UINT8_RECORD = new VariableRecord(ID_UINT8,
                                                                         VariableType._uint8_,
                                                                         NAME_UINT8,
                                                                         DESCRIPTION_UINT8,
                                                                         DevicePattern.ID_DEFAULT,
                                                                         MOMENT_ANY);
    public static final VariableRecord INT16_RECORD = new VariableRecord(ID_INT16,
                                                                         VariableType._int16_,
                                                                         NAME_INT16,
                                                                         DESCRIPTION_INT16,
                                                                         DevicePattern.ID_DEFAULT,
                                                                         MOMENT_ANY);
    public static final VariableRecord UINT16_RECORD = new VariableRecord(ID_UINT16,
                                                                          VariableType._uint16_,
                                                                          NAME_UINT16,
                                                                          DESCRIPTION_UINT16,
                                                                          DevicePattern.ID_DEFAULT,
                                                                          MOMENT_ANY);
    public static final VariableRecord INT32_RECORD = new VariableRecord(ID_INT32,
                                                                         VariableType._int32_,
                                                                         NAME_INT32,
                                                                         DESCRIPTION_INT32,
                                                                         DevicePattern.ID_DEFAULT,
                                                                         MOMENT_ANY);
    public static final VariableRecord UINT32_RECORD = new VariableRecord(ID_UINT32,
                                                                          VariableType._uint32_,
                                                                          NAME_UINT32,
                                                                          DESCRIPTION_UINT32,
                                                                          DevicePattern.ID_DEFAULT,
                                                                          MOMENT_ANY);
}
