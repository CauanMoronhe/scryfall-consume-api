package com.github.scryfall_mtg_api.service;

import tools.jackson.databind.ObjectMapper;

public class DataConvert implements IDataConvert{

    ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obtainData(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
