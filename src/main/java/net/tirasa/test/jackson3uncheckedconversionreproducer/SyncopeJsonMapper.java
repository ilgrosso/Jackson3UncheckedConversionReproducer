package net.tirasa.test.jackson3uncheckedconversionreproducer;

import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.json.JsonMapper;

public class SyncopeJsonMapper extends JsonMapper {

    private static final long serialVersionUID = -317191546835195103L;

    public SyncopeJsonMapper() {
        super(JsonMapper.builder().findAndAddModules().enable(MapperFeature.USE_GETTERS_AS_SETTERS));
    }
}
