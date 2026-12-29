ALTER TABLE magistrala_variable
    ADD CONSTRAINT magistrala_variable_variable_id_key UNIQUE (variable_id);

DROP INDEX IF EXISTS magistrala_variable_variable_id_idx;
