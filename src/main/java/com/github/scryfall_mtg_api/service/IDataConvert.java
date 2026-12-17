package com.github.scryfall_mtg_api.service;

public interface IDataConvert {
    <T> T obtainData(String json, Class<T> classe);
}
