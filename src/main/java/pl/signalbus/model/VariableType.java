package pl.signalbus.model;

public enum VariableType {
    _bit_,
    _int8_,
    _uint8_,
    _int16_,
    _uint16_,
    _int32_,
    _uint32_;

    public static final VariableType DEFAULT = _int8_;

    @Override
    public String toString() {
        return name().substring(1, name().length() - 1);
    }
}
