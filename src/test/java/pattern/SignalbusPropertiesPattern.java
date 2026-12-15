package pattern;

import pl.signalbus.config.SignalbusProperties;


public class SignalbusPropertiesPattern extends Pattern {


    public static final SignalbusProperties.Variable VARIABLE = new SignalbusProperties.Variable(
            VARIABLE_NAME_LENGTH_MIN,
            VARIABLE_NAME_LENGTH_MAX,
            VARIABLE_DESCRIPTION_LENGTH_MAX);

    public static final SignalbusProperties.Device DEVICE = new SignalbusProperties.Device(
            DEVICE_NAME_LENGTH_MIN,
            DEVICE_NAME_LENGTH_MAX,
            DEVICE_DESCRIPTION_LENGTH_MAX);

    public static final SignalbusProperties PROPERTIES = new SignalbusProperties(DEVICE,
                                                                                 VARIABLE);
}
