package pattern;

import pl.signalbus.config.SignalbusProperties;

import java.util.function.Supplier;

public class SignalbusPropertiesPattern extends Pattern {

    public static final Supplier<SignalbusProperties.Variable> VARIABLE = () -> new SignalbusProperties.Variable(1, 32, 1024);
    public static final Supplier<SignalbusProperties> PROPERTIES = () -> new SignalbusProperties(VARIABLE.get());
    public static final Supplier<SignalbusProperties.Variable> VARIABLE_1_4_5 = () -> new SignalbusProperties.Variable(1, 4, 5);
    public static final Supplier<SignalbusProperties> PROPERTIES_VARIABLE_1_4_5 = () -> new SignalbusProperties(VARIABLE_1_4_5.get());

    public static final Supplier<SignalbusProperties.Variable> VARIABLE_0_5_10 = () -> new SignalbusProperties.Variable(0, 5, 10);
    public static final Supplier<SignalbusProperties> PROPERTIES_VARIABLE_0_5_10 = () -> new SignalbusProperties(VARIABLE_0_5_10.get());
    public static final Supplier<SignalbusProperties.Variable> VARIABLE_4_0_10 = () -> new SignalbusProperties.Variable(4, 0, 10);
    public static final Supplier<SignalbusProperties> PROPERTIES_VARIABLE_4_0_10 = () -> new SignalbusProperties(VARIABLE_4_0_10.get());
    public static final Supplier<SignalbusProperties.Variable> VARIABLE_4_5_0 = () -> new SignalbusProperties.Variable(4, 5, 0);
    public static final Supplier<SignalbusProperties> PROPERTIES_VARIABLE_4_5_0 = () -> new SignalbusProperties(VARIABLE_4_5_0.get());

}
