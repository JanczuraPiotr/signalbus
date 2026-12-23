package pl.signalbus.model;

public record MagistralaVariable(long magistrala_id, long variable_id) {
    public String label() {
        return String.format("%d — %d", magistrala_id, variable_id);
    }
}
